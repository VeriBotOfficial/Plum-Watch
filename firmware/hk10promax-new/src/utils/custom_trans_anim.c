/*********************
 *      INCLUDES
 *********************/
#include <rtthread.h>
#include <rtdevice.h>
#include <stdint.h>
#include "littlevgl2rtt.h"
#include "lvgl.h"
#include "gui_app_fwk.h"
#include "custom_trans_anim.h"

#ifdef APP_TRANS_ANIMATION_SCALE

/*
 * SiFli SDK 2.5.x uses the lv_baseanim/switchanim API. The older
 * gui_app_trans_anim_t.cfg.cust API is not present in this SDK.
 */
#define PLUM_SWITCH_ANIM_ID 0x100u
#define PLUM_ZOOM_MIN       (LV_IMG_ZOOM_NONE / 16)

static lv_point_t g_anim_pivot = {
    LV_HOR_RES_MAX / 2,
    LV_VER_RES_MAX / 2
};

static int32_t plum_ease_out(int32_t t)
{
    int32_t q = 1024 - t;
    int32_t q2 = (q * q) / 1024;
    int32_t q3 = (q2 * q) / 1024;
    return 1024 - q3;
}

static int32_t plum_ease_in(int32_t t)
{
    int32_t t2 = (t * t) / 1024;
    return (t2 * t) / 1024;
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

    lv_baseanim_para_t *para = lv_baseanim_get_para(baseanim);
    lv_point_t *pivot = para ? (lv_point_t *)para->user_data : NULL;
    if (!pivot)
        pivot = &g_anim_pivot;

    lv_coord_t width = lv_obj_get_width(anim_obj);
    lv_coord_t height = lv_obj_get_height(anim_obj);
    if (width <= 0 || height <= 0)
        return;

    lv_coord_t pivot_x = pivot->x;
    lv_coord_t pivot_y = pivot->y;
    if (pivot_x < 0) pivot_x = 0;
    if (pivot_y < 0) pivot_y = 0;
    if (pivot_x >= width) pivot_x = width - 1;
    if (pivot_y >= height) pivot_y = height - 1;

    lv_img_set_pivot(anim_obj, pivot_x, pivot_y);

    bool entering = (lv_baseanim_get_type(baseanim) == LV_BASEANIM_ENTER_TYPE);
    int32_t eased = entering ? plum_ease_out(progress) : plum_ease_in(progress);

    int32_t zoom;
    int32_t opacity;
    if (entering)
    {
        zoom = PLUM_ZOOM_MIN +
               ((LV_IMG_ZOOM_NONE - PLUM_ZOOM_MIN) * eased) / 1024;
        opacity = (255 * eased) / 1024;
    }
    else
    {
        zoom = LV_IMG_ZOOM_NONE -
               ((LV_IMG_ZOOM_NONE - PLUM_ZOOM_MIN) * eased) / 1024;
        opacity = 255 - ((255 * eased) / 1024);
    }

    lv_img_set_zoom(anim_obj, (uint16_t)zoom);
    lv_obj_set_style_img_opa(anim_obj, (lv_opa_t)opacity, LV_PART_MAIN);
    lv_obj_invalidate(lv_scr_act());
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
