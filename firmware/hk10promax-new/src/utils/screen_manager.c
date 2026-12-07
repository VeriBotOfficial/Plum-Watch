#include "rtconfig.h"
#include "screen_manager.h"

#include <rtthread.h>
#include <rtdevice.h>

#include "lvgl.h"
#include "flashdb/fdb.h"

#ifndef LV_HOR_RES_MAX
#define LV_HOR_RES_MAX 410
#endif
#ifndef LV_VER_RES_MAX
#define LV_VER_RES_MAX 494
#endif

#define SCREEN_SHUTTER_HALF (LV_VER_RES_MAX / 2 + 1)

static rt_device_t s_lcd;
static rt_thread_t s_lcd_thread;
static lv_timer_t *s_poll_timer;
static lv_obj_t *s_top_panel;
static lv_obj_t *s_bottom_panel;
static volatile bool s_asleep;
static volatile bool s_animating;
static volatile bool s_hold;
static volatile uint32_t s_last_activity_tick;
static int s_timeout_s = -1;

static void screen_apply_lcd_power(bool on)
{
    if (!s_lcd)
        return;
    rt_device_control(s_lcd, on ? RTGRAPHIC_CTRL_POWERON : RTGRAPHIC_CTRL_POWEROFF, RT_NULL);
}

static void screen_suspend_lcd_task(void)
{
    if (s_lcd_thread)
    {
        rt_thread_suspend(s_lcd_thread);
        rt_schedule();
    }
}

static void screen_resume_lcd_task(void)
{
    if (s_lcd_thread)
    {
        rt_thread_resume(s_lcd_thread);
        rt_schedule();
    }
}

static void screen_reinit_lcd(void)
{
    if (!s_lcd)
        return;
    /* Power on LCDC; POWERON after POWEROFF re-initializes the hardware */
    rt_device_control(s_lcd, RTGRAPHIC_CTRL_POWERON, RT_NULL);
    rt_thread_mdelay(50);  /* Allow hardware to stabilize */
}

static lv_obj_t *screen_panel_create(lv_coord_t y)
{
    lv_obj_t *panel = lv_obj_create(lv_layer_sys());
    lv_obj_set_size(panel, LV_HOR_RES_MAX, SCREEN_SHUTTER_HALF);
    lv_obj_set_pos(panel, 0, y);
    lv_obj_set_style_bg_color(panel, lv_color_hex(0x000000), 0);
    lv_obj_set_style_bg_opa(panel, LV_OPA_COVER, 0);
    lv_obj_set_style_border_width(panel, 0, 0);
    lv_obj_set_style_radius(panel, 0, 0);
    lv_obj_set_style_pad_all(panel, 0, 0);
    lv_obj_set_style_shadow_width(panel, 0, 0);
    lv_obj_clear_flag(panel, LV_OBJ_FLAG_SCROLLABLE);
    lv_obj_add_flag(panel, LV_OBJ_FLAG_CLICKABLE);
    lv_obj_move_foreground(panel);
    return panel;
}

static void screen_panels_create(lv_coord_t top_y, lv_coord_t bottom_y)
{
    s_top_panel = screen_panel_create(top_y);
    s_bottom_panel = screen_panel_create(bottom_y);

    /* A hairline where the two shutters meet gives the transition a
     * deliberate, mechanical edge instead of a plain black wipe. */
    lv_obj_t *line = lv_obj_create(s_top_panel);
    lv_obj_set_size(line, LV_HOR_RES_MAX, 2);
    lv_obj_set_style_bg_color(line, lv_color_hex(0x0A84FF), 0);
    lv_obj_set_style_bg_opa(line, 46, 0);
    lv_obj_set_style_border_width(line, 0, 0);
    lv_obj_set_style_radius(line, 0, 0);
    lv_obj_set_style_pad_all(line, 0, 0);
    lv_obj_clear_flag(line, LV_OBJ_FLAG_SCROLLABLE);
    lv_obj_align(line, LV_ALIGN_BOTTOM_MID, 0, 0);
}

static void screen_panels_delete(void)
{
    if (s_top_panel)
    {
        lv_obj_del(s_top_panel);
        s_top_panel = NULL;
    }
    if (s_bottom_panel)
    {
        lv_obj_del(s_bottom_panel);
        s_bottom_panel = NULL;
    }
}

static void screen_anim_y(lv_obj_t *obj, lv_coord_t from, lv_coord_t to,
                          uint32_t time, uint32_t delay,
                          lv_anim_ready_cb_t ready)
{
    lv_anim_t a;
    lv_anim_del(obj, (lv_anim_exec_xcb_t)lv_obj_set_y);
    lv_anim_init(&a);
    lv_anim_set_var(&a, obj);
    lv_anim_set_exec_cb(&a, (lv_anim_exec_xcb_t)lv_obj_set_y);
    lv_anim_set_values(&a, from, to);
    lv_anim_set_time(&a, time);
    lv_anim_set_delay(&a, delay);
    lv_anim_set_path_cb(&a, lv_anim_path_ease_in_out);
    if (ready)
        lv_anim_set_ready_cb(&a, ready);
    lv_anim_start(&a);
}

