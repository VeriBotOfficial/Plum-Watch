#include "settings_ui.h"

#include <stdio.h>
#include <string.h>

#include <rtthread.h>

#include "lvsf.h"
#include "lvsf_ft_reg.h"
#include "perf/vibrator_perf.h"

/* ------------------------------------------------------------------------- */
/* Theme                                                                     */
/* ------------------------------------------------------------------------- */

static sui_theme_t s_theme;
static bool s_theme_ready;

static void sui_apply_theme(bool dark)
{
    if (dark)
    {
        s_theme.bg = 0x000000;
        s_theme.card = 0x1C1C1E;
        s_theme.card_pressed = 0x2C2C2E;
        s_theme.track = 0x3A3A3C;
        s_theme.text = 0xF5F5F7;
        s_theme.muted = 0x9A9A9F;
        s_theme.accent = 0x0A84FF;
        s_theme.on_accent = 0xFFFFFF;
        s_theme.success = 0x30D158;
        s_theme.warning = 0xFF9F0A;
        s_theme.danger = 0xFF453A;
    }
    else
    {
        s_theme.bg = 0xF2F2F7;
        s_theme.card = 0xFFFFFF;
        s_theme.card_pressed = 0xE5E5EA;
        s_theme.track = 0xD1D1D6;
        s_theme.text = 0x1C1C1E;
        s_theme.muted = 0x6E6E73;
        s_theme.accent = 0x007AFF;
        s_theme.on_accent = 0xFFFFFF;
        s_theme.success = 0x34C759;
        s_theme.warning = 0xFF9500;
        s_theme.danger = 0xFF3B30;
    }
    s_theme_ready = true;
}

void sui_init(void)
{
    if (!s_theme_ready)
        sui_apply_theme(true);
}

const sui_theme_t *sui_theme(void)
{
    sui_init();
    return &s_theme;
}

void sui_set_dark(bool dark)
{
    sui_apply_theme(dark);
}

const lv_font_t *sui_font(uint16_t size)
{
    const lv_font_t *font = lvsf_get_font_by_name("SF_Pro_Display_Medium", size);
    return font ? font : LV_FONT_DEFAULT;
}

const lv_font_t *sui_bold_font(uint16_t size)
{
    const lv_font_t *font = lvsf_get_font_by_name("SF_Pro_Display_Black", size);
    return font ? font : sui_font(size);
}

/* ------------------------------------------------------------------------- */
/* Animation helpers                                                         */
/* ------------------------------------------------------------------------- */

static void sui_opa_exec(void *var, int32_t value)
{
    lv_obj_set_style_opa((lv_obj_t *)var, (lv_opa_t)value, 0);
}

static void sui_translate_y_exec(void *var, int32_t value)
{
    lv_obj_set_style_translate_y((lv_obj_t *)var, (lv_coord_t)value, 0);
}

static void sui_translate_x_exec(void *var, int32_t value)
{
    lv_obj_set_style_translate_x((lv_obj_t *)var, (lv_coord_t)value, 0);
}

static void sui_zoom_exec(void *var, int32_t value)
{
    lv_obj_set_style_transform_zoom((lv_obj_t *)var, (lv_coord_t)value, 0);
}

static void sui_anim_start_opa(lv_obj_t *obj, lv_opa_t from, lv_opa_t to,
                               uint32_t time, uint32_t delay)
{
    lv_anim_t a;
    lv_anim_del(obj, sui_opa_exec);
    lv_anim_init(&a);
    lv_anim_set_var(&a, obj);
    lv_anim_set_exec_cb(&a, sui_opa_exec);
    lv_anim_set_values(&a, from, to);
    lv_anim_set_time(&a, time);
    lv_anim_set_delay(&a, delay);
    lv_anim_set_path_cb(&a, lv_anim_path_ease_out);
    lv_anim_start(&a);
}

static void sui_anim_start_zoom(lv_obj_t *obj, lv_coord_t from, lv_coord_t to,
                                uint32_t time, uint32_t delay)
{
    lv_anim_t a;
    lv_anim_del(obj, sui_zoom_exec);
    lv_anim_init(&a);
    lv_anim_set_var(&a, obj);
    lv_anim_set_exec_cb(&a, sui_zoom_exec);
    lv_anim_set_values(&a, from, to);
    lv_anim_set_time(&a, time);
    lv_anim_set_delay(&a, delay);
    lv_anim_set_path_cb(&a, lv_anim_path_ease_out);
    lv_anim_start(&a);
}

static void sui_anim_start_translate_x(lv_obj_t *obj, lv_coord_t from, lv_coord_t to,
                                       uint32_t time)
{
    lv_anim_t a;
    lv_anim_del(obj, sui_translate_x_exec);
    lv_anim_init(&a);
    lv_anim_set_var(&a, obj);
    lv_anim_set_exec_cb(&a, sui_translate_x_exec);
    lv_anim_set_values(&a, from, to);
    lv_anim_set_time(&a, time);
    lv_anim_set_path_cb(&a, lv_anim_path_ease_out);
    lv_anim_start(&a);
}

static void sui_center_pivot(lv_obj_t *obj)
{
    lv_obj_update_layout(obj);
    lv_obj_set_style_transform_pivot_x(obj, lv_obj_get_width(obj) / 2, 0);
    lv_obj_set_style_transform_pivot_y(obj, lv_obj_get_height(obj) / 2, 0);
}

static void sui_press_feedback(lv_event_t *e)
{
    lv_event_code_t code = lv_event_get_code(e);
    lv_obj_t *obj = lv_event_get_target(e);
    if (code == LV_EVENT_PRESSED)
    {
        sui_center_pivot(obj);
        sui_anim_start_zoom(obj, LV_IMG_ZOOM_NONE, 244, 90, 0);
    }
    else if (code == LV_EVENT_RELEASED || code == LV_EVENT_PRESS_LOST)
    {
        sui_anim_start_zoom(obj, 244, LV_IMG_ZOOM_NONE, 150, 0);
    }
}

/* ------------------------------------------------------------------------- */
/* Card and rows                                                             */
/* ------------------------------------------------------------------------- */

lv_obj_t *sui_card(lv_obj_t *parent, lv_coord_t height)
{
    sui_init();
    lv_obj_t *card = lv_obj_create(parent);
    lv_obj_set_width(card, LV_PCT(100));
    if (height > 0)
        lv_obj_set_height(card, height);
    else
        lv_obj_set_height(card, LV_SIZE_CONTENT);
    lv_obj_set_style_bg_color(card, lv_color_hex(s_theme.card), 0);
    lv_obj_set_style_bg_opa(card, LV_OPA_COVER, 0);
    lv_obj_set_style_border_width(card, 0, 0);
    lv_obj_set_style_radius(card, 20, 0);
    lv_obj_set_style_pad_all(card, 14, 0);
    lv_obj_set_style_pad_row(card, 8, 0);
    lv_obj_clear_flag(card, LV_OBJ_FLAG_SCROLLABLE);
    lv_obj_add_flag(card, LV_OBJ_FLAG_EVENT_BUBBLE);
    return card;
}

