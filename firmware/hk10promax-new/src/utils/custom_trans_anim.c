/*********************
 *      INCLUDES
 *********************/
#include <rtthread.h>
#include <rtdevice.h>
#include "littlevgl2rtt.h"
#include "lvgl.h"
#include "gui_app_fwk.h"
#include "custom_trans_anim.h"
#include "lvsf_switchanim.h"

extern void gui_app_set_enter_trans_anim(gui_app_trans_anim_t *cfg);
extern void gui_app_set_exit_trans_anim(gui_app_trans_anim_t *cfg);

#ifdef APP_TRANS_ANIMATION_SCALE

/* Product-specific switchanim ID; SDK built-ins occupy the low IDs. */
#define PLUM_WATCHOS_SWITCHANIM_ID 0xEF

static lv_point_t g_anim_pivot = {LV_HOR_RES_MAX / 2, LV_VER_RES_MAX / 2};

/*
 * Legacy WatchOS-style motion on the current SiFli switchanim API:
 * forward: app 12.5% -> 100%, menu 100% -> 175%;
 * back:    app 100% -> 12.5%, menu 175% -> 100%.
 * The icon pivot is copied into static storage by cust_trans_anim_config().
 */
static int32_t plum_transition_ease(int32_t progress, bool reverse)
{
    if (progress < 0) progress = 0;
    if (progress > LV_SWITCHANIM_PROGRESS_MAX)
        progress = LV_SWITCHANIM_PROGRESS_MAX;

    int32_t t = progress;
    int32_t ease_t = reverse ? (LV_SWITCHANIM_PROGRESS_MAX - t) : t;
    int32_t q = LV_SWITCHANIM_PROGRESS_MAX - ease_t;

    int64_t q2 = ((int64_t)q * q) / LV_SWITCHANIM_PROGRESS_MAX;
    int64_t q3 = (q2 * q) / LV_SWITCHANIM_PROGRESS_MAX;

    int32_t ease_out = LV_SWITCHANIM_PROGRESS_MAX - (int32_t)q3;
    int32_t smooth = (int32_t)(((int64_t)ease_t * ease_t *
                                (3 * LV_SWITCHANIM_PROGRESS_MAX - 2 * ease_t)) /
                               ((int64_t)LV_SWITCHANIM_PROGRESS_MAX *
                                LV_SWITCHANIM_PROGRESS_MAX));
    int32_t overshoot = (int32_t)(((int64_t)128 * ease_t * q2) /
                                  ((int64_t)LV_SWITCHANIM_PROGRESS_MAX *
                                   LV_SWITCHANIM_PROGRESS_MAX));
    int32_t eased = (9 * ease_out + smooth) / 10 + overshoot;

    if (eased > LV_SWITCHANIM_PROGRESS_MAX)
        eased = LV_SWITCHANIM_PROGRESS_MAX;
    if (eased < 0)
        eased = 0;

    return reverse ? (LV_SWITCHANIM_PROGRESS_MAX - eased) : eased;
}

static void plum_watchos_transition_progress(lv_baseanim_t *baseanim,
                                              lv_obj_t *anim_obj,
                                              int32_t progress)
{
    if (!baseanim || !anim_obj)
        return;
#if LV_USE_IMG
    if (!lv_obj_check_type(anim_obj, &lv_img_class))
        return;
#endif

    lv_baseanim_para_t *para = lv_baseanim_get_para(baseanim);
    if (!para)
        return;

    const bool is_back = (para->flag & LV_SWITCHANIM_FLAG_IS_BACK) != 0;
    const bool is_enter = (lv_baseanim_get_type(baseanim) == LV_BASEANIM_ENTER_TYPE);
    const int32_t p = plum_transition_ease(progress, is_back);

    const int32_t zoom_start = is_enter
        ? (is_back ? (LV_IMG_ZOOM_NONE * 7) / 4 : LV_IMG_ZOOM_NONE / 8)
        : LV_IMG_ZOOM_NONE;
    const int32_t zoom_end = is_enter
        ? LV_IMG_ZOOM_NONE
        : (is_back ? LV_IMG_ZOOM_NONE / 8 : (LV_IMG_ZOOM_NONE * 7) / 4);

    const int32_t zoom = zoom_start +
        ((zoom_end - zoom_start) * p) / LV_SWITCHANIM_PROGRESS_MAX;
    const int32_t opacity = is_enter
        ? (255 * p) / LV_SWITCHANIM_PROGRESS_MAX
        : 255 - (255 * p) / LV_SWITCHANIM_PROGRESS_MAX;

    lv_point_t *pivot = (lv_point_t *)para->user_data;
    if (!pivot)
        pivot = &g_anim_pivot;

    lv_coord_t pivot_x = pivot->x;
    lv_coord_t pivot_y = pivot->y;
    const lv_coord_t width = lv_obj_get_width(anim_obj);
    const lv_coord_t height = lv_obj_get_height(anim_obj);
    if (width <= 0 || height <= 0)
        return;

    if (pivot_x < 0) pivot_x = 0;
    if (pivot_y < 0) pivot_y = 0;
    if (pivot_x >= width) pivot_x = width - 1;
    if (pivot_y >= height) pivot_y = height - 1;

    lv_img_set_pivot(anim_obj, pivot_x, pivot_y);
    lv_img_set_zoom(anim_obj, (uint16_t)zoom);
    lv_obj_set_style_img_opa(anim_obj, (lv_opa_t)opacity, LV_PART_MAIN);
}

BUILTIN_ANIMATION(plum_watchos_transition,
                  PLUM_WATCHOS_SWITCHANIM_ID,
                  plum_watchos_transition_progress);

void cust_trans_anim_config(CUST_ANIM_TYPE_E type, lv_point_t *pivot)
{
    (void)type;

    /* Never retain MainMenu's stack-local pivot pointer. */
    if (pivot)
        g_anim_pivot = *pivot;
    else
    {
        g_anim_pivot.x = LV_HOR_RES_MAX / 2;
        g_anim_pivot.y = LV_VER_RES_MAX / 2;
    }

    gui_app_trans_anim_t enter_anim_cfg = {0};
    gui_app_trans_anim_t exit_anim_cfg = {0};

    enter_anim_cfg.major = PLUM_WATCHOS_SWITCHANIM_ID;
    enter_anim_cfg.minor = 0;
    enter_anim_cfg.minor_aux = 0;
    enter_anim_cfg.prior = LV_SWITCHANIM_PRIOR_DEFAULT;
    enter_anim_cfg.user_data = &g_anim_pivot;
    enter_anim_cfg.flag = 0;

    exit_anim_cfg.major = PLUM_WATCHOS_SWITCHANIM_ID;
    exit_anim_cfg.minor = 0;
    exit_anim_cfg.minor_aux = 0;
    exit_anim_cfg.prior = LV_SWITCHANIM_PRIOR_DEFAULT;
    exit_anim_cfg.user_data = &g_anim_pivot;
    exit_anim_cfg.flag = 0;

    gui_app_set_enter_trans_anim(&enter_anim_cfg);
    gui_app_set_exit_trans_anim(&exit_anim_cfg);
}
#else
void cust_trans_anim_config(CUST_ANIM_TYPE_E type, lv_point_t *pivot)
{
    (void)type;
    (void)pivot;
}
#endif /* APP_TRANS_ANIMATION_SCALE */
