#include <rtdevice.h>
#include <stdlib.h>
#include "app_mem.h"
#include "drv_lcd.h"
#include "gui_app_fwk.h"
#include "littlevgl2rtt.h"
#include "log.h"
#include "lv_ex_data.h"
#include "lv_freetype.h"
#include "lv_ext_resource_manager.h"

LV_IMG_DECLARE(plum_logo_white);
#include "perf/btn_perf.h"
#include "flashdb/fdb.h"
#include "utils/datetime_utils.h"
#include "utils/config_utils.h"
#include "utils/custom_trans_anim.h"
#include "perf/vibrator_perf.h"
#include "perf/crown_pref.h"
#include "utils/gl_styles.h"
#include "utils/battery_status.h"
#include "utils/screen_manager.h"
#include "utils/power_menu.h"

#define APP_WATCH_GUI_TASK_STACK_SIZE 16 * 1024
#define LCD_DEVICE_NAME "lcd"

static struct rt_thread watch_thread;
static rt_device_t lcd_device;
static volatile rt_uint32_t pending_home_navigation;
static volatile rt_uint32_t pending_power_menu;
static volatile rt_uint32_t pending_button_activity;
static volatile int down_button_asleep_swallow;
static volatile int crown_button_asleep_swallow;
static volatile int down_longpress_consumed;
static int down_button_id = -1;
static rt_timer_t down_longpress_timer;

ALIGN(RT_ALIGN_SIZE)
static uint8_t watch_thread_stack[APP_WATCH_GUI_TASK_STACK_SIZE];

#define WATCHFACE_APP_NAME "Watchface"
#define MENU_APP_NAME "MainMenu"

static void boot_splash_set_opa(void *obj, int32_t opa)
{
    lv_obj_t *splash = (lv_obj_t *)obj;
    lv_obj_t *logo = lv_obj_get_child(splash, 0);
    if (logo)
        lv_obj_set_style_img_opa(logo, (lv_opa_t)opa, LV_PART_MAIN);
}

static void boot_splash_set_zoom(void *obj, int32_t zoom)
{
    lv_img_set_zoom((lv_obj_t *)obj, (uint16_t)zoom);
}

static void boot_splash_delete(lv_anim_t *anim)
{
    lv_obj_t *splash = (lv_obj_t *)anim->var;
    if (splash)
        lv_obj_del(splash);
}

/* Forward declaration for watchface cross-fade */
extern void watchface_root_fade_in(void);

static void boot_splash_crossfade_start(lv_anim_t *anim)
{
    (void)anim;
    watchface_root_fade_in();
}

static void boot_splash_show(void)
{
    lv_obj_t *splash = lv_obj_create(lv_layer_top());
    lv_obj_set_size(splash, LV_HOR_RES_MAX, LV_VER_RES_MAX);
    lv_obj_set_pos(splash, 0, 0);
    lv_obj_set_style_bg_color(splash, lv_color_black(), 0);
    lv_obj_set_style_bg_opa(splash, LV_OPA_COVER, 0);
    lv_obj_set_style_border_width(splash, 0, 0);
    lv_obj_set_style_radius(splash, 0, 0);
    lv_obj_set_style_pad_all(splash, 0, 0);
    lv_obj_clear_flag(splash, LV_OBJ_FLAG_SCROLLABLE | LV_OBJ_FLAG_CLICKABLE);

    /* The white Plum mark is compiled with the normal LVGL image resources. */
    lv_obj_t *logo = lv_img_create(splash);
    lv_img_set_src(logo, LV_EXT_IMG_GET(plum_logo_white));
    lv_img_set_pivot(logo, 64, 64);
    lv_img_set_zoom(logo, 192);
    lv_obj_align(logo, LV_ALIGN_CENTER, 0, 0);
    lv_obj_set_style_img_opa(logo, LV_OPA_TRANSP, LV_PART_MAIN);

    /* Phase 1: Fade in (logo zoom + splash fade in) ~700ms */
    lv_anim_t zoom;
    lv_anim_init(&zoom);
    lv_anim_set_var(&zoom, logo);
    lv_anim_set_exec_cb(&zoom, boot_splash_set_zoom);
    lv_anim_set_values(&zoom, 192, LV_IMG_ZOOM_NONE);
    lv_anim_set_time(&zoom, 700);
    lv_anim_set_path_cb(&zoom, lv_anim_path_ease_out);
    lv_anim_start(&zoom);

    lv_anim_t fade_in;
    lv_anim_init(&fade_in);
    lv_anim_set_var(&fade_in, splash);
    lv_anim_set_exec_cb(&fade_in, boot_splash_set_opa);
    lv_anim_set_values(&fade_in, LV_OPA_TRANSP, LV_OPA_COVER);
    lv_anim_set_delay(&fade_in, 100);
    lv_anim_set_time(&fade_in, 450);
    lv_anim_set_path_cb(&fade_in, lv_anim_path_ease_out);
    lv_anim_start(&fade_in);

    /* Phase 2: Hold for random 4-7 seconds, then cross-fade */
    static lv_anim_t cross_fade_out;

    /* Random delay: 4000-7000ms after boot */
    uint32_t hold_delay = 4000 + (rand() % 3001);

    /*
     * Start the watchface fade once, when the splash fade actually begins.
     * An exec callback here previously spawned a new fade animation every
     * frame, creating overlapping animations and unnecessary heap churn.
     */
    lv_anim_init(&cross_fade_out);
    lv_anim_set_var(&cross_fade_out, splash);
    lv_anim_set_exec_cb(&cross_fade_out, boot_splash_set_opa);
    lv_anim_set_values(&cross_fade_out, LV_OPA_COVER, LV_OPA_TRANSP);
    lv_anim_set_delay(&cross_fade_out, hold_delay);
    lv_anim_set_time(&cross_fade_out, 500);
    lv_anim_set_path_cb(&cross_fade_out, lv_anim_path_ease_in);
    lv_anim_set_start_cb(&cross_fade_out, boot_splash_crossfade_start);
    lv_anim_set_ready_cb(&cross_fade_out, boot_splash_delete);
    lv_anim_start(&cross_fade_out);
}
#ifdef BSP_KEY1_ACTIVE_HIGH
    #define DOWN_BUTTON_ACTIVE_POL 1
