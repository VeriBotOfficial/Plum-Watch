#include "rtconfig.h"
#include <stdio.h>
#include <stdint.h>
#if defined(BSP_USING_PC_SIMULATOR)
#include <windows.h>
#else
#include <time.h>
#endif
#include "lvsf.h"
#include "lvsf_ft_reg.h"
#include "lvsf_gesture.h"
#include <lv_ext_resource_manager.h>
#include <rtthread.h>
#include <rtdevice.h>
#include "gui_app_fwk.h"
#include "littlevgl2rtt.h"
#include "custom_trans_anim.h"
#include "flashdb/fdb.h"
#include "utils/settings_ui.h"
#include "utils/battery_status.h"
#include "utils/screen_manager.h"

LV_IMG_DECLARE(img_settings);

static const lv_font_t *settings_font(uint16_t size)
{
    return sui_font(size);
}

static const lv_font_t *settings_bold_font(uint16_t size)
{
    return sui_bold_font(size);
}

#define APP_ID "Settings"

enum
{
    SETTINGS_PAGE_HOME = 0,
    SETTINGS_PAGE_GENERAL,
    SETTINGS_PAGE_DISPLAY,
    SETTINGS_PAGE_TIME,
    SETTINGS_PAGE_STORAGE,
    SETTINGS_PAGE_ABOUT
};

static rt_device_t settings_lcd;
static lv_timer_t *settings_clock_timer;
static lv_timer_t *settings_battery_timer;
static lv_obj_t *settings_content;
static lv_obj_t *settings_header_title;
static lv_obj_t *settings_back_button;
static lv_obj_t *settings_battery_row;
static int settings_current_page;
static int settings_page_history[8];
static uint8_t settings_page_history_count;
static lv_point_t settings_gesture_start;
static bool settings_gesture_tracking;
static bool settings_gesture_consumed;
static int settings_24_hour = 1;

static const char *const settings_timeout_labels[] =
{
    "5 seconds", "10 seconds", "15 seconds", "30 seconds",
    "1 minute", "2 minutes", "5 minutes", "Never"
};

static const int settings_timeout_values[] =
{
    5, 10, 15, 30, 60, 120, 300, 0
};

static void settings_show_page(int page);
static void settings_navigate_to_page(int page);

static void settings_opa_anim(void *var, int32_t value)
{
    lv_obj_set_style_opa((lv_obj_t *)var, (lv_opa_t)value, 0);
}

static void settings_apply_brightness(int value, bool persist)
{
    if (value < 10) value = 10;
    if (value > 100) value = 100;
    if (settings_lcd)
        rt_device_control(settings_lcd, RTGRAPHIC_CTRL_SET_BRIGHTNESS, &value);
    if (persist)
        kv_set_int("lcd_brightness", value);
}

static void settings_clock_update(lv_timer_t *timer)
{
    if (!timer || !timer->user_data) return;
    char text[8];
    int hour = 0, minute = 0;
#if defined(BSP_USING_PC_SIMULATOR)
    SYSTEMTIME local;
    GetLocalTime(&local);
    hour = (int)local.wHour;
    minute = (int)local.wMinute;
#else
    time_t now = time(RT_NULL);
    struct tm *local = localtime(&now);
    if (!local) return;
    hour = local->tm_hour;
    minute = local->tm_min;
#endif
    if (!settings_24_hour)
    {
        hour %= 12;
        if (hour == 0) hour = 12;
    }
    snprintf(text, sizeof(text), "%02d:%02d", hour, minute);
    lv_label_set_text((lv_obj_t *)timer->user_data, text);
}

static void settings_animate_in(lv_obj_t *obj)
{
    lv_anim_t anim;
    lv_obj_set_style_opa(obj, LV_OPA_TRANSP, 0);
    lv_anim_init(&anim);
    lv_anim_set_var(&anim, obj);
    lv_anim_set_values(&anim, LV_OPA_TRANSP, LV_OPA_COVER);
    lv_anim_set_time(&anim, 150);
    lv_anim_set_path_cb(&anim, lv_anim_path_ease_out);
    lv_anim_set_exec_cb(&anim, settings_opa_anim);
    lv_anim_set_delay(&anim, 8);
    lv_anim_start(&anim);
}