lv_obj_t *sui_menu_row(lv_obj_t *parent, const char *title, const char *subtitle,
                       const char *symbol, uint32_t icon_color, lv_coord_t height)
{
    sui_init();
    lv_obj_t *row = lv_btn_create(parent);
    lv_obj_set_width(row, LV_PCT(100));
    lv_obj_set_height(row, height > 0 ? height : 82);
    lv_obj_set_style_bg_color(row, lv_color_hex(s_theme.card), 0);
    lv_obj_set_style_bg_opa(row, LV_OPA_COVER, 0);
    lv_obj_set_style_bg_color(row, lv_color_hex(s_theme.card_pressed), LV_STATE_PRESSED);
    lv_obj_set_style_radius(row, 20, 0);
    lv_obj_set_style_border_width(row, 0, 0);
    lv_obj_set_style_shadow_width(row, 0, 0);
    lv_obj_set_style_pad_all(row, 0, 0);
    lv_obj_clear_flag(row, LV_OBJ_FLAG_SCROLLABLE);
    lv_obj_add_flag(row, LV_OBJ_FLAG_EVENT_BUBBLE);
    lv_obj_add_event_cb(row, sui_press_feedback, LV_EVENT_ALL, NULL);

    lv_obj_t *icon = lv_obj_create(row);
    lv_obj_set_size(icon, 48, 48);
    lv_obj_set_style_radius(icon, LV_RADIUS_CIRCLE, 0);
    lv_obj_set_style_bg_color(icon, lv_color_hex(icon_color), 0);
    lv_obj_set_style_bg_opa(icon, LV_OPA_COVER, 0);
    lv_obj_set_style_border_width(icon, 0, 0);
    lv_obj_clear_flag(icon, LV_OBJ_FLAG_SCROLLABLE);
    lv_obj_align(icon, LV_ALIGN_LEFT_MID, 14, 0);

    lv_obj_t *glyph = lv_label_create(icon);
    lv_label_set_text(glyph, symbol ? symbol : "");
    lv_obj_set_style_text_color(glyph, lv_color_hex(0xFFFFFF), 0);
    lv_obj_set_style_text_font(glyph, sui_bold_font(16), 0);
    lv_obj_center(glyph);

    lv_obj_t *name = lv_label_create(row);
    lv_label_set_text(name, title ? title : "");
    lv_obj_set_style_text_color(name, lv_color_hex(s_theme.text), 0);
    lv_obj_set_style_text_font(name, sui_bold_font(16), 0);
    if (subtitle && subtitle[0])
    {
        lv_obj_align(name, LV_ALIGN_LEFT_MID, 74, -9);
        lv_obj_t *sub = lv_label_create(row);
        lv_label_set_text(sub, subtitle);
        lv_obj_set_style_text_color(sub, lv_color_hex(s_theme.muted), 0);
        lv_obj_set_style_text_font(sub, sui_font(12), 0);
        lv_obj_align(sub, LV_ALIGN_LEFT_MID, 74, 12);
    }
    else
    {
        lv_obj_align(name, LV_ALIGN_LEFT_MID, 74, 0);
    }

    lv_obj_t *chevron = lv_label_create(row);
    lv_label_set_text(chevron, LV_SYMBOL_RIGHT);
    lv_obj_set_style_text_color(chevron, lv_color_hex(s_theme.muted), 0);
    lv_obj_set_style_text_font(chevron, &lv_font_montserrat_16, 0);
    lv_obj_align(chevron, LV_ALIGN_RIGHT_MID, -14, 0);
    return row;
}

typedef struct
{
    lv_obj_t *value;
    lv_obj_t *subtitle;
} sui_info_ctx_t;

static void sui_info_delete_cb(lv_event_t *e)
{
    sui_info_ctx_t *ctx = (sui_info_ctx_t *)lv_event_get_user_data(e);
    if (ctx)
        lv_mem_free(ctx);
}

lv_obj_t *sui_info_row(lv_obj_t *parent, const char *title, const char *subtitle,
                       const char *value, lv_coord_t height)
{
    sui_init();
    lv_obj_t *row = lv_obj_create(parent);
    lv_obj_set_width(row, LV_PCT(100));
    lv_obj_set_height(row, height > 0 ? height : 68);
    lv_obj_set_style_bg_color(row, lv_color_hex(s_theme.card), 0);
    lv_obj_set_style_bg_opa(row, LV_OPA_COVER, 0);
    lv_obj_set_style_border_width(row, 0, 0);
    lv_obj_set_style_radius(row, 20, 0);
    lv_obj_set_style_pad_all(row, 14, 0);
    lv_obj_clear_flag(row, LV_OBJ_FLAG_SCROLLABLE);
    lv_obj_add_flag(row, LV_OBJ_FLAG_EVENT_BUBBLE);

    lv_obj_t *name = lv_label_create(row);
    lv_label_set_text(name, title ? title : "");
    lv_obj_set_style_text_color(name, lv_color_hex(s_theme.text), 0);
    lv_obj_set_style_text_font(name, sui_bold_font(16), 0);
    lv_obj_align(name, LV_ALIGN_LEFT_MID, 0, subtitle && subtitle[0] ? -10 : 0);

    sui_info_ctx_t *ctx = (sui_info_ctx_t *)lv_mem_alloc(sizeof(sui_info_ctx_t));
    if (ctx)
    {
        memset(ctx, 0, sizeof(*ctx));
        lv_obj_set_user_data(row, ctx);
        lv_obj_add_event_cb(row, sui_info_delete_cb, LV_EVENT_DELETE, ctx);
    }

    if (subtitle && subtitle[0])
    {
        lv_obj_t *sub = lv_label_create(row);
        lv_label_set_text(sub, subtitle);
        lv_obj_set_style_text_color(sub, lv_color_hex(s_theme.muted), 0);
        lv_obj_set_style_text_font(sub, sui_font(12), 0);
        lv_obj_align(sub, LV_ALIGN_LEFT_MID, 0, 12);
        if (ctx)
            ctx->subtitle = sub;
    }

    lv_obj_t *val = lv_label_create(row);
    lv_label_set_text(val, value ? value : "");
    lv_obj_set_style_text_color(val, lv_color_hex(s_theme.muted), 0);
    lv_obj_set_style_text_font(val, sui_font(14), 0);
    lv_obj_align(val, LV_ALIGN_RIGHT_MID, 0, 0);
    if (ctx)
        ctx->value = val;

    return row;
}

