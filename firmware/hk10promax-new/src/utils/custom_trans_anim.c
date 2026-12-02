/*
 * Plum WatchOS app transition — Apple Watch style, tuned for the watch.
 *
 * Motion model (grow out of / collapse into the icon):
 *   • The app screen starts as a small frame centred on the tapped icon and
 *     grows to fill the panel (opening), or shrinks from the panel back to that
 *     icon-sized frame (closing).
 *   • The launcher is left untouched behind the app, so the app is *revealed*
 *     growing over it — there is no flat cross-fade.
 *   • Opening uses a gentle spring (~3.7% overshoot); closing uses a snappy
 *     ease-in so it visibly snaps back into the icon slot.
 *
 * This build is LVGL v8, whose image widget only supports uniform zoom. We keep
 * the image's natural centre pivot (set by lv_img_set_src) and drive zoom +
 * position ourselves, so the app frame is always centred on a point that
 * travels from the tapped icon to the panel centre:
 *
 *       zoom   : icon-size -> 100%
 *       centre : tapped icon centre -> panel centre
 *
 * That makes the screen visibly grow out of the icon and land perfectly
 * full-screen, instead of zooming from a corner or the middle of the panel.
 *
 * Performance:
 *   • Only the app snapshot is transformed; the launcher callback returns at
 *     once. That is one full-screen transform per frame (half the old cost).
 *   • No rotation and no opacity blending in the hot path.
 *   • No integer division: every step is a multiply + >>10 / >>9.
 *   • Start zoom and icon size are compile-time constants.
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

#define PLUM_SHIFT        10          /* Q10 fixed point */
#define PLUM_UNIT         1024

/*
 * The main menu icon is a circle of ICON_OUTER_DIAMETER (max(H,W)/9 * 2).
 * On the 410x494 panel that is 108 px. We reuse the same formula so the
 * animation starts at (approximately) the icon's size.
 */
#define PLUM_ICON_DIAMETER                                                  \
    ((((LV_VER_RES_MAX) > (LV_HOR_RES_MAX)) ? (LV_VER_RES_MAX)              \
                                            : (LV_HOR_RES_MAX)) / 9 * 2)

/* Zoom (Q8, 256 == 100%) that makes the app frame about icon-sized. */
#define PLUM_ZOOM_START ((PLUM_ICON_DIAMETER * LV_IMG_ZOOM_NONE) / LV_VER_RES_MAX)

/* Allow a small overshoot past 100% for the opening spring. */
#define PLUM_ZOOM_CAP (LV_IMG_ZOOM_NONE + 32)

/* Gentle ease-out-back: c1 = 1.0, c3 = 2.0 in Q10 -> ~3.7% overshoot. */
#define PLUM_SPRING_C1    1024
#define PLUM_SPRING_C3    2048

static lv_point_t g_default_pivot = {
    LV_HOR_RES_MAX / 2,
    LV_VER_RES_MAX / 2
};

/* Icon centre for the transition currently being set up. */
static lv_point_t g_pivot;
/* Last icon that launched an app; reused when that app is closed. */
static lv_point_t g_last_app_pivot;
static bool       g_last_app_valid = false;

static inline int32_t plum_ease_out_back(int32_t t)
{
    int32_t dx  = t - PLUM_UNIT;              /* <= 0 */
    int32_t dx2 = (dx * dx) >> PLUM_SHIFT;
    int32_t dx3 = (dx2 * dx) >> PLUM_SHIFT;
    return PLUM_UNIT
           + ((PLUM_SPRING_C3 * dx3) >> PLUM_SHIFT)
           + ((PLUM_SPRING_C1 * dx2) >> PLUM_SHIFT);
}

static inline int32_t plum_ease_in_cubic(int32_t t)
{
    int32_t t2 = (t * t) >> PLUM_SHIFT;
    return (t2 * t) >> PLUM_SHIFT;
}