static void settings_battery_update(void)
{
    if (!settings_battery_row)
        return;

    battery_status_t status;
    if (!battery_status_get(&status) || !status.valid)
    {
        sui_info_row_set_value(settings_battery_row, "Unavailable");
        sui_info_row_set_subtitle(settings_battery_row, "No battery sample");
        return;
    }

    char value[8];
    char subtitle[48];
    const char *state = status.charging ? "Charging" :
                        status.full ? "Charged" :
                        status.usb_connected ? "Connected" : "On battery";
    snprintf(value, sizeof(value), "%u%%", status.percent);
    snprintf(subtitle, sizeof(subtitle), "%s - %.2f V", state,
             status.voltage_0p1mv / 10000.0f);
    sui_info_row_set_value(settings_battery_row, value);
    sui_info_row_set_subtitle(settings_battery_row, subtitle);
}

static void settings_battery_timer_cb(lv_timer_t *timer)
{
    (void)timer;
    if (settings_current_page == SETTINGS_PAGE_HOME)
        settings_battery_update();
}

static void settings_switch_cb(bool checked, void *user_data)
{
    (void)user_data;
    settings_24_hour = checked ? 1 : 0;
    kv_set_int("time_format_24h", settings_24_hour);
    settings_clock_update(settings_clock_timer);
}

static void settings_brightness_event(lv_event_t *e)
{
    lv_obj_t *slider = lv_event_get_target(e);
    int value = lv_slider_get_value(slider);
    lv_obj_t *value_label = (lv_obj_t *)lv_event_get_user_data(e);
    char text[8];
    settings_apply_brightness(value, lv_event_get_code(e) == LV_EVENT_RELEASED);
    if (value_label)
    {
        snprintf(text, sizeof(text), "%d%%", value);
        lv_label_set_text(value_label, text);
    }
}

static void settings_timeout_cb(int index, void *user_data)
{
    (void)user_data;
    if (index < 0 || index >= (int)(sizeof(settings_timeout_values) / sizeof(settings_timeout_values[0])))
        return;
    screen_manager_set_timeout_s(settings_timeout_values[index]);
}

static void settings_open_page(lv_event_t *e)
{
    int page = (int)(rt_ubase_t)lv_event_get_user_data(e);
    settings_navigate_to_page(page);
}

static void settings_back_event(lv_event_t *e)
{
    (void)e;
    if (settings_page_history_count > 0)
        settings_show_page(settings_page_history[--settings_page_history_count]);
    else if (settings_current_page != SETTINGS_PAGE_HOME)
        settings_show_page(SETTINGS_PAGE_HOME);
}

static void settings_gesture_event(lv_event_t *e)
{
    lv_event_code_t code = lv_event_get_code(e);
    lv_indev_t *indev = lv_indev_get_act();
    if (!indev) return;

    lv_point_t point;
    lv_indev_get_point(indev, &point);

    if (code == LV_EVENT_PRESSED)
    {
        settings_gesture_start = point;
        settings_gesture_tracking = point.x <= 76;
        settings_gesture_consumed = false;
        return;
    }

    if (code != LV_EVENT_PRESSING || !settings_gesture_tracking ||
        settings_gesture_consumed)
        return;

    const lv_coord_t dx = point.x - settings_gesture_start.x;
    const lv_coord_t dy = point.y - settings_gesture_start.y;
    if (dx >= 56 && LV_ABS(dy) <= 44)
    {
        settings_gesture_consumed = true;
        settings_gesture_tracking = false;
        if (settings_page_history_count > 0)
            settings_show_page(settings_page_history[--settings_page_history_count]);
        else if (settings_current_page != SETTINGS_PAGE_HOME)
            settings_show_page(SETTINGS_PAGE_HOME);
        else
            gui_app_goback();
    }
}

static void settings_navigate_to_page(int page)
{
    if (page == settings_current_page) return;
    if (settings_page_history_count < sizeof(settings_page_history) / sizeof(settings_page_history[0]))
        settings_page_history[settings_page_history_count++] = settings_current_page;
    settings_show_page(page);
}