void sui_info_row_set_value(lv_obj_t *row, const char *value)
{
    if (!row)
        return;
    sui_info_ctx_t *ctx = (sui_info_ctx_t *)lv_obj_get_user_data(row);
    if (ctx && ctx->value)
        lv_label_set_text(ctx->value, value ? value : "");
}

void sui_info_row_set_subtitle(lv_obj_t *row, const char *subtitle)
{
    if (!row)
        return;
    sui_info_ctx_t *ctx = (sui_info_ctx_t *)lv_obj_get_user_data(row);
    if (ctx && ctx->subtitle)
        lv_label_set_text(ctx->subtitle, subtitle ? subtitle : "");
}

/* ------------------------------------------------------------------------- */
/* Toggle                                                                    */
/* ------------------------------------------------------------------------- */

typedef struct
{
    lv_obj_t *root;
    lv_obj_t *track;
    lv_obj_t *knob;
    bool checked;
    sui_toggle_cb_t cb;
    void *user;
} sui_toggle_ctx_t;

static void sui_toggle_paint(sui_toggle_ctx_t *ctx)
{
    lv_obj_set_style_bg_color(ctx->track,
                              lv_color_hex(ctx->checked ? s_theme.accent : s_theme.track), 0);
    lv_obj_set_x(ctx->knob, ctx->checked ? 27 : 3);
}

static void sui_toggle_apply(sui_toggle_ctx_t *ctx, bool animate)
{
    lv_coord_t target = ctx->checked ? 27 : 3;
    lv_obj_set_style_bg_color(ctx->track,
                              lv_color_hex(ctx->checked ? s_theme.accent : s_theme.track), 0);
    if (animate)
    {
        lv_anim_t a;
        lv_anim_del(ctx->knob, (lv_anim_exec_xcb_t)lv_obj_set_x);
        lv_anim_init(&a);
        lv_anim_set_var(&a, ctx->knob);
        lv_anim_set_exec_cb(&a, (lv_anim_exec_xcb_t)lv_obj_set_x);
        lv_anim_set_values(&a, lv_obj_get_x(ctx->knob), target);
        lv_anim_set_time(&a, 180);
        lv_anim_set_path_cb(&a, lv_anim_path_ease_out);
        lv_anim_start(&a);
    }
    else
    {
        lv_obj_set_x(ctx->knob, target);
    }
}

static void sui_toggle_event(lv_event_t *e)
{
    lv_event_code_t code = lv_event_get_code(e);
    lv_obj_t *root = lv_event_get_target(e);
    sui_toggle_ctx_t *ctx = (sui_toggle_ctx_t *)lv_obj_get_user_data(root);
    if (!ctx)
        return;

    if (code == LV_EVENT_CLICKED)
    {
        ctx->checked = !ctx->checked;
        sui_toggle_apply(ctx, true);
        vibrator_buzz(10);
        if (ctx->cb)
            ctx->cb(ctx->checked, ctx->user);
    }
    else if (code == LV_EVENT_PRESSED)
    {
        sui_center_pivot(ctx->knob);
        sui_anim_start_zoom(ctx->knob, LV_IMG_ZOOM_NONE, 276, 90, 0);
    }
    else if (code == LV_EVENT_RELEASED || code == LV_EVENT_PRESS_LOST)
    {
        sui_anim_start_zoom(ctx->knob, 276, LV_IMG_ZOOM_NONE, 150, 0);
    }
}

static void sui_toggle_delete_cb(lv_event_t *e)
{
    sui_toggle_ctx_t *ctx = (sui_toggle_ctx_t *)lv_event_get_user_data(e);
    if (ctx)
        lv_mem_free(ctx);
}

lv_obj_t *sui_toggle_create(lv_obj_t *parent, bool checked,
                            sui_toggle_cb_t cb, void *user_data)
{
    sui_init();
    sui_toggle_ctx_t *ctx = (sui_toggle_ctx_t *)lv_mem_alloc(sizeof(sui_toggle_ctx_t));
    if (!ctx)
        return NULL;
    memset(ctx, 0, sizeof(*ctx));
    ctx->checked = checked;
    ctx->cb = cb;
    ctx->user = user_data;

    lv_obj_t *root = lv_obj_create(parent);
    lv_obj_set_size(root, 56, 32);
    lv_obj_set_style_bg_opa(root, LV_OPA_TRANSP, 0);
    lv_obj_set_style_border_width(root, 0, 0);
    lv_obj_set_style_pad_all(root, 0, 0);
    lv_obj_clear_flag(root, LV_OBJ_FLAG_SCROLLABLE);
    lv_obj_add_flag(root, LV_OBJ_FLAG_CLICKABLE);
    lv_obj_add_flag(root, LV_OBJ_FLAG_OVERFLOW_VISIBLE);

    lv_obj_t *track = lv_obj_create(root);
    lv_obj_set_size(track, 56, 32);
    lv_obj_set_pos(track, 0, 0);
    lv_obj_set_style_radius(track, LV_RADIUS_CIRCLE, 0);
    lv_obj_set_style_bg_opa(track, LV_OPA_COVER, 0);
    lv_obj_set_style_border_width(track, 0, 0);
    lv_obj_clear_flag(track, LV_OBJ_FLAG_SCROLLABLE);
    lv_obj_add_flag(track, LV_OBJ_FLAG_IGNORE_LAYOUT);

    lv_obj_t *knob = lv_obj_create(root);
    lv_obj_set_size(knob, 26, 26);
    lv_obj_set_pos(knob, checked ? 27 : 3, 3);
    lv_obj_set_style_radius(knob, LV_RADIUS_CIRCLE, 0);
    lv_obj_set_style_bg_color(knob, lv_color_hex(0xFFFFFF), 0);
    lv_obj_set_style_bg_opa(knob, LV_OPA_COVER, 0);
    lv_obj_set_style_border_width(knob, 0, 0);
    lv_obj_set_style_shadow_width(knob, 5, 0);
    lv_obj_set_style_shadow_opa(knob, 48, 0);
    lv_obj_set_style_shadow_color(knob, lv_color_hex(0x000000), 0);
    lv_obj_set_style_shadow_ofs_y(knob, 1, 0);
    lv_obj_clear_flag(knob, LV_OBJ_FLAG_SCROLLABLE);
    lv_obj_add_flag(knob, LV_OBJ_FLAG_IGNORE_LAYOUT);

    ctx->root = root;
    ctx->track = track;
    ctx->knob = knob;
    lv_obj_set_user_data(root, ctx);
    sui_toggle_paint(ctx);

    lv_obj_add_event_cb(root, sui_toggle_event, LV_EVENT_ALL, NULL);
    lv_obj_add_event_cb(root, sui_toggle_delete_cb, LV_EVENT_DELETE, ctx);
    return root;
}