static void plum_app_anim_progress(lv_baseanim_t *baseanim,
                                   lv_obj_t *anim_obj,
                                   int32_t progress)
{
    if (!baseanim || !anim_obj)
        return;

    if (progress < 0)
        progress = 0;
    if (progress > LV_SWITCHANIM_PROGRESS_MAX)
        progress = LV_SWITCHANIM_PROGRESS_MAX;

    bool entering = (lv_baseanim_get_type(baseanim) == LV_BASEANIM_ENTER_TYPE);
    lv_baseanim_para_t *para = lv_baseanim_get_para(baseanim);
    bool is_back = para && (para->flag & LV_SWITCHANIM_FLAG_IS_BACK);

    /*
     * Foreground app vs. background launcher:
     *   enter + !back -> app opening      (app)
     *   exit  + !back -> launcher behind  (launcher)
     *   enter +  back -> launcher behind  (launcher)
     *   exit  +  back -> app closing      (app)
     */
    bool is_app = (entering != is_back);

    /* The launcher stays put; it is revealed as the app grows/shrinks. */
    if (!is_app)
        return;

    /*
     * The framework always raises the exit snapshot to the foreground. Raise
     * the app snapshot above it so it is what we see growing out of the icon.
     * Only do this when it is not already on top: lv_obj_move_foreground()
     * invalidates the whole parent, so doing it every frame would be wasteful.
     */
    lv_obj_t *parent = lv_obj_get_parent(anim_obj);
    if (parent && lv_obj_get_child(parent, -1) != anim_obj)
        lv_obj_move_foreground(anim_obj);

    /*
     * Eased progress, normalised so e == 0 means "icon-sized, on the icon" and
     * e == PLUM_UNIT means "full-screen", for both directions.
     */
    int32_t eased;
    if (is_back)
        eased = plum_ease_in_cubic(progress);    /* closing: snap into icon */
    else
        eased = plum_ease_out_back(progress);    /* opening: gentle spring  */

    int32_t e = is_back ? (PLUM_UNIT - eased) : eased;

    /* Zoom: icon-size -> 100%. */
    int32_t zoom = PLUM_ZOOM_START +
                   (((LV_IMG_ZOOM_NONE - PLUM_ZOOM_START) * e) >> PLUM_SHIFT);
    if (zoom < 8)
        zoom = 8;
    if (zoom > PLUM_ZOOM_CAP)
        zoom = PLUM_ZOOM_CAP;

    /*
     * Centre travels from the tapped icon to the panel centre. This is what
     * makes the screen look like it is growing out of the icon rather than out
     * of a corner or the middle of the panel.
     */
    lv_coord_t cx = g_pivot.x +
                    (((LV_HOR_RES_MAX / 2 - g_pivot.x) * e) >> PLUM_SHIFT);
    lv_coord_t cy = g_pivot.y +
                    (((LV_VER_RES_MAX / 2 - g_pivot.y) * e) >> PLUM_SHIFT);

    /*
     * Keep the image's natural centre pivot (lv_img_set_src sets it), so the
     * scaled frame is centred on the object's centre. We simply place that
     * centre on the travelling point (cx, cy).
     */
    lv_img_set_pivot(anim_obj, LV_HOR_RES_MAX >> 1, LV_VER_RES_MAX >> 1);
    lv_img_set_zoom(anim_obj, (uint16_t)zoom);
    lv_obj_set_pos(anim_obj,
                   cx - (LV_HOR_RES_MAX >> 1),
                   cy - (LV_VER_RES_MAX >> 1));
}

BUILTIN_ANIMATION(plum_app_anim, PLUM_SWITCH_ANIM_ID, plum_app_anim_progress);

void cust_trans_anim_config(CUST_ANIM_TYPE_E type, lv_point_t *pivot)
{
    (void)type;

    if (pivot)
    {
        /* A concrete icon was tapped: remember it for the matching close. */
        g_pivot = *pivot;
        g_last_app_pivot = *pivot;
        g_last_app_valid = true;
    }
    else
    {
        /*
         * No icon (e.g. Digital Crown leaving an app): collapse back into the
         * icon that launched it, falling back to the screen centre.
         */
        g_pivot = g_last_app_valid ? g_last_app_pivot : g_default_pivot;
    }

    gui_app_set_enter_anim_type(PLUM_SWITCH_ANIM_ID, 0, 0);
    gui_app_set_exit_anim_type(PLUM_SWITCH_ANIM_ID, 0, 0);
    gui_app_set_anim_prior(LV_SWITCHANIM_PRIOR_HIGHEST,
                           LV_SWITCHANIM_PRIOR_HIGHEST);
}

#else /* APP_TRANS_ANIMATION_SCALE */

void cust_trans_anim_config(CUST_ANIM_TYPE_E type, lv_point_t *pivot)
{
    (void)type;
    (void)pivot;
}

#endif /* APP_TRANS_ANIMATION_SCALE */