static void settings_add_menu_row(const char *title, const char *subtitle, int page, uint32_t accent)
{
    const char *symbol = "•";
    switch (page)
    {
    case SETTINGS_PAGE_GENERAL: symbol = "G"; break;
    case SETTINGS_PAGE_DISPLAY: symbol = "D"; break;
    case SETTINGS_PAGE_TIME: symbol = "T"; break;
    case SETTINGS_PAGE_STORAGE: symbol = "S"; break;
    case SETTINGS_PAGE_ABOUT: symbol = "i"; break;
    default: break;
    }

    lv_obj_t *row = sui_menu_row(settings_content, title, subtitle, symbol, accent, 84);
    if (!row) return;
    lv_obj_add_event_cb(row, settings_open_page, LV_EVENT_CLICKED, (void *)(rt_ubase_t)page);
    settings_animate_in(row);
}

static lv_obj_t *settings_add_info(const char *title, const char *subtitle,
                                   const char *value, lv_coord_t height)
{
    lv_obj_t *row = sui_info_row(settings_content, title, subtitle, value,
                                 height > 0 ? height : 68);
    if (row)
        settings_animate_in(row);
    return row;
}

static void settings_display_page(void)
{
    int brightness = kv_get_int("lcd_brightness", 100);
    if (brightness < 10 || brightness > 100) brightness = 100;

    lv_obj_t *card = sui_card(settings_content, 124);
    lv_obj_t *name = lv_label_create(card);
    lv_label_set_text(name, "Brightness");
    lv_obj_set_style_text_color(name, lv_color_hex(sui_theme()->text), 0);
    lv_obj_set_style_text_font(name, settings_bold_font(16), 0);
    lv_obj_align(name, LV_ALIGN_TOP_LEFT, 0, 0);

    lv_obj_t *value = lv_label_create(card);
    char text[8];
    snprintf(text, sizeof(text), "%d%%", brightness);
    lv_label_set_text(value, text);
    lv_obj_set_style_text_color(value, lv_color_hex(sui_theme()->accent), 0);
    lv_obj_set_style_text_font(value, settings_font(14), 0);
    lv_obj_align(value, LV_ALIGN_TOP_RIGHT, 0, 0);

    lv_obj_t *slider = sui_slider_create(card, 10, 100, brightness);
    lv_obj_align(slider, LV_ALIGN_BOTTOM_MID, 0, 0);
    lv_obj_add_event_cb(slider, settings_brightness_event, LV_EVENT_VALUE_CHANGED, value);
    lv_obj_add_event_cb(slider, settings_brightness_event, LV_EVENT_RELEASED, value);
    settings_animate_in(card);

    lv_obj_t *timeout_card = sui_card(settings_content, 180);
    lv_obj_t *timeout_name = lv_label_create(timeout_card);
    lv_label_set_text(timeout_name, "Screen Timeout");
    lv_obj_set_style_text_color(timeout_name, lv_color_hex(sui_theme()->text), 0);
    lv_obj_set_style_text_font(timeout_name, settings_bold_font(16), 0);
    lv_obj_align(timeout_name, LV_ALIGN_TOP_LEFT, 0, 0);

    int current = screen_manager_get_timeout_s();
    int index = 1;
    for (int i = 0; i < (int)(sizeof(settings_timeout_values) / sizeof(settings_timeout_values[0])); ++i)
    {
        if (settings_timeout_values[i] == current)
        {
            index = i;
            break;
        }
    }

    lv_obj_t *picker = sui_picker_create(timeout_card, settings_timeout_labels,
                                         sizeof(settings_timeout_labels) / sizeof(settings_timeout_labels[0]),
                                         index, settings_timeout_cb, NULL);
    if (picker)
        lv_obj_align(picker, LV_ALIGN_TOP_MID, 0, 30);

    lv_obj_t *hint = lv_label_create(timeout_card);
    lv_label_set_text(hint, "Turns off after inactivity. Touch to wake.");
    lv_obj_set_style_text_color(hint, lv_color_hex(sui_theme()->muted), 0);
    lv_obj_set_style_text_font(hint, settings_font(12), 0);
    lv_obj_set_width(hint, LV_PCT(100));
    lv_label_set_long_mode(hint, LV_LABEL_LONG_WRAP);
    lv_obj_align(hint, LV_ALIGN_BOTTOM_LEFT, 0, 0);
    settings_animate_in(timeout_card);
}

