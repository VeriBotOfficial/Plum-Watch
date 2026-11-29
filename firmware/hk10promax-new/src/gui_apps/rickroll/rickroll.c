#include "rtconfig.h"
#include "lvsf.h"
#include <lv_ext_resource_manager.h>
#include <rtthread.h>
#include "gui_app_fwk.h"
#include "littlevgl2rtt.h"
#include "agif.h"

#ifndef BSP_USING_PC_SIMULATOR
LV_IMG_DECLARE(Rickroll_gif);
#endif
LV_IMG_DECLARE(Rickroll_icon);

#define APP_ID "Rickroll"

static lv_obj_t *gif;
static lv_obj_t *fallback_image;

static void show_fallback(lv_obj_t *parent)
{
    if (fallback_image || !parent)
        return;

    fallback_image = lv_img_create(parent);
    lv_img_set_src(fallback_image, LV_EXT_IMG_GET(Rickroll_icon));
    lv_obj_center(fallback_image);
}

static void animation_deinit(void)
{
#ifndef BSP_USING_PC_SIMULATOR
    if (gif)
    {
        lv_gif_dec_destroy(gif);
        gif = NULL;
    }
#endif

    if (fallback_image)
    {
        lv_obj_del(fallback_image);
        fallback_image = NULL;
    }
}

static void animation_init(lv_obj_t *parent)
{
    if (!parent || gif || fallback_image)
        return;

#ifdef BSP_USING_PC_SIMULATOR
    show_fallback(parent);
#else
    lv_color_t bg_color;
    gif = lv_gif_dec_create(parent, LV_EXT_IMG_GET(Rickroll_gif),
                            &bg_color, LV_COLOR_DEPTH);
    if (gif)
    {
        lv_obj_center(gif);
        lv_gif_dec_loop(gif, 1, 33);
    }
    else
    {
        show_fallback(parent);
    }
#endif
}

static void msg_handler(gui_app_msg_type_t msg, void *param)
{
    switch (msg)
    {
    case GUI_APP_MSG_ONSTART:
    case GUI_APP_MSG_ONRESUME:
        animation_init(lv_scr_act());
        break;

    case GUI_APP_MSG_ONPAUSE:
    case GUI_APP_MSG_ONSTOP:
        animation_deinit();
        break;

    default:
        break;
    }
}

static int app_main(intent_t i)
{
    gui_app_regist_msg_handler(APP_ID, msg_handler);
    return 0;
}

BUILTIN_APP_EXPORT(LV_EXT_STR_ID(WatchfaceString),
                   LV_EXT_IMG_GET(Rickroll_icon), APP_ID, app_main, 1);
