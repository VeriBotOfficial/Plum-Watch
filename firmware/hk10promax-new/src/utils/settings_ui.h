#ifndef SETTINGS_UI_H
#define SETTINGS_UI_H

#include <stdbool.h>
#include <stdint.h>
#include "lvgl.h"

#ifdef __cplusplus
extern "C" {
#endif

/* Shared visual tokens.  Keep the palette deliberately small: a quiet
 * background, one card surface, two text weights and a single accent. */
typedef struct
{
    uint32_t bg;
    uint32_t card;
    uint32_t card_pressed;
    uint32_t track;
    uint32_t text;
    uint32_t muted;
    uint32_t accent;
    uint32_t on_accent;
    uint32_t success;
    uint32_t warning;
    uint32_t danger;
} sui_theme_t;

typedef void (*sui_toggle_cb_t)(bool checked, void *user_data);
typedef void (*sui_picker_cb_t)(int index, void *user_data);
typedef void (*sui_stepper_cb_t)(int value, void *user_data);

void sui_init(void);
const sui_theme_t *sui_theme(void);
void sui_set_dark(bool dark);
const lv_font_t *sui_font(uint16_t size);
const lv_font_t *sui_bold_font(uint16_t size);

/* Containers and rows. */
lv_obj_t *sui_card(lv_obj_t *parent, lv_coord_t height);
lv_obj_t *sui_menu_row(lv_obj_t *parent, const char *title, const char *subtitle,
                       const char *symbol, uint32_t icon_color, lv_coord_t height);
lv_obj_t *sui_info_row(lv_obj_t *parent, const char *title, const char *subtitle,
                       const char *value, lv_coord_t height);
void sui_info_row_set_value(lv_obj_t *row, const char *value);
void sui_info_row_set_subtitle(lv_obj_t *row, const char *subtitle);

/* Controls. */
lv_obj_t *sui_toggle_create(lv_obj_t *parent, bool checked,
                            sui_toggle_cb_t cb, void *user_data);
bool sui_toggle_get(lv_obj_t *toggle);
void sui_toggle_set(lv_obj_t *toggle, bool checked, bool animate);

lv_obj_t *sui_slider_create(lv_obj_t *parent, int min, int max, int value);
void sui_slider_set_value(lv_obj_t *slider, int value, bool animate);

lv_obj_t *sui_picker_create(lv_obj_t *parent, const char *const *labels, int count,
                            int index, sui_picker_cb_t cb, void *user_data);
int sui_picker_get_index(lv_obj_t *picker);
void sui_picker_set_index(lv_obj_t *picker, int index, bool animate, bool notify);

lv_obj_t *sui_stepper_create(lv_obj_t *parent, int min, int max, int step, int value,
                             const char *unit, sui_stepper_cb_t cb, void *user_data);
int sui_stepper_get_value(lv_obj_t *stepper);
void sui_stepper_set_value(lv_obj_t *stepper, int value, bool notify);

lv_obj_t *sui_progress_create(lv_obj_t *parent, int value);
void sui_progress_set_value(lv_obj_t *bar, int value, bool animate);

lv_obj_t *sui_dropdown_create(lv_obj_t *parent, const char *options, uint16_t selected);

lv_obj_t *sui_section_create(lv_obj_t *parent, const char *title, bool expanded);
lv_obj_t *sui_section_content(lv_obj_t *section);

#ifdef __cplusplus
}
#endif

#endif /* SETTINGS_UI_H */