bool sui_toggle_get(lv_obj_t *toggle)
{
    if (!toggle)
        return false;
    sui_toggle_ctx_t *ctx = (sui_toggle_ctx_t *)lv_obj_get_user_data(toggle);
    return ctx ? ctx->checked : false;
}

void sui_toggle_set(lv_obj_t *toggle, bool checked, bool animate)
{
    if (!toggle)
        return;
    sui_toggle_ctx_t *ctx = (sui_toggle_ctx_t *)lv_obj_get_user_data(toggle);
    if (!ctx || ctx->checked == checked)
        return;
    ctx->checked = checked;
    sui_toggle_apply(ctx, animate);
}

/* ------------------------------------------------------------------------- */
/* Slider                                                                    */
/* ------------------------------------------------------------------------- */

lv_obj_t *sui_slider_create(lv_obj_t *parent, int min, int max, int value)
{
    sui_init();
    lv_obj_t *slider = lv_slider_create(parent);
    lv_obj_set_width(slider, LV_PCT(100));
    lv_obj_set_height(slider, 12);
    lv_obj_add_flag(slider, LV_OBJ_FLAG_OVERFLOW_VISIBLE);
    lv_obj_add_flag(slider, LV_OBJ_FLAG_EVENT_BUBBLE);
    lv_obj_set_ext_click_area(slider, 14);
    lv_slider_set_range(slider, min, max);
    lv_slider_set_value(slider, value, LV_ANIM_OFF);

    lv_obj_set_style_bg_color(slider, lv_color_hex(s_theme.track), LV_PART_MAIN);
    lv_obj_set_style_bg_opa(slider, LV_OPA_COVER, LV_PART_MAIN);
    lv_obj_set_style_radius(slider, LV_RADIUS_CIRCLE, LV_PART_MAIN);
    lv_obj_set_style_bg_color(slider, lv_color_hex(s_theme.accent), LV_PART_INDICATOR);
    lv_obj_set_style_bg_opa(slider, LV_OPA_COVER, LV_PART_INDICATOR);
    lv_obj_set_style_radius(slider, LV_RADIUS_CIRCLE, LV_PART_INDICATOR);
    lv_obj_set_style_bg_color(slider, lv_color_hex(0xFFFFFF), LV_PART_KNOB);
    lv_obj_set_style_bg_opa(slider, LV_OPA_COVER, LV_PART_KNOB);
    lv_obj_set_style_radius(slider, LV_RADIUS_CIRCLE, LV_PART_KNOB);
    lv_obj_set_style_pad_all(slider, 8, LV_PART_KNOB);
    lv_obj_set_style_shadow_width(slider, 7, LV_PART_KNOB);
    lv_obj_set_style_shadow_opa(slider, 40, LV_PART_KNOB);
    lv_obj_set_style_shadow_color(slider, lv_color_hex(0x000000), LV_PART_KNOB);
    lv_obj_set_style_shadow_ofs_y(slider, 1, LV_PART_KNOB);
    return slider;
}

void sui_slider_set_value(lv_obj_t *slider, int value, bool animate)
{
    if (!slider)
        return;
    lv_slider_set_value(slider, value, animate ? LV_ANIM_ON : LV_ANIM_OFF);
}

/* ------------------------------------------------------------------------- */
/* Picker                                                                    */
/* ------------------------------------------------------------------------- */

#define SUI_PICKER_MAX_DOTS 12

typedef struct
{
    lv_obj_t *root;
    lv_obj_t *label;
    lv_obj_t *pill;
    lv_obj_t *dots[SUI_PICKER_MAX_DOTS];
    int dot_count;
    int count;
    int index;
    const char *const *labels;
    sui_picker_cb_t cb;
    void *user;
} sui_picker_ctx_t;

static void sui_picker_dots_update(sui_picker_ctx_t *ctx, bool animate)
{
    for (int i = 0; i < ctx->dot_count; ++i)
    {
        lv_coord_t width = (i == ctx->index) ? 14 : 5;
        lv_obj_set_style_bg_color(ctx->dots[i],
                                  lv_color_hex(i == ctx->index ? s_theme.accent : s_theme.muted), 0);
        lv_obj_set_style_bg_opa(ctx->dots[i], i == ctx->index ? LV_OPA_COVER : 90, 0);
        if (animate)
        {
            lv_anim_t a;
            lv_anim_del(ctx->dots[i], (lv_anim_exec_xcb_t)lv_obj_set_width);
            lv_anim_init(&a);
            lv_anim_set_var(&a, ctx->dots[i]);
            lv_anim_set_exec_cb(&a, (lv_anim_exec_xcb_t)lv_obj_set_width);
            lv_anim_set_values(&a, lv_obj_get_width(ctx->dots[i]), width);
            lv_anim_set_time(&a, 160);
            lv_anim_set_path_cb(&a, lv_anim_path_ease_out);
            lv_anim_start(&a);
        }
        else
        {
            lv_obj_set_width(ctx->dots[i], width);
        }
    }
}

static void sui_picker_show(sui_picker_ctx_t *ctx, int index, bool animate, bool notify)
{
    if (ctx->count <= 0)
        return;
    if (index < 0)
        index = ctx->count - 1;
    if (index >= ctx->count)
        index = 0;
    if (index == ctx->index)
        return;

    int old = ctx->index;
    ctx->index = index;
    lv_label_set_text(ctx->label, ctx->labels[index]);
    lv_obj_set_style_text_opa(ctx->label, LV_OPA_COVER, 0);

    if (animate)
    {
        lv_anim_t a;
        lv_anim_del(ctx->label, sui_opa_exec);
        lv_anim_init(&a);
        lv_anim_set_var(&a, ctx->label);
        lv_anim_set_exec_cb(&a, sui_opa_exec);
        lv_anim_set_values(&a, LV_OPA_TRANSP, LV_OPA_COVER);
        lv_anim_set_time(&a, 170);
        lv_anim_set_path_cb(&a, lv_anim_path_ease_out);
        lv_anim_start(&a);
        sui_anim_start_translate_x(ctx->label, index > old ? 12 : -12, 0, 170);
        sui_anim_start_zoom(ctx->pill, 248, LV_IMG_ZOOM_NONE, 190, 0);
    }

    sui_picker_dots_update(ctx, animate);
    if (notify && ctx->cb)
        ctx->cb(ctx->index, ctx->user);
}

