/*
 * Plum WatchOS app transition — Apple Watch honeycomb style.
 *
 * There are exactly TWO moving image layers on the switchanim screen:
 *   1. The launcher snapshot (background). It contains the real tapped icon,
 *      which zooms with the launcher around that icon's own centre. This icon
 *      is the ONE logo element: it stays visible and is never hidden or
 *      replaced by a second copy.
 *   2. The app snapshot (foreground), inside a rounded clip.
 *
 * OPEN (tap an icon):
 *   - App window scales z0 (icon height) -> 256 (full screen) with CONSTANT
 *     pivot P so its drawn centre moves linearly I -> C.
 *   - The clip's geometry follows the window's drawn bounds and its corner
 *     radius animates from a circle to 0, so the app grows OUT of the icon's
 *     circular boundary and its content can never spill outside it.
 *   - Launcher zooms 1.0 -> 4.0 around the icon (pushing the other icons off
 *     screen) and fades out, while the app dissolves in over the same icon.
 *
 * CLOSE is the exact reverse (e = 1024 - c):
 *   - App shrinks 256 -> z0 back to the icon, staying solid while it
 *     contracts, then dissolving into the icon over the last stretch.
 *   - Launcher (and therefore the tapped icon) zooms 4.0 -> 1.0 around the
 *     same icon.
 *   - Final frame matches the original launcher, so the swap is invisible.
 *
 * Both snapshot images are configured together on the first progress tick so
 * the launcher always pivots on the tapped icon (open) and the app always
 * shrinks back into that same icon (close), never the screen centre.
 */

#include <stdint.h>
#include <stdbool.h>
#include <string.h>
#include <rtthread.h>
#include <rtdevice.h>
#include "littlevgl2rtt.h"
#include "lvgl.h"
#include "gui_app_fwk.h"
#include "custom_trans_anim.h"

#ifdef APP_TRANS_ANIMATION_SCALE

#define PLUM_SWITCH_ANIM_ID 0xEFu
#define PLUM_SHIFT        10          /* Q10 */
#define PLUM_UNIT         1024

#define PLUM_ICON_DIAMETER                                                  \
    ((((LV_VER_RES_MAX) > (LV_HOR_RES_MAX)) ? (LV_VER_RES_MAX)              \
                                            : (LV_HOR_RES_MAX)) / 9 * 2)

/* Launcher zoom: 1.0 -> 4.0 so surrounding icons leave the screen entirely. */
#define PLUM_ZOOM_BG (LV_IMG_ZOOM_NONE * 4)

#if (APP_TRANS_ANIM_SNAPSHOT_SCALE != 100) || (APP_TRANS_ANIM_FULL_SCALE != 100)
#error "Custom transition requires APP_TRANS_ANIM_SNAPSHOT_SCALE == 100 and APP_TRANS_ANIM_FULL_SCALE == 100"
#endif

static lv_point_t g_center = { LV_HOR_RES_MAX / 2, LV_VER_RES_MAX / 2 };
static lv_point_t g_pivot;
static bool       g_opening = false;
static bool       g_config_valid = false;
/* Token stored on each freshly created snapshot image via lv_obj_set_user_data
 * so the one-time setup runs exactly once per transition, even for transitions
 * (e.g. an in-app go-back) that never call cust_trans_anim_config(). */
static uint8_t    g_transition_marker = 0;
static lv_point_t g_last_app_pivot;
static bool       g_last_app_valid = false;

typedef struct {
    const void *src;
    lv_coord_t  x, y;
    uint16_t    zoom;
    uint16_t    x_frac, y_frac;
    int16_t     src_w, src_h;
    bool        valid;
} plum_hero_t;

/* Geometry of the tapped icon. We no longer draw a separate hero overlay: the
 * icon that the user sees animating is the real launcher icon baked into the
 * launcher snapshot (which zooms with the launcher). This struct is kept only
 * so the app window can be sized/origined on the icon's real drawn rect. */
static plum_hero_t g_hero = {0};
static lv_obj_t *g_launcher_obj = NULL;
static lv_obj_t *g_app_obj = NULL;
static lv_obj_t *g_clip_obj = NULL;   /* rounded clip that owns the app image */
static int32_t g_app_src_w = LV_HOR_RES_MAX;  /* app snapshot source size */
static int32_t g_app_src_h = LV_VER_RES_MAX;

static int32_t g_z0;              /* app zoom at e=0 (icon height) */
static lv_point_t g_pivot_local;  /* constant pivot for app window */

