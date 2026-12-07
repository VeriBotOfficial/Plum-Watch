#ifndef CUSTOM_TRANS_ANIM_H
#define CUSTOM_TRANS_ANIM_H

#ifdef __cplusplus
extern "C" {
#endif

#include <stdbool.h>
#include <lvgl.h>

typedef enum
{
    CUST_ANIM_TYPE_0,
    CUST_ANIM_TYPE_1,
    CUST_ANIM_TYPE_2,
    CUST_ANIM_TYPE_3,
    CUST_ANIM_TYPE_MAX,
} CUST_ANIM_TYPE_E;

/*
 * Configure a launcher<->app transition.
 *
 * @param icon   The tapped icon object whose centre becomes the origin. May be NULL
 *               when there is no concrete icon (e.g. crown-press close).
 * @param pivot  Concrete screen pivot used when icon == NULL. If both icon and
 *               pivot are NULL, the last launching icon's pivot is reused, falling
 *               back to the screen centre.
 * @param opening Explicit intent: true = app is opening from the launcher,
 *                false = app is closing back to the launcher.
 *
 * The icon object (not just its coords) is passed so the transition can read its
 * real drawn size, centre and zoom. That geometry sizes the app window (so it
 * starts exactly at the icon's circular footprint) and picks the launcher zoom
 * pivot. The launcher icon itself stays visible and is the single logo that the
 * app grows out of / shrinks back into.
 */
void cust_trans_anim_config(CUST_ANIM_TYPE_E type, lv_obj_t *icon,
                            lv_point_t *pivot, bool opening);

/*
 * Called by MainMenu::on_start() (and any other entering page that needs the
 * custom anim type) to set the enter/exit anim type and priority WITHOUT
 * touching the pending pivot or opening intent set by cust_trans_anim_config().
 *
 * It deliberately does not infer anything: if no explicit config was made for
 * this transition, the animation callback infers a close (using the saved icon)
 * from the framework's IS_BACK flag.
 */
void cust_trans_anim_page_ready(void);

/*
 * Returns true while a custom open transition is in progress. Used by the
 * watchface to suppress its own entrance fade/rise so the transition snapshot
 * matches the final app state exactly.
 */
bool cust_trans_anim_is_opening(void);

#ifdef __cplusplus
} /*extern "C"*/
#endif

#endif