static void sui_picker_arrow_event(lv_event_t *e)
{
    lv_obj_t *btn = lv_event_get_target(e);
    lv_obj_t *root = lv_obj_get_parent(btn);
    sui_picker_ctx_t *ctx = (sui_picker_ctx_t *)lv_obj_get_user_data(root);
    if (!ctx)
        return;

    int direction = (int)(rt_ubase_t)lv_event_get_user_data(e);
    sui_picker_show(ctx, ctx->index + direction, true, true);
    vibrator_buzz(7);
}

static void sui_picker_btn_press(lv_event_t *e)
{
    lv_event_code_t code = lv_event_get_code(e);
    lv_obj_t *btn = lv_event_get_target(e);
    if (code == LV_EVENT_PRESSED)
    {
        sui_center_pivot(btn);
        sui_anim_start_zoom(btn, LV_IMG_ZOOM_NONE, 236, 80, 0);
    }
    else if (code == LV_EVENT_RELEASED || code == LV_EVENT_PRESS_LOST)
    {
        sui_anim_start_zoom(btn, 236, LV_IMG_ZOOM_NONE, 140, 0);
    }
}

static void sui_picker_delete_cb(lv_event_t *e)
{
    sui_picker_ctx_t *ctx = (sui_picker_ctx_t *)lv_event_get_user_data(e);
    if (ctx)
        lv_mem_free(ctx);
}

lv_obj_t *sui_picker_create(lv_obj_t *parent, const char *const *labels, int count,
                            int index, sui_picker_cb_t cb, void *user_data)
{
    sui_init();
    if (!labels || count <= 0)
        return NULL;
    if (index < 0 || index >= count)
        index = 0;

    sui_picker_ctx_t *ctx = (sui_picker_ctx_t *)lv_mem_alloc(sizeof(sui_picker_ctx_t));
    if (!ctx)
        return NULL;
    memset(ctx, 0, sizeof(*ctx));
    ctx->count = count;
    ctx->dot_count = count <= SUI_PICKER_MAX_DOTS ? count : 0;
    ctx->index = index;
    ctx->labels = labels;
    ctx->cb = cb;
    ctx->user = user_data;

    lv_obj_t *root = lv_obj_create(parent);
    lv_obj_set_width(root, LV_PCT(100));
    lv_obj_set_height(root, 92);
    lv_obj_set_style_bg_opa(root, LV_OPA_TRANSP, 0);
    lv_obj_set_style_border_width(root, 0, 0);
    lv_obj_set_style_pad_all(root, 0, 0);
    lv_obj_clear_flag(root, LV_OBJ_FLAG_SCROLLABLE);
    ctx->root = root;

    lv_obj_t *pill = lv_obj_create(root);
    lv_obj_set_size(pill, 184, 52);
    lv_obj_set_style_bg_color(pill, lv_color_hex(s_theme.track), 0);
    lv_obj_set_style_bg_opa(pill, 90, 0);
    lv_obj_set_style_radius(pill, LV_RADIUS_CIRCLE, 0);
    lv_obj_set_style_border_width(pill, 0, 0);
    lv_obj_clear_flag(pill, LV_OBJ_FLAG_SCROLLABLE);
    lv_obj_align(pill, LV_ALIGN_TOP_MID, 0, 4);
    ctx->pill = pill;

    lv_obj_t *value = lv_label_create(root);
    lv_label_set_text(value, labels[index]);
    lv_obj_set_style_text_color(value, lv_color_hex(s_theme.text), 0);
    lv_obj_set_style_text_font(value, sui_bold_font(24), 0);
    lv_obj_align(value, LV_ALIGN_TOP_MID, 0, 16);
    ctx->label = value;

    lv_obj_t *left = lv_btn_create(root);
    lv_obj_set_size(left, 46, 46);
    lv_obj_set_style_radius(left, LV_RADIUS_CIRCLE, 0);
    lv_obj_set_style_bg_color(left, lv_color_hex(s_theme.card_pressed), 0);
    lv_obj_set_style_bg_opa(left, LV_OPA_COVER, 0);
    lv_obj_set_style_border_width(left, 0, 0);
    lv_obj_set_style_shadow_width(left, 0, 0);
    lv_obj_set_style_pad_all(left, 0, 0);
    lv_obj_align(left, LV_ALIGN_TOP_LEFT, 4, 7);
    lv_obj_t *left_glyph = lv_label_create(left);
    lv_label_set_text(left_glyph, LV_SYMBOL_LEFT);
    lv_obj_set_style_text_color(left_glyph, lv_color_hex(s_theme.accent), 0);
    lv_obj_set_style_text_font(left_glyph, &lv_font_montserrat_16, 0);
    lv_obj_center(left_glyph);
    lv_obj_add_event_cb(left, sui_picker_arrow_event, LV_EVENT_CLICKED, (void *)(rt_ubase_t)-1);
    lv_obj_add_event_cb(left, sui_picker_btn_press, LV_EVENT_ALL, NULL);

    lv_obj_t *right = lv_btn_create(root);
    lv_obj_set_size(right, 46, 46);
    lv_obj_set_style_radius(right, LV_RADIUS_CIRCLE, 0);
    lv_obj_set_style_bg_color(right, lv_color_hex(s_theme.card_pressed), 0);
    lv_obj_set_style_bg_opa(right, LV_OPA_COVER, 0);
    lv_obj_set_style_border_width(right, 0, 0);
    lv_obj_set_style_shadow_width(right, 0, 0);
    lv_obj_set_style_pad_all(right, 0, 0);
    lv_obj_align(right, LV_ALIGN_TOP_RIGHT, -4, 7);
    lv_obj_t *right_glyph = lv_label_create(right);
    lv_label_set_text(right_glyph, LV_SYMBOL_RIGHT);
    lv_obj_set_style_text_color(right_glyph, lv_color_hex(s_theme.accent), 0);
    lv_obj_set_style_text_font(right_glyph, &lv_font_montserrat_16, 0);
    lv_obj_center(right_glyph);
    lv_obj_add_event_cb(right, sui_picker_arrow_event, LV_EVENT_CLICKED, (void *)(rt_ubase_t)1);
    lv_obj_add_event_cb(right, sui_picker_btn_press, LV_EVENT_ALL, NULL);

    if (ctx->dot_count > 0)
    {
        lv_obj_t *dots = lv_obj_create(root);
        lv_obj_set_size(dots, LV_SIZE_CONTENT, 8);
        lv_obj_set_style_bg_opa(dots, LV_OPA_TRANSP, 0);
        lv_obj_set_style_border_width(dots, 0, 0);
        lv_obj_set_style_pad_all(dots, 0, 0);
        lv_obj_set_style_pad_column(dots, 6, 0);
        lv_obj_set_flex_flow(dots, LV_FLEX_FLOW_ROW);
        lv_obj_set_flex_align(dots, LV_FLEX_ALIGN_CENTER, LV_FLEX_ALIGN_CENTER, LV_FLEX_ALIGN_CENTER);
        lv_obj_clear_flag(dots, LV_OBJ_FLAG_SCROLLABLE);
        lv_obj_align(dots, LV_ALIGN_BOTTOM_MID, 0, -3);
        for (int i = 0; i < ctx->dot_count; ++i)
        {
            lv_obj_t *dot = lv_obj_create(dots);
            lv_obj_set_size(dot, i == index ? 14 : 5, 5);
            lv_obj_set_style_radius(dot, LV_RADIUS_CIRCLE, 0);
            lv_obj_set_style_bg_color(dot,
                                      lv_color_hex(i == index ? s_theme.accent : s_theme.muted), 0);
            lv_obj_set_style_bg_opa(dot, i == index ? LV_OPA_COVER : 90, 0);
            lv_obj_set_style_border_width(dot, 0, 0);
            lv_obj_clear_flag(dot, LV_OBJ_FLAG_SCROLLABLE);
            ctx->dots[i] = dot;
        }
    }

    lv_obj_set_user_data(root, ctx);
    lv_obj_add_event_cb(root, sui_picker_delete_cb, LV_EVENT_DELETE, ctx);
    return root;
}