static void settings_show_page(int page)
{
    if (!settings_content) return;
    settings_current_page = page;
    settings_battery_row = NULL;
    lv_obj_clean(settings_content);

    if (settings_back_button)
    {
        if (page == SETTINGS_PAGE_HOME)
            lv_obj_add_flag(settings_back_button, LV_OBJ_FLAG_HIDDEN);
        else
            lv_obj_clear_flag(settings_back_button, LV_OBJ_FLAG_HIDDEN);
    }

    const char *title = "Settings";
    switch (page)
    {
    case SETTINGS_PAGE_GENERAL: title = "General"; break;
    case SETTINGS_PAGE_DISPLAY: title = "Display"; break;
    case SETTINGS_PAGE_TIME: title = "Time Format"; break;
    case SETTINGS_PAGE_STORAGE: title = "Storage"; break;
    case SETTINGS_PAGE_ABOUT: title = "About"; break;
    default: break;
    }
    lv_label_set_text(settings_header_title, title);
    lv_obj_align(settings_header_title, LV_ALIGN_LEFT_MID,
                 page == SETTINGS_PAGE_HOME ? 0 : 78, 0);

    if (page == SETTINGS_PAGE_HOME)
    {
        settings_battery_row = settings_add_info("Battery", "Reading...", "--%", 84);
        settings_battery_update();
        settings_add_menu_row("General", NULL, SETTINGS_PAGE_GENERAL, 0x8E8E93);
        settings_add_menu_row("Display", NULL, SETTINGS_PAGE_DISPLAY, 0xA45BE0);
        settings_add_menu_row("Time Format", NULL, SETTINGS_PAGE_TIME, 0x1688F8);
        settings_add_menu_row("Storage", NULL, SETTINGS_PAGE_STORAGE, 0x30C78A);
        settings_add_menu_row("About", NULL, SETTINGS_PAGE_ABOUT, 0xF0A33A);
    }
    else if (page == SETTINGS_PAGE_GENERAL)
    {
        settings_add_info("Model", NULL, "HK 10 Pro Max+", 76);
        settings_add_info("Platform", NULL, "SiFli SF32LB525", 76);
        settings_add_menu_row("Time Format", NULL, SETTINGS_PAGE_TIME, 0x1688F8);
    }
    else if (page == SETTINGS_PAGE_DISPLAY)
    {
        settings_display_page();
    }
    else if (page == SETTINGS_PAGE_TIME)
    {
        lv_obj_t *card = sui_card(settings_content, 84);
        lv_obj_t *name = lv_label_create(card);
        lv_label_set_text(name, "24-hour clock");
        lv_obj_set_style_text_color(name, lv_color_hex(sui_theme()->text), 0);
        lv_obj_set_style_text_font(name, settings_bold_font(16), 0);
        lv_obj_align(name, LV_ALIGN_LEFT_MID, 0, 0);

        lv_obj_t *sw = sui_toggle_create(card, settings_24_hour, settings_switch_cb, NULL);
        if (sw)
            lv_obj_align(sw, LV_ALIGN_RIGHT_MID, 0, 0);
        settings_animate_in(card);
    }
    else if (page == SETTINGS_PAGE_STORAGE)
    {
        rt_uint32_t total = 0, used = 0, max_used = 0;
        char info[64];
        rt_memory_info(&total, &used, &max_used);
        snprintf(info, sizeof(info), "%lu KB", (unsigned long)(used / 1024));
        settings_add_info("Memory in use", NULL, info, 76);
        snprintf(info, sizeof(info), "%lu KB", (unsigned long)(total / 1024));
        settings_add_info("Available memory", NULL, info, 76);
        snprintf(info, sizeof(info), "%lu KB", (unsigned long)(max_used / 1024));
        settings_add_info("Peak usage", NULL, info, 76);
    }
    else if (page == SETTINGS_PAGE_ABOUT)
    {
        settings_add_info("Plum Watch", "Custom firmware", "PlumOS", 76);
        settings_add_info("Creator", NULL, "Doruk Çavdar", 76);
        settings_add_info("Device", NULL, "HK 10 Pro Max+", 76);
        settings_add_info("Chipset", NULL, "SiFli SF32LB525", 76);
    }

    lv_obj_scroll_to_y(settings_content, 0, LV_ANIM_OFF);
}

