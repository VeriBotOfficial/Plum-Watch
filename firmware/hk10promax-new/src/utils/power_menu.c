#include "rtconfig.h"
#include "power_menu.h"

#include <rtthread.h>

#include "lvgl.h"
#include "bf0_pm.h"
#include "drv_common.h"
#include "perf/vibrator_perf.h"
#include "screen_manager.h"
#include "settings_ui.h"

#define PM_FULL_W LV_HOR_RES_MAX
#define PM_FULL_H LV_VER_RES_MAX
#define PM_PILL_W 358
#define PM_PILL_H 76
#define PM_PILL_RADIUS 38

enum
{
    PM_ACTION_POWER_OFF = 0,
    PM_ACTION_RESTART = 1,
    PM_ACTION_CANCEL = 2
};

static lv_obj_t *s_root;
static lv_obj_t *s_cancel;
static lv_obj_t *s_buttons[3];
static lv_obj_t *s_buttons_box;
static lv_obj_t *s_status;
static bool s_busy;
static int s_pending_action;

static void pm_opa_exec(void *var, int32_t value)
{
    lv_obj_set_style_opa((lv_obj_t *)var, (lv_opa_t)value, 0);
}

static void pm_translate_y_exec(void *var, int32_t value)
{
    lv_obj_set_style_translate_y((lv_obj_t *)var, (lv_coord_t)value, 0);
}

static void pm_anim_opa(lv_obj_t *obj, lv_opa_t from, lv_opa_t to,
                        uint32_t time, uint32_t delay)
{
    lv_anim_t a;
    lv_anim_del(obj, pm_opa_exec);
    lv_anim_init(&a);
    lv_anim_set_var(&a, obj);
    lv_anim_set_exec_cb(&a, pm_opa_exec);
    lv_anim_set_values(&a, from, to);
    lv_anim_set_time(&a, time);
    lv_anim_set_delay(&a, delay);
    lv_anim_set_path_cb(&a, lv_anim_path_ease_out);
    lv_anim_start(&a);
}

static void pm_anim_y(lv_obj_t *obj, lv_coord_t from, lv_coord_t to,
                      uint32_t time, uint32_t delay)
{
    lv_anim_t a;
    lv_anim_del(obj, pm_translate_y_exec);
    lv_anim_init(&a);
    lv_anim_set_var(&a, obj);
    lv_anim_set_exec_cb(&a, pm_translate_y_exec);
    lv_anim_set_values(&a, from, to);
    lv_anim_set_time(&a, time);
    lv_anim_set_delay(&a, delay);
    lv_anim_set_path_cb(&a, lv_anim_path_ease_out);
    lv_anim_start(&a);
}

static void pm_root_closed_ready(lv_anim_t *a)
{
    lv_obj_t *root = (lv_obj_t *)a->var;
    if (root && root == s_root)
    {
        lv_obj_del(root);
        s_root = NULL;
        s_cancel = NULL;
        s_buttons_box = NULL;
        s_status = NULL;
        for (int i = 0; i < 3; ++i)
            s_buttons[i] = NULL;
        screen_manager_hold(false);
    }
}

static void pm_close_anim(void)
{
    if (!s_root)
        return;
    if (s_cancel)
    {
        pm_anim_opa(s_cancel, lv_obj_get_style_opa(s_cancel, 0), LV_OPA_TRANSP, 120, 0);
        pm_anim_y(s_cancel, 0, -6, 120, 0);
    }
    for (int i = 0; i < 3; ++i)
    {
        if (!s_buttons[i])
            continue;
        pm_anim_opa(s_buttons[i], lv_obj_get_style_opa(s_buttons[i], 0), LV_OPA_TRANSP, 120, 0);
        pm_anim_y(s_buttons[i], 0, 10, 120, 0);
    }

    lv_anim_t a;
    lv_anim_del(s_root, pm_opa_exec);
    lv_anim_init(&a);
    lv_anim_set_var(&a, s_root);
    lv_anim_set_exec_cb(&a, pm_opa_exec);
    lv_anim_set_values(&a, lv_obj_get_style_opa(s_root, 0), LV_OPA_TRANSP);
    lv_anim_set_time(&a, 160);
    lv_anim_set_path_cb(&a, lv_anim_path_ease_in);
    lv_anim_set_ready_cb(&a, pm_root_closed_ready);
    lv_anim_start(&a);
}