int sui_picker_get_index(lv_obj_t *picker)
{
    if (!picker)
        return 0;
    sui_picker_ctx_t *ctx = (sui_picker_ctx_t *)lv_obj_get_user_data(picker);
    return ctx ? ctx->index : 0;
}

void sui_picker_set_index(lv_obj_t *picker, int index, bool animate, bool notify)
{
    if (!picker)
        return;
    sui_picker_ctx_t *ctx = (sui_picker_ctx_t *)lv_obj_get_user_data(picker);
    if (ctx)
        sui_picker_show(ctx, index, animate, notify);
}

/* ------------------------------------------------------------------------- */
/* Stepper                                                                   */
/* ------------------------------------------------------------------------- */

typedef struct
{
    lv_obj_t *root;
    lv_obj_t *label;
    int value;
    int min;
    int max;
    int step;
    const char *unit;
    sui_stepper_cb_t cb;
    void *user;
} sui_stepper_ctx_t;

static void sui_stepper_paint(sui_stepper_ctx_t *ctx, int direction, bool animate)
{
    char text[32];
    if (ctx->unit && ctx->unit[0])
        snprintf(text, sizeof(text), "%d%s", ctx->value, ctx->unit);
    else
        snprintf(text, sizeof(text), "%d", ctx->value);
    lv_label_set_text(ctx->label, text);
    if (animate)
    {
        sui_anim_start_opa(ctx->label, LV_OPA_TRANSP, LV_OPA_COVER, 150, 0);
        sui_anim_start_translate_x(ctx->label, direction * 8, 0, 150);
    }
}

static void sui_stepper_btn_event(lv_event_t *e)
{
    lv_obj_t *btn = lv_event_get_target(e);
    lv_obj_t *root = lv_obj_get_parent(btn);
    sui_stepper_ctx_t *ctx = (sui_stepper_ctx_t *)lv_obj_get_user_data(root);
    if (!ctx)
        return;

    int direction = (int)(rt_ubase_t)lv_event_get_user_data(e);
    int next = ctx->value + direction * ctx->step;
    if (next < ctx->min)
        next = ctx->min;
    if (next > ctx->max)
        next = ctx->max;
    if (next != ctx->value)
    {
        ctx->value = next;
        sui_stepper_paint(ctx, direction, true);
        vibrator_buzz(7);
        if (ctx->cb)
            ctx->cb(ctx->value, ctx->user);
    }
}

static void sui_stepper_delete_cb(lv_event_t *e)
{
    sui_stepper_ctx_t *ctx = (sui_stepper_ctx_t *)lv_event_get_user_data(e);
    if (ctx)
        lv_mem_free(ctx);
}

lv_obj_t *sui_stepper_create(lv_obj_t *parent, int min, int max, int step, int value,
                             const char *unit, sui_stepper_cb_t cb, void *user_data)
{
    sui_init();
    if (step <= 0)
        step = 1;
    if (value < min)
        value = min;
    if (value > max)
        value = max;

    sui_stepper_ctx_t *ctx = (sui_stepper_ctx_t *)lv_mem_alloc(sizeof(sui_stepper_ctx_t));
    if (!ctx)
        return NULL;
    memset(ctx, 0, sizeof(*ctx));
    ctx->value = value;
    ctx->min = min;
    ctx->max = max;
    ctx->step = step;
    ctx->unit = unit;
    ctx->cb = cb;
    ctx->user = user_data;

    lv_obj_t *root = lv_obj_create(parent);
    lv_obj_set_width(root, LV_PCT(100));
    lv_obj_set_height(root, 58);
    lv_obj_set_style_bg_opa(root, LV_OPA_TRANSP, 0);
    lv_obj_set_style_border_width(root, 0, 0);
    lv_obj_set_style_pad_all(root, 0, 0);
    lv_obj_clear_flag(root, LV_OBJ_FLAG_SCROLLABLE);
    ctx->root = root;

    lv_obj_t *minus = lv_btn_create(root);
    lv_obj_set_size(minus, 46, 46);
    lv_obj_set_style_radius(minus, LV_RADIUS_CIRCLE, 0);
    lv_obj_set_style_bg_color(minus, lv_color_hex(s_theme.card_pressed), 0);
    lv_obj_set_style_bg_opa(minus, LV_OPA_COVER, 0);
    lv_obj_set_style_border_width(minus, 0, 0);
    lv_obj_set_style_shadow_width(minus, 0, 0);
    lv_obj_set_style_pad_all(minus, 0, 0);
    lv_obj_align(minus, LV_ALIGN_LEFT_MID, 0, 0);
    lv_obj_t *minus_glyph = lv_label_create(minus);
    lv_label_set_text(minus_glyph, LV_SYMBOL_MINUS);
    lv_obj_set_style_text_color(minus_glyph, lv_color_hex(s_theme.text), 0);
    lv_obj_set_style_text_font(minus_glyph, &lv_font_montserrat_20, 0);
    lv_obj_center(minus_glyph);
    lv_obj_add_event_cb(minus, sui_stepper_btn_event, LV_EVENT_CLICKED, (void *)(rt_ubase_t)-1);

    lv_obj_t *plus = lv_btn_create(root);
    lv_obj_set_size(plus, 46, 46);
    lv_obj_set_style_radius(plus, LV_RADIUS_CIRCLE, 0);
    lv_obj_set_style_bg_color(plus, lv_color_hex(s_theme.accent), 0);
    lv_obj_set_style_bg_opa(plus, LV_OPA_COVER, 0);
    lv_obj_set_style_border_width(plus, 0, 0);
    lv_obj_set_style_shadow_width(plus, 0, 0);
    lv_obj_set_style_pad_all(plus, 0, 0);
    lv_obj_align(plus, LV_ALIGN_RIGHT_MID, 0, 0);
    lv_obj_t *plus_glyph = lv_label_create(plus);
    lv_label_set_text(plus_glyph, LV_SYMBOL_PLUS);
    lv_obj_set_style_text_color(plus_glyph, lv_color_hex(s_theme.on_accent), 0);
    lv_obj_set_style_text_font(plus_glyph, &lv_font_montserrat_20, 0);
    lv_obj_center(plus_glyph);
    lv_obj_add_event_cb(plus, sui_stepper_btn_event, LV_EVENT_CLICKED, (void *)(rt_ubase_t)1);

    lv_obj_t *label = lv_label_create(root);
    lv_obj_set_style_text_color(label, lv_color_hex(s_theme.text), 0);
    lv_obj_set_style_text_font(label, sui_bold_font(26), 0);
    lv_obj_center(label);
    ctx->label = label;
    sui_stepper_paint(ctx, 0, false);

    lv_obj_set_user_data(root, ctx);
    lv_obj_add_event_cb(root, sui_stepper_delete_cb, LV_EVENT_DELETE, ctx);
    return root;
}

