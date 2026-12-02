/*
 * Plum WatchOS app transition — Apple Watch style, tuned for the watch.
 *
 * Open (tap an icon):
 *   • The app container grows out of the tapped icon: it starts icon-sized and
 *     centred on the icon, then expands to full screen.
 *   • It crossfades in while the launcher (honeycomb) scales up around the same
 *     icon (surrounding icons pushed outward) and fades out.
 *   • Fast-start / slow-end cubic-bezier easing, zero bounce.
 *
 * Close is the reverse: the app shrinks back into that icon and fades out while
 * the honeycomb scales back to rest and is revealed.
 *
 * This build is LVGL v8: images only support uniform zoom, and lv_img_set_src
 * puts the pivot at the image centre. So:
 *   • app:      keep the centre pivot and move the object so the scaled frame is
 *               centred on a point travelling icon -> panel centre;
 *   • launcher: put the pivot on the tapped icon and zoom, so that icon stays
 *               put and the rest of the grid scales around it.
 *
 * Performance:
 *   • Two image transforms per frame, no rotation.
 *   • Easing is two 33-entry lookup tables (no libm, no exp/sin).
 *   • Integer only: multiply + >>10 / >>5, no per-frame division.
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

/* Launcher zoom at the end of the open (grid pushed outward ~20%). */
#define PLUM_ZOOM_BG (LV_IMG_ZOOM_NONE * 6 / 5)

/* Ramp p from 0 at `s` to 1024 at `e` (call sites pass constants, so the
 * division folds into a multiply at build time). */
#define PLUM_PHASE(p, s, e)                                                 \
    (((p) <= (s)) ? 0                                                       \
     : (((p) >= (e)) ? PLUM_UNIT                                            \
        : ((((p) - (s)) * PLUM_UNIT) / ((e) - (s)))))

static lv_point_t g_default_pivot = {
    LV_HOR_RES_MAX / 2,
    LV_VER_RES_MAX / 2
};

/* Icon centre for the transition currently being set up. */
static lv_point_t g_pivot;
/* Last icon that launched an app; reused when that app is closed. */
static lv_point_t g_last_app_pivot;
static bool       g_last_app_valid = false;

/* Bumped on every transition so we only touch the switch screen once. */
static uint32_t g_transition_gen = 0;
static uint32_t g_bg_gen = 0;

/*
 * The spec's easing curves, sampled at progress 0..1024 in steps of 32:
 *   open  cubic-bezier(0.22, 1.0, 0.36, 1.0)
 *   close cubic-bezier(0.25, 1.0, 0.40, 1.0)
 * Both are fast at the start and decelerate smoothly; neither overshoots.
 */
static const uint16_t plum_open_tbl[33] = {
    0, 141, 271, 389, 493, 584, 662, 728, 783, 829, 866, 897,
    922, 943, 960, 973, 984, 993, 1001, 1006, 1011, 1014, 1017,
    1019, 1021, 1022, 1023, 1023, 1024, 1024, 1024, 1024, 1024
};

static const uint16_t plum_close_tbl[33] = {
    0, 125, 242, 350, 449, 538, 616, 685, 744, 794, 837, 872,
    901, 926, 946, 962, 976, 987, 995, 1002, 1008, 1012, 1016,
    1018, 1020, 1022, 1023, 1023, 1024, 1024, 1024, 1024, 1024
};