#else
    #define DOWN_BUTTON_ACTIVE_POL 0
#endif

#ifdef BSP_KEY2_ACTIVE_HIGH
    #define CROWN_BUTTON_ACTIVE_POL 1
#else
    #define CROWN_BUTTON_ACTIVE_POL 0
#endif

/* Button service callbacks may run outside the LVGL thread. Queue only. */
static void queue_home_navigation(void)
{
    rt_base_t level = rt_hw_interrupt_disable();
    pending_home_navigation = 1;
    rt_hw_interrupt_enable(level);
}

static void queue_button_activity(void)
{
    rt_base_t level = rt_hw_interrupt_disable();
    pending_button_activity = 1;
    rt_hw_interrupt_enable(level);
}

static void queue_power_menu(void)
{
    rt_base_t level = rt_hw_interrupt_disable();
    pending_power_menu = 1;
    pending_button_activity = 1;
    rt_hw_interrupt_enable(level);
}

static void down_longpress_timeout(void *parameter)
{
    (void)parameter;
    if (down_button_id < 0)
        return;
    if (!button_is_pressed(down_button_id))
        return;
    down_longpress_consumed = 1;
    queue_power_menu();
}

static void on_down_btn_callback(button_action_t event)
{
    if (event == BUTTON_RELEASED)
    {
        if (down_longpress_timer)
            rt_timer_stop(down_longpress_timer);

        const int consumed = down_longpress_consumed;
        down_longpress_consumed = 0;
        queue_button_activity();

        if (down_button_asleep_swallow)
        {
            down_button_asleep_swallow = 0;
            return;
        }
        if (power_menu_is_open())
            return;

        if (!consumed)
            queue_home_navigation();
        return;
    }

    /* Any non-release event during the wake gesture is swallowed. */
    if (down_button_asleep_swallow)
    {
        queue_button_activity();
        return;
    }

    if (screen_manager_is_asleep())
    {
        down_button_asleep_swallow = 1;
        down_longpress_consumed = 0;
        if (down_longpress_timer)
        {
            rt_timer_stop(down_longpress_timer);
            rt_timer_start(down_longpress_timer);
        }
        queue_button_activity();
        return;
    }

    queue_button_activity();
    if (power_menu_is_open())
        return;

    if (event == BUTTON_PRESSED)
    {
        down_longpress_consumed = 0;
        if (down_longpress_timer)
        {
            rt_timer_stop(down_longpress_timer);
            rt_timer_start(down_longpress_timer);
        }
    }
    else if (event == BUTTON_LONG_PRESSED)
    {
        if (!down_longpress_consumed)
        {
            down_longpress_consumed = 1;
            queue_power_menu();
        }
    }
}

static void on_crown_btn_callback(button_action_t event)
{
    if (event == BUTTON_RELEASED)
    {
        queue_button_activity();
        if (crown_button_asleep_swallow)
            crown_button_asleep_swallow = 0;
        return;
    }

    if (crown_button_asleep_swallow)
    {
        queue_button_activity();
        return;
    }

    if (screen_manager_is_asleep())
    {
        crown_button_asleep_swallow = 1;
        queue_button_activity();
        return;
    }

    queue_button_activity();
    if (power_menu_is_open())
        return;

    if (event == BUTTON_PRESSED)
        queue_home_navigation();
}

static void process_home_navigation(void)
{
    rt_base_t level = rt_hw_interrupt_disable();
    rt_uint32_t pending = pending_home_navigation;
    pending_home_navigation = 0;
    rt_hw_interrupt_enable(level);

    if (!pending)
        return;

    lv_point_t center = {LV_HOR_RES_MAX / 2, LV_VER_RES_MAX / 2};

    /*
     * Digital Crown behaviour, Apple Watch style:
     *   • Watchface  -> Main Menu (expand from centre)
     *   • Main Menu  -> Watchface  (expand from centre)
     *   • Any app    -> Main Menu  (collapse back into the icon that opened it;
     *                               NULL tells the animator to reuse that icon)
     */
    if (gui_app_is_actived(WATCHFACE_APP_NAME))
    {
        cust_trans_anim_config(CUST_ANIM_TYPE_3, NULL, &center, false);
        gui_app_run(MENU_APP_NAME);
    }
    else if (gui_app_is_actived(MENU_APP_NAME))
    {
        cust_trans_anim_config(CUST_ANIM_TYPE_3, NULL, &center, true);
        gui_app_run(WATCHFACE_APP_NAME);
    }
    else
    {
        cust_trans_anim_config(CUST_ANIM_TYPE_3, NULL, NULL, false);
        gui_app_run(MENU_APP_NAME);
    }
}