int sui_stepper_get_value(lv_obj_t *stepper)
{
    if (!stepper)
        return 0;
    sui_stepper_ctx_t *ctx = (sui_stepper_ctx_t *)lv_obj_get_user_data(stepper);
    return ctx ? ctx->value : 0;
}

void sui_stepper_set_value(lv_obj_t *stepper, int value, bool notify)
{
    if (!stepper)
        return;
    sui_stepper_ctx_t *ctx = (sui_stepper_ctx_t *)lv_obj_get_user_data(stepper);
    if (!ctx)
        return;
    if (value < ctx->min)
        value = ctx->min;
    if (value > ctx->max)
        value = ctx->max;
    if (value == ctx->value)
        return;
    int direction = value > ctx->value ? 1 : -1;
    ctx->value = value;
    sui_stepper_paint(ctx, direction, true);
    if (notify && ctx->cb)
        ctx->cb(ctx->value, ctx->user);
}

/* ------------------------------------------------------------------------- */
/* Progress                                                                  */
/* ------------------------------------------------------------------------- */

lv_obj_t *sui_progress_create(lv_obj_t *parent, int value)
{
    sui_init();
    lv_obj_t *bar = lv_bar_create(parent);
    lv_obj_set_width(bar, LV_PCT(100));
    lv_obj_set_height(bar, 8);
    lv_bar_set_range(bar, 0, 100);
    lv_bar_set_value(bar, value, LV_ANIM_OFF);
    lv_obj_set_style_bg_color(bar, lv_color_hex(s_theme.track), LV_PART_MAIN);
    lv_obj_set_style_bg_opa(bar, LV_OPA_COVER, LV_PART_MAIN);
    lv_obj_set_style_radius(bar, LV_RADIUS_CIRCLE, LV_PART_MAIN);
    lv_obj_set_style_bg_color(bar, lv_color_hex(s_theme.accent), LV_PART_INDICATOR);
    lv_obj_set_style_bg_opa(bar, LV_OPA_COVER, LV_PART_INDICATOR);
    lv_obj_set_style_radius(bar, LV_RADIUS_CIRCLE, LV_PART_INDICATOR);
    return bar;
}

void sui_progress_set_value(lv_obj_t *bar, int value, bool animate)
{
    if (!bar)
        return;
    lv_bar_set_value(bar, value, animate ? LV_ANIM_ON : LV_ANIM_OFF);
}

/* ------------------------------------------------------------------------- */
/* Dropdown                                                                  */
/* ------------------------------------------------------------------------- */

lv_obj_t *sui_dropdown_create(lv_obj_t *parent, const char *options, uint16_t selected)
{
    sui_init();
    lv_obj_t *dropdown = lv_dropdown_create(parent);
    lv_dropdown_set_options(dropdown, options);
    lv_dropdown_set_selected(dropdown, selected);
    lv_obj_set_width(dropdown, LV_PCT(100));
    lv_obj_set_height(dropdown, 52);
    lv_obj_set_style_bg_color(dropdown, lv_color_hex(s_theme.card_pressed), 0);
    lv_obj_set_style_bg_opa(dropdown, LV_OPA_COVER, 0);
    lv_obj_set_style_border_width(dropdown, 0, 0);
    lv_obj_set_style_radius(dropdown, 16, 0);
    lv_obj_set_style_pad_left(dropdown, 14, 0);
    lv_obj_set_style_pad_right(dropdown, 40, 0);
    lv_obj_set_style_text_color(dropdown, lv_color_hex(s_theme.text), 0);
    lv_obj_set_style_text_font(dropdown, sui_font(16), 0);

    lv_obj_t *list = lv_dropdown_get_list(dropdown);
    if (list)
    {
        lv_obj_set_style_bg_color(list, lv_color_hex(s_theme.card), 0);
        lv_obj_set_style_bg_opa(list, LV_OPA_COVER, 0);
        lv_obj_set_style_border_width(list, 0, 0);
        lv_obj_set_style_radius(list, 16, 0);
        lv_obj_set_style_text_color(list, lv_color_hex(s_theme.text), 0);
        lv_obj_set_style_text_font(list, sui_font(16), 0);
    }
    return dropdown;
}

/* ------------------------------------------------------------------------- */
/* Expandable section                                                        */
/* ------------------------------------------------------------------------- */

typedef struct
{
    lv_obj_t *section;
    lv_obj_t *content;
    lv_obj_t *chevron;
    bool expanded;
} sui_section_ctx_t;

static void sui_section_content_hidden_cb(lv_anim_t *a)
{
    lv_obj_t *content = (lv_obj_t *)a->var;
    if (content)
        lv_obj_add_flag(content, LV_OBJ_FLAG_HIDDEN);
}