static inline int32_t plum_curve(const uint16_t *tbl, int32_t progress)
{
    if (progress <= 0)
        return 0;
    if (progress >= LV_SWITCHANIM_PROGRESS_MAX)
        return PLUM_UNIT;

    int32_t idx  = progress >> 5;       /* 0..31 */
    int32_t frac = progress & 31;       /* 0..31 */
    int32_t a    = tbl[idx];
    int32_t b    = tbl[idx + 1];
    return a + (((b - a) * frac) >> 5);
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

    /* Container motion: fast start, smooth deceleration, no bounce. */
    int32_t morph = plum_curve(is_back ? plum_close_tbl : plum_open_tbl, progress);

    if (is_app)
    {
        lv_obj_t *parent = lv_obj_get_parent(anim_obj);

        /*
         * The switch screen has no background of its own, so when the launcher
         * fades out it would reveal whatever was last in the frame buffer. Give
         * it a black background once per transition so the fade always goes to
         * black (matching the menu and the app).
         */
        if (parent && g_bg_gen != g_transition_gen)
        {
            lv_obj_set_style_bg_color(parent, lv_color_black(), 0);
            lv_obj_set_style_bg_opa(parent, LV_OPA_COVER, 0);
            g_bg_gen = g_transition_gen;
        }

        /*
         * The framework raises the exit snapshot to the foreground. On open that
         * is the launcher, so lift the app above it. Only do it when it is not
         * already on top: lv_obj_move_foreground() invalidates the parent.
         */
        if (parent && lv_obj_get_child(parent, -1) != anim_obj)
            lv_obj_move_foreground(anim_obj);

        /* e: 0 = icon-sized on the icon, 1024 = full-screen. */
        int32_t e = is_back ? (PLUM_UNIT - morph) : morph;

        int32_t zoom = PLUM_ZOOM_START +
                       (((LV_IMG_ZOOM_NONE - PLUM_ZOOM_START) * e) >> PLUM_SHIFT);
        if (zoom < 8)
            zoom = 8;
        if (zoom > LV_IMG_ZOOM_NONE)
            zoom = LV_IMG_ZOOM_NONE;

        /*
         * Centre travels from the tapped icon to the panel centre. This is what
         * makes the screen look like it is growing out of the icon rather than
         * out of a corner or the middle of the panel.
         */
        lv_coord_t cx = g_pivot.x +
                        (((LV_HOR_RES_MAX / 2 - g_pivot.x) * e) >> PLUM_SHIFT);
        lv_coord_t cy = g_pivot.y +
                        (((LV_VER_RES_MAX / 2 - g_pivot.y) * e) >> PLUM_SHIFT);

        /*
         * Crossfade: the app fades in with the container on open (so it is never
         * a ghost), and fades out over the whole close.
         */
        int32_t opa = is_back ? (PLUM_UNIT - progress) : morph;

        /*
         * Keep the image's natural centre pivot, so the scaled frame is centred
         * on the object's centre. We simply place that centre on (cx, cy).
         */
        lv_img_set_pivot(anim_obj, LV_HOR_RES_MAX >> 1, LV_VER_RES_MAX >> 1);
        lv_img_set_zoom(anim_obj, (uint16_t)zoom);
        lv_obj_set_pos(anim_obj,
                       cx - (LV_HOR_RES_MAX >> 1),
                       cy - (LV_VER_RES_MAX >> 1));
        lv_obj_set_style_img_opa(anim_obj,
                                 (lv_opa_t)((opa * 255) >> PLUM_SHIFT), 0);
    }
    else
    {
        /*
         * Launcher: scale the whole grid around the tapped icon, so the icons
         * around it push outward on open and fall back on close. The icon stays
         * put because it is the pivot.
         */
        int32_t start = is_back ? PLUM_ZOOM_BG : LV_IMG_ZOOM_NONE;
        int32_t end   = is_back ? LV_IMG_ZOOM_NONE : PLUM_ZOOM_BG;
        int32_t zoom  = start + (((end - start) * morph) >> PLUM_SHIFT);

        /*
         * Open: the honeycomb dissolves over the first 80% of the transition.
         * Close: it is fully visible again and is revealed as the app shrinks.
         */
        int32_t opa = is_back ? PLUM_UNIT
                              : (PLUM_UNIT - PLUM_PHASE(progress, 0, 819));

        lv_img_set_pivot(anim_obj, g_pivot.x, g_pivot.y);
        lv_img_set_zoom(anim_obj, (uint16_t)zoom);
        lv_obj_set_style_img_opa(anim_obj,
                                 (lv_opa_t)((opa * 255) >> PLUM_SHIFT), 0);
    }
}

BUILTIN_ANIMATION(plum_app_anim, PLUM_SWITCH_ANIM_ID, plum_app_anim_progress);

void cust_trans_anim_config(CUST_ANIM_TYPE_E type, lv_point_t *pivot)
{
    (void)type;

    g_transition_gen++;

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