static const uint16_t plum_curve_tbl[33] = {
    0, 78, 157, 236, 315, 392, 468, 542, 610, 674, 731, 780, 823, 859, 890, 915,
    936, 953, 967, 979, 988, 996, 1002, 1008, 1012, 1015, 1018, 1020, 1022, 1023,
    1023, 1024, 1024
};

static inline int32_t plum_curve(int32_t progress)
{
    if (progress <= 0) return 0;
    if (progress >= LV_SWITCHANIM_PROGRESS_MAX) return PLUM_UNIT;
    int32_t idx = progress >> 5;
    int32_t frac = progress & 31;
    int32_t a = plum_curve_tbl[idx];
    int32_t b = plum_curve_tbl[idx + 1];
    return a + (((b - a) * frac) >> 5);
}

static int32_t plum_clamp(int32_t v, int32_t lo, int32_t hi)
{
    if (v < lo) return lo;
    if (v > hi) return hi;
    return v;
}

static void plum_clip_delete_cb(lv_event_t *e) { (void)e; g_clip_obj = NULL; }

/* Create the clip container that the app snapshot will live inside. Removing
 * all styles first drops the default background/border/padding so the child's
 * (0,0) is the container's top-left. clip_corner + a radius makes LVGL install
 * a radius draw-mask for the container's children, so the app image's own
 * (zoomed) drawing is clipped to the animated rounded shape. */
static lv_obj_t *plum_clip_create(lv_obj_t *parent)
{
    if (!parent) return NULL;
    lv_obj_t *clip = lv_obj_create(parent);
    if (!clip) return NULL;
    lv_obj_remove_style_all(clip);
    lv_obj_clear_flag(clip, LV_OBJ_FLAG_SCROLLABLE);
    lv_obj_clear_flag(clip, LV_OBJ_FLAG_CLICKABLE);
    /* Children must be limited to the container's own bounds as well as the
     * rounded mask, otherwise the app could draw outside the shape. */
    lv_obj_clear_flag(clip, LV_OBJ_FLAG_OVERFLOW_VISIBLE);
    lv_obj_set_style_radius(clip, LV_RADIUS_CIRCLE, 0);
    lv_obj_set_style_clip_corner(clip, true, 0);
    lv_obj_add_event_cb(clip, plum_clip_delete_cb, LV_EVENT_DELETE, NULL);
    g_clip_obj = clip;
    return clip;
}

/* Track the app window's drawn bounds and animate the corner radius from a
 * full circle (e=0) to a rectangle (e=1024). The window's drawn bounds at zoom
 * z are exactly  (P*(256-z)/256,  P*(256-z)/256) + (W*z/256, H*z/256), where P
 * is the constant pivot computed by plum_compute_pivot(). Keeping the clip on
 * those bounds means its centre follows the same I -> C path as the app and no
 * gap or overflow can appear between the content and its mask. */
static void plum_clip_update(int32_t zoom, int32_t e)
{
    if (!g_clip_obj) return;
    int32_t z = plum_clamp(zoom, 8, LV_IMG_ZOOM_NONE);
    /* Use the app snapshot's real source size so the clip bounds and the
     * image's drawn bounds are derived from the same numbers. */
    int32_t w = (g_app_src_w * z) >> 8;
    int32_t h = (g_app_src_h * z) >> 8;
    int32_t cx = (g_pivot_local.x * (LV_IMG_ZOOM_NONE - z)) >> 8;
    int32_t cy = (g_pivot_local.y * (LV_IMG_ZOOM_NONE - z)) >> 8;
    int32_t minwh = (w < h) ? w : h;
    int32_t rr = (minwh * (PLUM_UNIT - e)) / (2 * PLUM_UNIT);
    if (rr < 0) rr = 0;
    if (rr > (minwh >> 1)) rr = (minwh >> 1);
    lv_obj_set_pos(g_clip_obj, cx, cy);
    lv_obj_set_size(g_clip_obj, w, h);
    lv_obj_set_style_radius(g_clip_obj, rr, 0);
}

#define PLUM_PHASE(p, s, e) \
    (((p) <= (s)) ? 0 : (((p) >= (e)) ? PLUM_UNIT : ((((p) - (s)) * PLUM_UNIT) / ((e) - (s)))))

/* App crossfade window, measured in "distance from the icon" units. */
#define PLUM_ICON_FADE 205
#define PLUM_CLOSE_FADE_START 820

static void plum_compute_z0(void)
{
    int32_t h_icon = (g_hero.valid && g_hero.src_h > 0)
        ? (((int32_t)g_hero.src_h * g_hero.zoom) >> 8)
        : PLUM_ICON_DIAMETER;
    g_z0 = (h_icon * LV_IMG_ZOOM_NONE) / LV_VER_RES_MAX;
    if (g_z0 < 8) g_z0 = 8;
    if (g_z0 > LV_IMG_ZOOM_NONE) g_z0 = LV_IMG_ZOOM_NONE;
}

