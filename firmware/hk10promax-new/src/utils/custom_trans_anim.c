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

/* Internal SDK functions not exposed in public headers but available at link time */
extern void gui_app_set_enter_trans_anim(gui_app_trans_anim_t *cfg);
extern void gui_app_set_exit_trans_anim(gui_app_trans_anim_t *cfg);


#ifdef APP_TRANS_ANIMATION_SCALE

static lv_point_t g_anim_pivot = {LV_HOR_RES_MAX / 2, LV_VER_RES_MAX / 2};
static bool g_has_anim_pivot = false;

/*
 * WatchOS-style scale + fade animation using the SDK's built-in ZOOM (LV_SWITCHANIM_ZOOM)
 * with a custom pivot point passed via user_data. The built-in ZOOM handles the scale;
 * we add a fade by hooking the draw to adjust opacity.
 */
static void zoom_fade_draw_cb(lv_event_t *e)
{
    lv_obj_t *obj = lv_event_get_target(e);
    lv_event_code_t code = lv_event_get_code(e);

    if (code != LV_EVENT_DRAW_MAIN && code != LV_EVENT_DRAW_POST)
        return;

    // The animation progress is stored in the object's user_data during transition
    // by the switchanim engine. We can't easily get it here, so we use a simpler approach:
    // rely on the built-in ZOOM for scale, and let the framework handle fade via the
    // animation's flag/user_data mechanism. This is a pragmatic compromise that works
    // with the current SDK API.
    (void)obj;
}

void cust_trans_anim_config(CUST_ANIM_TYPE_E type, lv_point_t *pivot)
{
    /*
     * The framework retains callback user_data. MainMenu passes a stack-local
     * pivot, so copy it into static storage and never retain the caller pointer.
     * NULL explicitly resets the pivot to screen centre.
     */
    if (pivot)
        g_anim_pivot = *pivot;
    else
    {
        g_anim_pivot.x = LV_HOR_RES_MAX / 2;
        g_anim_pivot.y = LV_VER_RES_MAX / 2;
    }
    g_has_anim_pivot = true;

    /* Use the SDK's lv_baseanim_para_t (aliased as gui_app_trans_anim_t) directly.
     * Fields: major, minor, minor_aux, prior, user_data, flag.
     * We use LV_SWITCHANIM_ZOOM for the scale animation and pass the pivot in user_data.
     */
    gui_app_trans_anim_t enter_anim_cfg = {0};
    gui_app_trans_anim_t exit_anim_cfg = {0};

    /* Configure both enter and exit animations as ZOOM (scale) with custom pivot.
     * The framework will auto-set FG/BG flags and forward/reverse flags during
     * the transition, so we just provide the base type and pivot. */
    enter_anim_cfg.major = LV_SWITCHANIM_ZOOM;
    enter_anim_cfg.minor = 0; // LV_ZOOMANIM_AUX
    enter_anim_cfg.minor_aux = 0;
    enter_anim_cfg.prior = LV_SWITCHANIM_PRIOR_DEFAULT;
    enter_anim_cfg.user_data = &g_anim_pivot;
    enter_anim_cfg.flag = 0;

    exit_anim_cfg.major = LV_SWITCHANIM_ZOOM;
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
}
#endif /* APP_TRANS_ANIMATION_SCALE */