static void pm_cancel_event(lv_event_t *e)
{
    if (s_busy)
        return;
    lv_event_code_t code = lv_event_get_code(e);
    if (code == LV_EVENT_CLICKED)
    {
        vibrator_buzz(8);
        pm_close_anim();
    }
    else if (code == LV_EVENT_PRESSED)
    {
        lv_obj_set_style_bg_opa(s_cancel, 32, 0);
    }
    else if (code == LV_EVENT_RELEASED || code == LV_EVENT_PRESS_LOST)
    {
        lv_obj_set_style_bg_opa(s_cancel, LV_OPA_TRANSP, 0);
    }
}

static void pm_power_action(void)
{
    if (s_pending_action == PM_ACTION_POWER_OFF)
        pm_shutdown();
    else
        drv_reboot();
}

static void pm_action_timer_cb(lv_timer_t *timer)
{
    lv_timer_del(timer);
    pm_power_action();
    /* If the SDK operation returns (for example on a simulator), leave
     * the menu usable instead of trapping the user. */
    s_busy = false;
    if (s_root)
        pm_close_anim();
}

static void pm_button_event(lv_event_t *e)
{
    lv_event_code_t code = lv_event_get_code(e);
    lv_obj_t *btn = lv_event_get_target(e);
    int action = (int)(rt_ubase_t)lv_event_get_user_data(e);

    if (s_busy)
        return;

    if (code == LV_EVENT_PRESSED)
    {
        pm_anim_opa(btn, lv_obj_get_style_opa(btn, 0), 200, 60, 0);
        vibrator_buzz(6);
    }
    else if (code == LV_EVENT_RELEASED || code == LV_EVENT_PRESS_LOST)
    {
        if (code == LV_EVENT_RELEASED && lv_obj_get_style_opa(btn, 0) > 100)
            pm_anim_opa(btn, 200, lv_obj_get_style_opa(btn, 0), 120, 0);
    }
    else if (code == LV_EVENT_CLICKED)
    {
        if (action == PM_ACTION_CANCEL)
        {
            pm_close_anim();
            return;
        }

        s_busy = true;
        s_pending_action = action;
        vibrator_buzz(26);

        if (s_cancel)
            lv_obj_clear_flag(s_cancel, LV_OBJ_FLAG_CLICKABLE);

        for (int i = 0; i < 3; ++i)
        {
            if (!s_buttons[i])
                continue;
            lv_obj_clear_flag(s_buttons[i], LV_OBJ_FLAG_CLICKABLE);
            if (i == action)
            {
                pm_anim_opa(s_buttons[i], lv_obj_get_style_opa(s_buttons[i], 0),
                            LV_OPA_COVER, 120, 0);
            }
            else
            {
                pm_anim_opa(s_buttons[i], lv_obj_get_style_opa(s_buttons[i], 0), 90, 140, 0);
            }
        }
        if (s_cancel)
            pm_anim_opa(s_cancel, lv_obj_get_style_opa(s_cancel, 0), 80, 120, 0);

        s_status = lv_label_create(s_root);
        lv_label_set_text(s_status,
                          action == PM_ACTION_POWER_OFF ? "Powering off..." : "Restarting...");
        lv_obj_set_style_text_color(s_status, lv_color_hex(0xD1D1D6), 0);
        lv_obj_set_style_text_font(s_status, sui_font(14), 0);
        lv_obj_set_style_opa(s_status, LV_OPA_TRANSP, 0);
        lv_obj_align(s_status, LV_ALIGN_BOTTOM_MID, 0, -34);
        pm_anim_opa(s_status, LV_OPA_TRANSP, LV_OPA_COVER, 180, 60);

        lv_timer_t *timer = lv_timer_create(pm_action_timer_cb, 360, NULL);
        (void)timer;
    }
}