/* Constant pivot P so drawn centre moves I -> C as zoom goes z0 -> 256:
 *   P = (I*256 - C*z0) / (256 - z0)   (all integers, result in pixels) */
static void plum_compute_pivot(void)
{
    int32_t denom = LV_IMG_ZOOM_NONE - g_z0;
    if (denom <= 0) { g_pivot_local = g_center; return; }
    g_pivot_local.x = ((g_pivot.x * LV_IMG_ZOOM_NONE) - (g_center.x * g_z0)) / denom;
    g_pivot_local.y = ((g_pivot.y * LV_IMG_ZOOM_NONE) - (g_center.y * g_z0)) / denom;
}

static void plum_launcher_update(lv_obj_t *obj, int32_t e, bool is_open)
{
    if (!obj) return;
    int32_t t = is_open ? e : (PLUM_UNIT - e);  /* 0->1024 both directions */

    /* Zoom 1.0 -> 4.0 (open) or 4.0 -> 1.0 (close) around icon centre. */
    int32_t zoom = is_open
        ? LV_IMG_ZOOM_NONE + (((PLUM_ZOOM_BG - LV_IMG_ZOOM_NONE) * t) >> PLUM_SHIFT)
        : PLUM_ZOOM_BG - (((PLUM_ZOOM_BG - LV_IMG_ZOOM_NONE) * t) >> PLUM_SHIFT);
    lv_img_set_zoom(obj, (uint16_t)zoom);

    /* Opacity.
     *  Open:  the launcher (and its tapped icon) is the logo the app emerges
     *         from, so it is visible at the start and fades out while the app
     *         grows over it.
     *  Close: the launcher holds the ONE animated logo (the tapped icon, which
     *         scales back to 1.0x). It must stay visible the whole way back;
     *         the live launcher+icon is only swapped in on the final frame,
     *         via the switchanim hand-off, once the icon is at 1.0x again. */
    int32_t opa = is_open
        ? PLUM_UNIT - PLUM_PHASE(t, 0, 819)
        : PLUM_PHASE(t, 0, 819);
    lv_obj_set_style_img_opa(obj, (lv_opa_t)((opa * 255) >> PLUM_SHIFT), 0);
}

/* App content opacity. The app is the ONLY element in front of the launcher,
 * so it must stay solid for as long as it is contracting/expanding; it is only
 * dissolved against the launcher icon at the two icon-scale ends.
 *
 *  t is "distance from the icon end": open t=e (0 at the icon), close
 *  t=1024-e (0 at the icon). Both directions therefore crossfade over the same
 *  near-icon range [0, PLUM_ICON_FADE], which keeps the app content visible
 *  through the whole zoom instead of dropping it in a single frame.
 *
 *  On close the dissolve is deliberately spread over the whole approach to the
 *  icon (not just the last frame), so the app content visibly shrinks INTO the
 *  icon instead of vanishing. */
static int32_t plum_app_opa(int32_t e)
{
    int32_t t = g_opening ? e : (PLUM_UNIT - e);
    if (g_opening) {
        /* 0 -> 255 over the first stretch: the real launcher icon is still
         * behind, so this reads as the app emerging from the icon. */
        if (t >= PLUM_ICON_FADE) return 255;
        return (t * 255) / PLUM_ICON_FADE;
    } else {
        /* 255 while the window is still meaningfully larger than the icon,
         * then a long, continuous dissolve into the icon. */
        if (t <= PLUM_CLOSE_FADE_START) return 255;
        return 255 - (((t - PLUM_CLOSE_FADE_START) * 255) /
                      (PLUM_UNIT - PLUM_CLOSE_FADE_START));
    }
}