static void sui_section_toggle_event(lv_event_t *e)
{
    if (lv_event_get_code(e) != LV_EVENT_CLICKED)
        return;
    lv_obj_t *header = lv_event_get_target(e);
    lv_obj_t *section = lv_obj_get_parent(header);
    sui_section_ctx_t *ctx = (sui_section_ctx_t *)lv_obj_get_user_data(section);
    if (!ctx)
        return;

    ctx->expanded = !ctx->expanded;

    if (ctx->expanded)
    {
        lv_obj_clear_flag(ctx->content, LV_OBJ_FLAG_HIDDEN);
        lv_obj_set_style_opa(ctx->content, LV_OPA_TRANSP, 0);
        lv_obj_set_style_translate_y(ctx->content, -8, 0);
        sui_anim_start_opa(ctx->content, LV_OPA_TRANSP, LV_OPA_COVER, 200, 0);
        lv_anim_t a;
        lv_anim_del(ctx->content, sui_translate_y_exec);
        lv_anim_init(&a);
        lv_anim_set_var(&a, ctx->content);
        lv_anim_set_exec_cb(&a, sui_translate_y_exec);
        lv_anim_set_values(&a, -8, 0);
        lv_anim_set_time(&a, 200);
        lv_anim_set_path_cb(&a, lv_anim_path_ease_out);
        lv_anim_start(&a);
        lv_label_set_text(ctx->chevron, LV_SYMBOL_DOWN);
    }
    else
    {
        lv_anim_t a;
        lv_anim_del(ctx->content, sui_opa_exec);
        lv_anim_init(&a);
        lv_anim_set_var(&a, ctx->content);
        lv_anim_set_exec_cb(&a, sui_opa_exec);
        lv_anim_set_values(&a, LV_OPA_COVER, LV_OPA_TRANSP);
        lv_anim_set_time(&a, 160);
        lv_anim_set_path_cb(&a, lv_anim_path_ease_out);
        lv_anim_set_ready_cb(&a, sui_section_content_hidden_cb);
        lv_anim_start(&a);
        lv_label_set_text(ctx->chevron, LV_SYMBOL_RIGHT);
    }
}

static void sui_section_delete_cb(lv_event_t *e)
{
    sui_section_ctx_t *ctx = (sui_section_ctx_t *)lv_event_get_user_data(e);
    if (ctx)
        lv_mem_free(ctx);
}

lv_obj_t *sui_section_create(lv_obj_t *parent, const char *title, bool expanded)
{
    sui_init();
    sui_section_ctx_t *ctx = (sui_section_ctx_t *)lv_mem_alloc(sizeof(sui_section_ctx_t));
    if (!ctx)
        return NULL;
    memset(ctx, 0, sizeof(*ctx));
    ctx->expanded = expanded;

    lv_obj_t *section = lv_obj_create(parent);
    lv_obj_set_width(section, LV_PCT(100));
    lv_obj_set_height(section, LV_SIZE_CONTENT);
    lv_obj_set_style_bg_opa(section, LV_OPA_TRANSP, 0);
    lv_obj_set_style_border_width(section, 0, 0);
    lv_obj_set_style_pad_all(section, 0, 0);
    lv_obj_set_style_pad_row(section, 10, 0);
    lv_obj_set_flex_flow(section, LV_FLEX_FLOW_COLUMN);
    lv_obj_set_flex_align(section, LV_FLEX_ALIGN_START, LV_FLEX_ALIGN_START, LV_FLEX_ALIGN_START);
    lv_obj_clear_flag(section, LV_OBJ_FLAG_SCROLLABLE);
    ctx->section = section;

    lv_obj_t *header = lv_btn_create(section);
    lv_obj_set_width(header, LV_PCT(100));
    lv_obj_set_height(header, 42);
    lv_obj_set_style_bg_opa(header, LV_OPA_TRANSP, 0);
    lv_obj_set_style_border_width(header, 0, 0);
    lv_obj_set_style_shadow_width(header, 0, 0);
    lv_obj_set_style_pad_all(header, 0, 0);
    lv_obj_clear_flag(header, LV_OBJ_FLAG_SCROLLABLE);
    lv_obj_add_event_cb(header, sui_section_toggle_event, LV_EVENT_CLICKED, NULL);

    lv_obj_t *label = lv_label_create(header);
    lv_label_set_text(label, title ? title : "");
    lv_obj_set_style_text_color(label, lv_color_hex(s_theme.muted), 0);
    lv_obj_set_style_text_font(label, sui_bold_font(12), 0);
    lv_obj_set_style_text_letter_space(label, 1, 0);
    lv_obj_align(label, LV_ALIGN_LEFT_MID, 2, 0);

    lv_obj_t *chevron = lv_label_create(header);
    lv_label_set_text(chevron, expanded ? LV_SYMBOL_DOWN : LV_SYMBOL_RIGHT);
    lv_obj_set_style_text_color(chevron, lv_color_hex(s_theme.muted), 0);
    lv_obj_set_style_text_font(chevron, &lv_font_montserrat_14, 0);
    lv_obj_align(chevron, LV_ALIGN_RIGHT_MID, -4, 0);
    ctx->chevron = chevron;

    lv_obj_t *content = lv_obj_create(section);
    lv_obj_set_width(content, LV_PCT(100));
    lv_obj_set_height(content, LV_SIZE_CONTENT);
    lv_obj_set_style_bg_opa(content, LV_OPA_TRANSP, 0);
    lv_obj_set_style_border_width(content, 0, 0);
    lv_obj_set_style_pad_all(content, 0, 0);
    lv_obj_set_style_pad_row(content, 12, 0);
    lv_obj_set_flex_flow(content, LV_FLEX_FLOW_COLUMN);
    lv_obj_set_flex_align(content, LV_FLEX_ALIGN_START, LV_FLEX_ALIGN_START, LV_FLEX_ALIGN_START);
    lv_obj_clear_flag(content, LV_OBJ_FLAG_SCROLLABLE);
    if (!expanded)
        lv_obj_add_flag(content, LV_OBJ_FLAG_HIDDEN);
    ctx->content = content;

    lv_obj_set_user_data(section, ctx);
    lv_obj_add_event_cb(section, sui_section_delete_cb, LV_EVENT_DELETE, ctx);
    return section;
}

lv_obj_t *sui_section_content(lv_obj_t *section)
{
    if (!section)
        return NULL;
    sui_section_ctx_t *ctx = (sui_section_ctx_t *)lv_obj_get_user_data(section);
    return ctx ? ctx->content : NULL;
}
