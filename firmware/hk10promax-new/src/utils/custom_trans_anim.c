/*
 * Plum WatchOS-style app transition.
 * The outgoing and incoming page screenshots share the selected launcher
 * icon's pivot, so the app contracts back into the icon that opened it.
 */
#include <stdint.h>
#include <stdbool.h>
#include <rtthread.h>
#include <rtdevice.h>
#include "littlevgl2rtt.h"
#include "lvgl.h"
#include "gui_app_fwk.h"
#include "custom_trans_anim.h"

#ifdef APP_TRANS_ANIMATION_SCALE

/* SiFli reserves 0xEF for customer-defined switch animations. */
#define PLUM_SWITCH_ANIM_ID 0xEFu
#define PLUM_ZOOM_MIN       (LV_IMG_ZOOM_NONE / 8)
#define PLUM_PROGRESS_MAX   1024

static lv_point_t g_anim_pivot = {
    LV_HOR_RES_MAX / 2,
    LV_VER_RES_MAX / 2
};

static int32_t plum_ease_out(int32_t t)
{
    /* A restrained ease-out-back gives the opening a small, controlled settle. */
    int64_t q = PLUM_PROGRESS_MAX - t;
    int64_t q2 = (q * q) / PLUM_PROGRESS_MAX;
    int64_t q3 = (q2 * q) / PLUM_PROGRESS_MAX;
    int32_t value = PLUM_PROGRESS_MAX -
                    (int32_t)((18 * q3) / 10) +
                    (int32_t)((8 * q2) / 10);
    if (value < 0) value = 0;
    if (value > 1050) value = 1050;
    return value;
}

static int32_t plum_ease_in(int32_t t)
{
    int64_t t2 = ((int64_t)t * t) / PLUM_PROGRESS_MAX;
    return (int32_t)((t2 * t) / PLUM_PROGRESS_MAX);
}

static void plum_zoom_anim_progress(lv_baseanim_t *baseanim,
                                    lv_obj_t *anim_obj,
                                    int32_t progress)
{
    if (!baseanim || !anim_obj)
        return;

    if (progress < 0) progress = 0;
    if (progress > LV_SWITCHANIM_PROGRESS_MAX)
        progress = LV_SWITCHANIM_PROGRESS_MAX;

    int32_t t = (progress * PLUM_PROGRESS_MAX) /
                LV_SWITCHANIM_PROGRESS_MAX;
    bool entering = (lv_baseanim_get_type(baseanim) == LV_BASEANIM_ENTER_TYPE);
    lv_baseanim_para_t *para = lv_baseanim_get_para(baseanim);
    bool is_back = para && (para->flag & LV_SWITCHANIM_FLAG_IS_BACK);
    int32_t eased = entering ? plum_ease_out(t) : plum_ease_in(t);

    /* The framework supplies two independent snapshots. On launch, expand
     * the app from the tapped icon while the launcher grows behind it. On
     * back, reverse both layers: the app contracts into that same icon and
     * the launcher returns from the enlarged background. */
    lv_area_t anim_area;
    lv_obj_get_coords(anim_obj, &anim_area);
    lv_coord_t width = lv_obj_get_width(anim_obj);
    lv_coord_t height = lv_obj_get_height(anim_obj);
    if (width <= 0 || height <= 0)
        return;

    lv_coord_t pivot_x = g_anim_pivot.x - anim_area.x1;
    lv_coord_t pivot_y = g_anim_pivot.y - anim_area.y1;
    if (pivot_x < 0) pivot_x = 0;
    if (pivot_y < 0) pivot_y = 0;
    if (pivot_x >= width) pivot_x = width - 1;
    if (pivot_y >= height) pivot_y = height - 1;
    lv_img_set_pivot(anim_obj, pivot_x, pivot_y);

    int32_t zoom_start;
    int32_t zoom_end;
    int32_t opacity_start;
    int32_t opacity_end;

    if (entering)
    {
        zoom_start = is_back ? ((LV_IMG_ZOOM_NONE * 7) / 4) : PLUM_ZOOM_MIN;
        zoom_end = LV_IMG_ZOOM_NONE;
        opacity_start = 0;
        opacity_end = 255;
    }
    else
    {
        zoom_start = LV_IMG_ZOOM_NONE;
        zoom_end = is_back ? PLUM_ZOOM_MIN : ((LV_IMG_ZOOM_NONE * 7) / 4);
        opacity_start = 255;
        opacity_end = 0;
    }

    int32_t zoom = zoom_start +
                   ((zoom_end - zoom_start) * eased) / PLUM_PROGRESS_MAX;
    int32_t opacity = opacity_start +
                      ((opacity_end - opacity_start) * eased) / PLUM_PROGRESS_MAX;
    if (zoom < 1) zoom = 1;
    if (opacity < 0) opacity = 0;
    if (opacity > 255) opacity = 255;
    lv_img_set_zoom(anim_obj, (uint16_t)zoom);
    lv_obj_set_style_img_opa(anim_obj, (lv_opa_t)opacity, LV_PART_MAIN);
    /* LVGL image zoom/opacity setters already invalidate the image. Avoid
     * invalidating the active screen from inside the switch-animation callback. */
}

BUILTIN_ANIMATION(plum_zoom_anim, PLUM_SWITCH_ANIM_ID,
                  plum_zoom_anim_progress);

void cust_trans_anim_config(CUST_ANIM_TYPE_E type, lv_point_t *pivot)
{
    (void)type;
    if (pivot)
        g_anim_pivot = *pivot;
    else
    {
        g_anim_pivot.x = LV_HOR_RES_MAX / 2;
        g_anim_pivot.y = LV_VER_RES_MAX / 2;
    }

    gui_app_set_enter_anim_type(PLUM_SWITCH_ANIM_ID, 0, 0);
    gui_app_set_exit_anim_type(PLUM_SWITCH_ANIM_ID, 0, 0);
    gui_app_set_anim_user_data(&g_anim_pivot, &g_anim_pivot);
    gui_app_set_anim_prior(LV_SWITCHANIM_PRIOR_HIGHEST,
                           LV_SWITCHANIM_PRIOR_HIGHEST);
}

#else

void cust_trans_anim_config(CUST_ANIM_TYPE_E type, lv_point_t *pivot)
{
    (void)type;
    (void)pivot;
}

#endif /* APP_TRANS_ANIMATION_SCALE */