static void screen_sleep_ready(lv_anim_t *a)
{
    (void)a;
    if (!s_asleep)
        return;
    lv_refr_now(NULL);
    screen_apply_lcd_power(false);
    screen_suspend_lcd_task();
    s_animating = false;
}

static void screen_wake_ready(lv_anim_t *a)
{
    (void)a;
    screen_panels_delete();
    screen_resume_lcd_task();
    lv_disp_trig_activity(NULL);
    s_last_activity_tick = rt_tick_get();
    s_animating = false;
}

static void screen_sleep(void)
{
    if (s_asleep || s_timeout_s == SCREEN_TIMEOUT_NEVER)
        return;

    s_asleep = true;
    s_animating = true;

    if (!s_top_panel || !s_bottom_panel)
    {
        screen_panels_delete();
        screen_panels_create(-SCREEN_SHUTTER_HALF, LV_VER_RES_MAX);
    }

    lv_obj_move_foreground(s_top_panel);
    lv_obj_move_foreground(s_bottom_panel);

    screen_anim_y(s_top_panel, lv_obj_get_y(s_top_panel), 0, 250, 0, NULL);
    /* The ready callback is attached to the bottom shutter; both
     * animations share the same duration, so they end together. */
    screen_anim_y(s_bottom_panel, lv_obj_get_y(s_bottom_panel),
                  LV_VER_RES_MAX - SCREEN_SHUTTER_HALF, 250, 0, screen_sleep_ready);
}

bool screen_manager_wake(void)
{
    if (!s_asleep)
        return false;

    s_asleep = false;
    s_animating = true;
    screen_reinit_lcd();

    if (!s_top_panel || !s_bottom_panel)
    {
        screen_panels_delete();
        screen_panels_create(0, LV_VER_RES_MAX - SCREEN_SHUTTER_HALF);
    }

    lv_obj_move_foreground(s_top_panel);
    lv_obj_move_foreground(s_bottom_panel);

    screen_anim_y(s_top_panel, lv_obj_get_y(s_top_panel), -SCREEN_SHUTTER_HALF,
                  230, 0, NULL);
    screen_anim_y(s_bottom_panel, lv_obj_get_y(s_bottom_panel), LV_VER_RES_MAX,
                  230, 0, screen_wake_ready);
    return true;
}

bool screen_manager_note_input(void)
{
    s_last_activity_tick = rt_tick_get();
    return screen_manager_wake();
}

void screen_manager_mark_activity(void)
{
    s_last_activity_tick = rt_tick_get();
}

bool screen_manager_is_asleep(void)
{
    return s_asleep;
}

void screen_manager_hold(bool hold)
{
    s_hold = hold;
    s_last_activity_tick = rt_tick_get();
    if (!hold && s_asleep)
        screen_manager_wake();
}

void screen_manager_set_timeout_s(int seconds)
{
    if (seconds < 0)
        seconds = SCREEN_TIMEOUT_NEVER;
    s_timeout_s = seconds;
    kv_set_int("screen_timeout_s", seconds);
    s_last_activity_tick = rt_tick_get();
    lv_disp_trig_activity(NULL);
}

int screen_manager_get_timeout_s(void)
{
    return s_timeout_s;
}

static void screen_poll_cb(lv_timer_t *timer)
{
    (void)timer;

    if (s_hold)
    {
        s_last_activity_tick = rt_tick_get();
        if (s_asleep)
            screen_manager_wake();
        return;
    }

    const uint32_t lv_idle = lv_disp_get_inactive_time(NULL);
    const uint32_t tick_ms = (uint32_t)((rt_tick_get() - s_last_activity_tick) *
                                        1000U / RT_TICK_PER_SECOND);
    const uint32_t idle = lv_idle < tick_ms ? lv_idle : tick_ms;

    if (s_asleep)
    {
        /* A fresh touch or a physical interaction is an implicit wake
         * gesture.  Both timestamps must be considered: crown scrolling
         * updates the tick without going through LVGL's indev. */
        if (lv_idle < 260U || tick_ms < 260U)
            screen_manager_note_input();
        return;
    }

    if (s_animating)
        return;

    if (s_timeout_s > 0 && idle >= (uint32_t)s_timeout_s * 1000U)
        screen_sleep();
}

void screen_manager_init(rt_device_t lcd)
{
    s_lcd = lcd;
    s_lcd_thread = rt_thread_find("lcd_task");
    s_timeout_s = kv_get_int("screen_timeout_s", SCREEN_TIMEOUT_DEFAULT_S);
    if (s_timeout_s < 0)
        s_timeout_s = SCREEN_TIMEOUT_DEFAULT_S;
    s_last_activity_tick = rt_tick_get();
    s_asleep = false;
    s_animating = false;
    s_hold = false;

    if (s_poll_timer)
        lv_timer_del(s_poll_timer);
    s_poll_timer = lv_timer_create(screen_poll_cb, 250, NULL);
}