static lv_obj_t *pm_pill_create(lv_obj_t *parent, const char *label,
                                const char *symbol, uint32_t icon_bg,
                                uint32_t icon_color, int action)
{
    lv_obj_t *btn = lv_btn_create(parent);
    lv_obj_set_width(btn, LV_PCT(100));
    lv_obj_set_height(btn, PM_PILL_H);
    lv_obj_set_style_bg_color(btn, lv_color_hex(0x1C1C1E), 0);
    lv_obj_set_style_bg_opa(btn, 228, 0);
    lv_obj_set_style_border_width(btn, 1, 0);
    lv_obj_set_style_border_color(btn, lv_color_hex(0x3A3A3C), 0);
    lv_obj_set_style_border_opa(btn, 70, 0);
    lv_obj_set_style_radius(btn, PM_PILL_RADIUS, 0);
    lv_obj_set_style_shadow_width(btn, 0, 0);
    lv_obj_set_style_pad_all(btn, 0, 0);
    lv_obj_clear_flag(btn, LV_OBJ_FLAG_SCROLLABLE);
    lv_obj_add_event_cb(btn, pm_button_event, LV_EVENT_ALL, (void *)(rt_ubase_t)action);

    lv_obj_t *icon = lv_obj_create(btn);
    lv_obj_set_size(icon, 52, 52);
    lv_obj_set_style_radius(icon, LV_RADIUS_CIRCLE, 0);
    lv_obj_set_style_bg_color(icon, lv_color_hex(icon_bg), 0);
    lv_obj_set_style_bg_opa(icon, LV_OPA_COVER, 0);
    lv_obj_set_style_border_width(icon, 0, 0);
    lv_obj_set_style_pad_all(icon, 0, 0);
    lv_obj_clear_flag(icon, LV_OBJ_FLAG_SCROLLABLE);
    lv_obj_align(icon, LV_ALIGN_LEFT_MID, 12, 0);

    lv_obj_t *glyph = lv_label_create(icon);
    lv_label_set_text(glyph, symbol);
    lv_obj_set_style_text_color(glyph, lv_color_hex(icon_color), 0);
    lv_obj_set_style_text_font(glyph, &lv_font_montserrat_20, 0);
    lv_obj_center(glyph);

    lv_obj_t *text = lv_label_create(btn);
    lv_label_set_text(text, label);
    lv_obj_set_style_text_color(text, lv_color_hex(0xF5F5F7), 0);
    lv_obj_set_style_text_font(text, sui_bold_font(18), 0);
    lv_obj_set_style_text_letter_space(text, 1, 0);
    lv_obj_align(text, LV_ALIGN_LEFT_MID, 78, 0);
    return btn;
}