static void plum_app_anim_progress(lv_baseanim_t *baseanim, lv_obj_t *anim_obj, int32_t progress)
{
    if (!baseanim || !anim_obj) return;
    if (progress < 0) progress = 0;
    if (progress > LV_SWITCHANIM_PROGRESS_MAX) progress = LV_SWITCHANIM_PROGRESS_MAX;

    bool entering = (lv_baseanim_get_type(baseanim) == LV_BASEANIM_ENTER_TYPE);
    int32_t c = plum_curve(progress);

    /* The snapshot images are freshly created for every transition. A per-object
     * token lets the one-time setup run exactly once per transition even when a
     * transition (e.g. an in-app go-back) never called cust_trans_anim_config().
     * The old generation counter could not detect such transitions, so the
     * setup was skipped and both images stayed on the default centre pivot. */
    bool first = (lv_obj_get_user_data(anim_obj) != (void *)&g_transition_marker);
    if (first && !g_config_valid) {
        lv_baseanim_para_t *para = lv_baseanim_get_para(baseanim);
        bool is_back = para && (para->flag & LV_SWITCHANIM_FLAG_IS_BACK);
        g_opening = !is_back;
        if (!g_opening && g_last_app_valid) {
            g_pivot = g_last_app_pivot;
            g_hero.valid = true;
        } else {
            g_pivot = g_center;
            g_hero.valid = false;
        }
    }

    bool is_app = g_opening ? entering : !entering;
    int32_t e = g_opening ? c : (PLUM_UNIT - c);

    if (first) {
        /* The framework invokes the ENTER callback first and the EXIT callback
         * second, both within the same progress tick. Identify BOTH snapshot
         * images here and configure BOTH of them exactly once. The previous
         * code configured only the object of whichever callback ran first; the
         * other image kept lv_img's default centre pivot, which is why the
         * launcher zoomed from the screen centre on open and the app shrank to
         * the centre (the watchface icon) on close. */
        lv_obj_t *parent = lv_obj_get_parent(anim_obj);
        g_app_obj = NULL;
        g_launcher_obj = NULL;
        if (parent) {
            uint32_t cnt = lv_obj_get_child_cnt(parent);
            for (uint32_t i = 0; i < cnt; i++) {
                lv_obj_t *child = lv_obj_get_child(parent, i);
                bool child_is_app = (child == anim_obj) ? is_app : !is_app;
                if (child_is_app) g_app_obj = child;
                else              g_launcher_obj = child;
            }
        }

        plum_compute_z0();
        plum_compute_pivot();

        /* App window: reparent the snapshot into a rounded clip container so the
         * app is masked to the animated icon->rectangle shape. The image uses a
         * top-left pivot at (0,0) inside the clip; the clip itself is positioned
         * on the window's drawn bounds, which is mathematically identical to the
         * old constant-pivot placement (same scale, same I -> C centre path).
         * Moving the clip foreground keeps the app above the zooming launcher. */
        if (g_app_obj) {
            /* The clip geometry must use the snapshot's own source size. */
            g_app_src_w = lv_obj_get_self_width(g_app_obj);
            g_app_src_h = lv_obj_get_self_height(g_app_obj);
            if (g_app_src_w <= 0) g_app_src_w = LV_HOR_RES_MAX;
            if (g_app_src_h <= 0) g_app_src_h = LV_VER_RES_MAX;

            lv_obj_t *clip = plum_clip_create(parent);
            if (clip) {
                lv_obj_set_parent(g_app_obj, clip);
                lv_img_set_pivot(g_app_obj, 0, 0);
                lv_obj_set_pos(g_app_obj, 0, 0);
                /* Carry the tapped icon's sub-pixel origin into the app window
                 * so the app is anchored on exactly the same origin as the
                 * launcher icon it grows out of (no fraction-induced drift on
                 * off-centre icons). */
                lv_img_set_x_frac(g_app_obj, 0);
                lv_img_set_y_frac(g_app_obj, 0);
                lv_obj_move_foreground(clip);
            } else {
                /* Fallback: keep the old constant-pivot behaviour if the clip
                 * container could not be allocated. */
                lv_img_set_pivot(g_app_obj, g_pivot_local.x, g_pivot_local.y);
            }
            lv_img_set_zoom(g_app_obj, (uint16_t)(g_opening ? g_z0 : LV_IMG_ZOOM_NONE));
            lv_obj_set_style_img_opa(g_app_obj, LV_OPA_COVER, 0);
            /* Seed the clip geometry so it is correct even before the app's own
             * callback runs (on close the launcher callback comes first). */
            plum_clip_update(g_opening ? g_z0 : LV_IMG_ZOOM_NONE,
                             g_opening ? 0 : PLUM_UNIT);
        }

        /* Launcher: pivot at the tapped icon so the whole grid zooms around
         * that exact icon, never the screen centre. */
        if (g_launcher_obj) {
            lv_img_set_pivot(g_launcher_obj, g_pivot.x, g_pivot.y);
            lv_img_set_zoom(g_launcher_obj, (uint16_t)(g_opening ? LV_IMG_ZOOM_NONE : PLUM_ZOOM_BG));
            lv_obj_set_style_img_opa(g_launcher_obj, g_opening ? LV_OPA_COVER : LV_OPA_TRANSP, 0);
        }

        /* Mark both snapshot images so the second callback of this tick (and
         * every later tick) skips this one-time setup. */
        if (g_app_obj)      lv_obj_set_user_data(g_app_obj, (void *)&g_transition_marker);
        if (g_launcher_obj) lv_obj_set_user_data(g_launcher_obj, (void *)&g_transition_marker);

        /* Consumed: a later transition that forgets to configure must fall back
         * to the saved icon instead of reusing this transition's state. */
        g_config_valid = false;
    }

    if (is_app) {
        int32_t zoom = g_z0 + (((LV_IMG_ZOOM_NONE - g_z0) * e) >> PLUM_SHIFT);
        zoom = plum_clamp(zoom, 8, LV_IMG_ZOOM_NONE);
        lv_img_set_zoom(anim_obj, (uint16_t)zoom);
        lv_obj_set_style_img_opa(anim_obj, (lv_opa_t)plum_app_opa(e), 0);
        plum_clip_update(zoom, e);
    } else {
        plum_launcher_update(anim_obj, e, g_opening);
    }
}