static void settings_ui_init(lv_obj_t *parent)
{
    sui_init();
    settings_lcd = rt_device_find("lcd");
    settings_24_hour = kv_get_int("time_format_24h", 1) ? 1 : 0;

    lv_obj_t *root = lv_obj_create(parent);
    lv_obj_set_size(root, LV_HOR_RES_MAX, LV_VER_RES_MAX);
    lv_obj_set_style_bg_color(root, lv_color_hex(sui_theme()->bg), 0);
    lv_obj_set_style_bg_opa(root, LV_OPA_COVER, 0);
    lv_obj_set_style_border_width(root, 0, 0);
    lv_obj_set_style_radius(root, 42, 0);
    lv_obj_set_style_clip_corner(root, true, 0);
    /* Keep every control inside the rounded display's safe rectangle. */
    lv_obj_set_style_pad_all(root, 26, 0);
    lv_obj_set_style_pad_row(root, 12, 0);
    lv_obj_clear_flag(root, LV_OBJ_FLAG_SCROLLABLE);

    lv_obj_t *header = lv_obj_create(root);
    lv_obj_set_size(header, LV_PCT(100), 72);
    lv_obj_set_style_bg_opa(header, LV_OPA_TRANSP, 0);
    lv_obj_set_style_border_width(header, 0, 0);
    lv_obj_set_style_pad_all(header, 0, 0);
    lv_obj_clear_flag(header, LV_OBJ_FLAG_SCROLLABLE);
    lv_obj_align(header, LV_ALIGN_TOP_MID, 0, 0);

    settings_back_button = lv_btn_create(header);
    lv_obj_set_size(settings_back_button, 64, 64);
    lv_obj_set_style_bg_color(settings_back_button, lv_color_hex(sui_theme()->card), LV_PART_MAIN);
    lv_obj_set_style_bg_opa(settings_back_button, LV_OPA_COVER, LV_PART_MAIN);
    lv_obj_set_style_radius(settings_back_button, LV_RADIUS_CIRCLE, LV_PART_MAIN);
    lv_obj_set_style_bg_color(settings_back_button, lv_color_hex(sui_theme()->card_pressed), LV_PART_MAIN | LV_STATE_PRESSED);
    lv_obj_set_style_shadow_width(settings_back_button, 0, LV_PART_MAIN);
    lv_obj_set_style_border_width(settings_back_button, 0, LV_PART_MAIN);
    lv_obj_set_style_pad_all(settings_back_button, 0, LV_PART_MAIN);
    lv_obj_add_event_cb(settings_back_button, settings_back_event, LV_EVENT_CLICKED, NULL);
    lv_obj_t *back = lv_label_create(settings_back_button);
    lv_label_set_text(back, LV_SYMBOL_LEFT);
    lv_obj_set_style_text_color(back, lv_color_hex(sui_theme()->accent), 0);
    lv_obj_set_style_text_font(back, &lv_font_montserrat_20, 0);
    lv_obj_center(back);
    lv_obj_add_flag(settings_back_button, LV_OBJ_FLAG_HIDDEN);

    settings_header_title = lv_label_create(header);
    lv_label_set_text(settings_header_title, "Settings");
    lv_obj_set_style_text_color(settings_header_title, lv_color_hex(sui_theme()->accent), 0);
    lv_obj_set_style_text_font(settings_header_title, settings_bold_font(20), 0);
    lv_obj_align(settings_header_title, LV_ALIGN_LEFT_MID, 78, 0);

    lv_obj_t *clock = lv_label_create(header);
    lv_obj_set_style_text_color(clock, lv_color_hex(sui_theme()->text), 0);
    lv_obj_set_style_text_font(clock, settings_font(14), 0);
    lv_obj_align(clock, LV_ALIGN_RIGHT_MID, 0, 0);
    if (settings_clock_timer) lv_timer_del(settings_clock_timer);
    settings_clock_timer = lv_timer_create(settings_clock_update, 60000, clock);
    settings_clock_update(settings_clock_timer);

    settings_content = lv_obj_create(root);
    lv_obj_add_event_cb(settings_content, settings_gesture_event, LV_EVENT_PRESSED, NULL);
    lv_obj_add_event_cb(settings_content, settings_gesture_event, LV_EVENT_PRESSING, NULL);
    lv_obj_set_size(settings_content, LV_PCT(100), LV_VER_RES_MAX - 152);
    lv_obj_set_style_bg_opa(settings_content, LV_OPA_TRANSP, 0);
    lv_obj_set_style_border_width(settings_content, 0, 0);
    lv_obj_set_style_pad_all(settings_content, 0, 0);
    lv_obj_set_style_pad_row(settings_content, 18, 0);
    lv_obj_set_flex_flow(settings_content, LV_FLEX_FLOW_COLUMN);
    lv_obj_set_flex_align(settings_content, LV_FLEX_ALIGN_START, LV_FLEX_ALIGN_CENTER, LV_FLEX_ALIGN_START);
    lv_obj_set_scrollbar_mode(settings_content, LV_SCROLLBAR_MODE_OFF);
    lv_obj_add_flag(settings_content, LV_OBJ_FLAG_SCROLLABLE | LV_OBJ_FLAG_SCROLL_MOMENTUM);
    lv_obj_set_scroll_dir(settings_content, LV_DIR_VER);
    lv_obj_align(settings_content, LV_ALIGN_BOTTOM_MID, 0, 0);

    if (settings_battery_timer) lv_timer_del(settings_battery_timer);
    settings_battery_timer = lv_timer_create(settings_battery_timer_cb, 3000, NULL);

    settings_show_page(SETTINGS_PAGE_HOME);
    settings_apply_brightness(kv_get_int("lcd_brightness", 100), false);
}