void power_menu_show(void)
{
    if (s_root || s_busy || screen_manager_is_asleep())
        return;

    screen_manager_hold(true);

    s_root = lv_obj_create(lv_layer_sys());
    lv_obj_set_size(s_root, PM_FULL_W, PM_FULL_H);
    lv_obj_set_pos(s_root, 0, 0);
    lv_obj_set_style_bg_color(s_root, lv_color_hex(0x000000), 0);
    lv_obj_set_style_bg_opa(s_root, LV_OPA_COVER, 0);
    lv_obj_set_style_opa(s_root, LV_OPA_TRANSP, 0);
    lv_obj_set_style_border_width(s_root, 0, 0);
    lv_obj_set_style_radius(s_root, 0, 0);
    lv_obj_set_style_pad_all(s_root, 0, 0);
    lv_obj_clear_flag(s_root, LV_OBJ_FLAG_SCROLLABLE);
    lv_obj_add_flag(s_root, LV_OBJ_FLAG_CLICKABLE);
    lv_obj_move_foreground(s_root);

    s_cancel = lv_btn_create(s_root);
    lv_obj_set_size(s_cancel, 112, 46);
    lv_obj_set_pos(s_cancel, 16, 8);
    lv_obj_set_style_bg_color(s_cancel, lv_color_hex(0xFFFFFF), 0);
    lv_obj_set_style_bg_opa(s_cancel, LV_OPA_TRANSP, 0);
    lv_obj_set_style_border_width(s_cancel, 0, 0);
    lv_obj_set_style_shadow_width(s_cancel, 0, 0);
    lv_obj_set_style_radius(s_cancel, 23, 0);
    lv_obj_set_style_pad_all(s_cancel, 0, 0);
    lv_obj_add_event_cb(s_cancel, pm_cancel_event, LV_EVENT_ALL, NULL);
    lv_obj_t *cancel_text = lv_label_create(s_cancel);
    lv_label_set_text(cancel_text, "Cancel");
    lv_obj_set_style_text_color(cancel_text, lv_color_hex(0xF5F5F7), 0);
    lv_obj_set_style_text_font(cancel_text, sui_font(20), 0);
    lv_obj_align(cancel_text, LV_ALIGN_LEFT_MID, 12, 0);

    s_buttons_box = lv_obj_create(s_root);
    lv_obj_set_size(s_buttons_box, PM_PILL_W, 3 * PM_PILL_H + 2 * 14);
    lv_obj_set_pos(s_buttons_box, 26, 128);
    lv_obj_set_style_bg_opa(s_buttons_box, LV_OPA_TRANSP, 0);
    lv_obj_set_style_border_width(s_buttons_box, 0, 0);
    lv_obj_set_style_pad_all(s_buttons_box, 0, 0);
    lv_obj_set_style_pad_row(s_buttons_box, 14, 0);
    lv_obj_set_flex_flow(s_buttons_box, LV_FLEX_FLOW_COLUMN);
    lv_obj_set_flex_align(s_buttons_box, LV_FLEX_ALIGN_START,
                          LV_FLEX_ALIGN_CENTER, LV_FLEX_ALIGN_START);
    lv_obj_clear_flag(s_buttons_box, LV_OBJ_FLAG_SCROLLABLE);

    s_buttons[PM_ACTION_POWER_OFF] =
        pm_pill_create(s_buttons_box, "POWER OFF", LV_SYMBOL_POWER,
                       0xF2F2F7, 0xFF3B30, PM_ACTION_POWER_OFF);
    s_buttons[PM_ACTION_RESTART] =
        pm_pill_create(s_buttons_box, "RESTART", LV_SYMBOL_REFRESH,
                       0xE8F0FF, 0x0A84FF, PM_ACTION_RESTART);
    s_buttons[PM_ACTION_CANCEL] =
        pm_pill_create(s_buttons_box, "CANCEL", LV_SYMBOL_CLOSE,
                       0xFF3B30, 0xFFFFFF, PM_ACTION_CANCEL);

    /* Entrance: dim the app, then let each card settle in sequence. */
    pm_anim_opa(s_root, LV_OPA_TRANSP, 210, 180, 0);
    pm_anim_opa(s_cancel, LV_OPA_TRANSP, LV_OPA_COVER, 180, 20);
    pm_anim_y(s_cancel, -6, 0, 200, 20);

    for (int i = 0; i < 3; ++i)
    {
        lv_obj_t *btn = s_buttons[i];
        lv_obj_set_style_opa(btn, LV_OPA_TRANSP, 0);
        lv_obj_set_style_translate_y(btn, 18, 0);
        /* No transform_zoom on lv_layer_sys() — triggers EPIC without buffer */
        pm_anim_opa(btn, LV_OPA_TRANSP, LV_OPA_COVER, 220, 50 + i * 55);
        pm_anim_y(btn, 18, 0, 260, 50 + i * 55);
    }

    vibrator_buzz(18);
}

void power_menu_close(void)
{
    if (!s_root || s_busy)
        return;
    pm_close_anim();
}

bool power_menu_is_open(void)
{
    return s_root != NULL;
}