BUILTIN_ANIMATION(plum_app_anim, PLUM_SWITCH_ANIM_ID, plum_app_anim_progress);

void cust_trans_anim_config(CUST_ANIM_TYPE_E type, lv_obj_t *icon,
                            lv_point_t *pivot, bool opening)
{
    (void)type;
    g_config_valid = true;
    g_opening = opening;

    g_launcher_obj = NULL;
    g_app_obj = NULL;
    g_clip_obj = NULL;

    if (icon) {
        lv_area_t icon_coords;
        lv_obj_get_coords(icon, &icon_coords);

        const void *src = lv_img_get_src(icon);
        g_hero.src = src;
        g_hero.x = icon_coords.x1;
        g_hero.y = icon_coords.y1;
        g_hero.zoom = lv_img_get_zoom(icon);
        g_hero.x_frac = ((lv_img_t *)icon)->coord_x_frac;
        g_hero.y_frac = ((lv_img_t *)icon)->coord_y_frac;
        g_hero.src_w = ((lv_img_t *)icon)->w;
        g_hero.src_h = ((lv_img_t *)icon)->h;
        g_hero.valid = (src != NULL);

        /* Use the icon's DRAWN centre (top-left + source/2), not its bounding
         * box centre. The launcher zoom (pivot) and the app window (constant
         * pivot P derived from this point) therefore share exactly one origin.
         * The real icon stays visible: it is the single animated logo that the
         * app grows out of / shrinks back into, so it must NOT be hidden. */
        g_pivot.x = icon_coords.x1 + (g_hero.src_w >> 1);
        g_pivot.y = icon_coords.y1 + (g_hero.src_h >> 1);

        g_last_app_pivot = g_pivot;
        g_last_app_valid = true;
    } else {
        if (pivot) { g_pivot = *pivot; g_hero.valid = false; }
        else if (g_last_app_valid) { g_pivot = g_last_app_pivot; g_hero.valid = true; }
        else { g_pivot = g_center; g_hero.valid = false; }
    }

    gui_app_set_enter_anim_type(PLUM_SWITCH_ANIM_ID, 0, 0);
    gui_app_set_exit_anim_type(PLUM_SWITCH_ANIM_ID, 0, 0);
    gui_app_set_anim_prior(LV_SWITCHANIM_PRIOR_HIGHEST, LV_SWITCHANIM_PRIOR_HIGHEST);
}

void cust_trans_anim_page_ready(void)
{
    /* Only ensure this page's own transitions use the custom animation. Do NOT
     * touch the pending pivot/opening intent: when a close was already
     * configured by the exiting app, that config must survive. When nothing was
     * configured, the progress callback infers a close from the IS_BACK flag. */
    g_launcher_obj = NULL; g_app_obj = NULL; g_clip_obj = NULL;
    gui_app_set_enter_anim_type(PLUM_SWITCH_ANIM_ID, 0, 0);
    gui_app_set_exit_anim_type(PLUM_SWITCH_ANIM_ID, 0, 0);
    gui_app_set_anim_prior(LV_SWITCHANIM_PRIOR_HIGHEST, LV_SWITCHANIM_PRIOR_HIGHEST);
}

bool cust_trans_anim_is_opening(void) { return g_opening && g_config_valid; }

#else

void cust_trans_anim_config(CUST_ANIM_TYPE_E type, lv_obj_t *icon,
                            lv_point_t *pivot, bool opening) { (void)type; (void)icon; (void)pivot; (void)opening; }
void cust_trans_anim_page_ready(void) {}
bool cust_trans_anim_is_opening(void) { return false; }

#endif