static void process_button_activity(void)
{
    rt_base_t level = rt_hw_interrupt_disable();
    rt_uint32_t pending = pending_button_activity;
    pending_button_activity = 0;
    rt_hw_interrupt_enable(level);

    if (pending)
        screen_manager_note_input();
}

static void process_power_menu(void)
{
    rt_base_t level = rt_hw_interrupt_disable();
    rt_uint32_t pending = pending_power_menu;
    pending_power_menu = 0;
    rt_hw_interrupt_enable(level);

    if (pending)
    {
        /* A held DOWN press can wake the screen and then request the menu. */
        screen_manager_note_input();
        power_menu_show();
    }
}

static void watch_font_prepare(void)
{
    static const uint16_t medium_sizes[] = {12, 14, 16, 20, 28, 36, 72};
    static const uint16_t black_sizes[] = {14, 16, 20, 36, 72};

    for (uint32_t i = 0; i < sizeof(medium_sizes) / sizeof(medium_sizes[0]); ++i)
    {
        lv_font_t *medium = (lv_font_t *)lvsf_get_font_by_name(
            "SF_Pro_Display_Medium", medium_sizes[i]);
        if (medium)
            medium->fallback = &lv_font_montserrat_16;
    }

    for (uint32_t i = 0; i < sizeof(black_sizes) / sizeof(black_sizes[0]); ++i)
    {
        lv_font_t *medium = (lv_font_t *)lvsf_get_font_by_name(
            "SF_Pro_Display_Medium", black_sizes[i]);
        lv_font_t *black = (lv_font_t *)lvsf_get_font_by_name(
            "SF_Pro_Display_Black", black_sizes[i]);
        if (black)
            black->fallback = medium ? medium : &lv_font_montserrat_16;
    }
}

static void app_watch_entry()
{
    lcd_device = rt_device_find(LCD_DEVICE_NAME);
    rt_err_t r = littlevgl2rtt_init(LCD_DEVICE_NAME);
    RT_ASSERT(RT_EOK == r);

    vibrator_buzz(200);

    lv_ex_data_pool_init();
    resource_init();
    /* Load the bundled SF Pro faces before creating any LVGL labels. */
    lv_freetype_open_font(true);
    watch_font_prepare();

    down_button_id = perf_button_register(BSP_KEY1_PIN, DOWN_BUTTON_ACTIVE_POL);
    perf_button_add_trigger(down_button_id, on_down_btn_callback);
    down_longpress_timer = rt_timer_create("downlp", down_longpress_timeout, RT_NULL,
                                           rt_tick_from_millisecond(900),
                                           RT_TIMER_FLAG_ONE_SHOT | RT_TIMER_FLAG_SOFT_TIMER);

    int crown_btn_id = perf_button_register(BSP_KEY2_PIN, CROWN_BUTTON_ACTIVE_POL);
    perf_button_add_trigger(crown_btn_id, on_crown_btn_callback);

    crown_init();
    gs_init();
    load_configurations(lcd_device);
    battery_status_init();

    gui_app_init(1);
    screen_manager_init(lcd_device);
    /* Apply the bundled vector font as the inherited UI font as well. This
     * covers framework and SDK labels that do not set a font explicitly. */
    const lv_font_t *default_ui_font =
        lvsf_get_font_by_name("SF_Pro_Display_Medium", 20);
    if (default_ui_font)
        lv_obj_set_style_text_font(lv_scr_act(), default_ui_font, LV_PART_MAIN);
    gui_app_run(WATCHFACE_APP_NAME);

    lv_disp_trig_activity(NULL);
    boot_splash_show();

    int ms_delay = 0;

    while (1)
    {
        process_button_activity();
        process_home_navigation();
        process_power_menu();
        ms_delay = lv_timer_handler();

        if (ms_delay > 0)
            rt_thread_mdelay(ms_delay);
    }
}

int app_watch_init(void)
{
    rt_err_t ret = RT_EOK;
    rt_thread_t thread = RT_NULL;

    ret = rt_thread_init(&watch_thread, "app_watch", app_watch_entry, RT_NULL,
                         watch_thread_stack, APP_WATCH_GUI_TASK_STACK_SIZE,
                         RT_THREAD_PRIORITY_MIDDLE, RT_THREAD_TICK_DEFAULT);
    if (RT_EOK != ret)
        return RT_ERROR;

    rt_thread_startup(&watch_thread);

    return RT_EOK;
}

INIT_APP_EXPORT(app_watch_init);