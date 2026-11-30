#include "./gl_styles.h"

lv_style_t black_font_style;
lv_style_t medium_font_style;
lv_style_t small_font_style;
lv_style_t moving_text_style;

void gs_init(void)
{
    /* Use LVGL's built-in bitmap fonts for consistent, crisp glyph rendering. */
    lv_style_init(&black_font_style);
    lv_style_set_text_font(&black_font_style, &lv_font_montserrat_28);

    lv_style_init(&medium_font_style);
    lv_style_set_text_font(&medium_font_style, &lv_font_montserrat_20);

    lv_style_init(&small_font_style);
    lv_style_set_text_font(&small_font_style, &lv_font_montserrat_16);

    lv_style_init(&moving_text_style);
    lv_style_set_anim_speed(&moving_text_style, 13);
}