static void on_start(void)
{
    /* Settings handles edge-back itself, one page at a time. */
    lvsf_gesture_disable();
    settings_content = RT_NULL;
    settings_battery_row = RT_NULL;
    settings_page_history_count = 0;
    settings_gesture_tracking = false;
    settings_gesture_consumed = false;
    settings_back_button = RT_NULL;
    settings_header_title = RT_NULL;
    settings_ui_init(lv_scr_act());
}

static void on_resume(void)
{
    lvsf_gesture_disable();
}

static void on_pause(void)
{
    lvsf_gesture_enable();
}

static void msg_handler(gui_app_msg_type_t msg, void *param)
{
    (void)param;
    if (msg == GUI_APP_MSG_ONSTART)
        on_start();
    else if (msg == GUI_APP_MSG_ONRESUME)
        on_resume();
    else if (msg == GUI_APP_MSG_ONPAUSE)
        on_pause();
    else if (msg == GUI_APP_MSG_ONSTOP)
    {
        if (settings_clock_timer)
        {
            lv_timer_del(settings_clock_timer);
            settings_clock_timer = NULL;
        }
        if (settings_battery_timer)
        {
            lv_timer_del(settings_battery_timer);
            settings_battery_timer = NULL;
        }
        lvsf_gesture_enable();
        settings_lcd = RT_NULL;
        settings_content = RT_NULL;
        settings_battery_row = RT_NULL;
        settings_back_button = RT_NULL;
        settings_header_title = RT_NULL;
    }
}

static int app_main(intent_t i)
{
    (void)i;
    gui_app_regist_msg_handler(APP_ID, msg_handler);
    return 0;
}

BUILTIN_APP_EXPORT(LV_EXT_STR_ID(Settings),
                   LV_EXT_IMG_GET(img_settings), APP_ID, app_main, 1);
