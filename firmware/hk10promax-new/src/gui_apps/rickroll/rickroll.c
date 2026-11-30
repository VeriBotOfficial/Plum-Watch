#include "rtconfig.h"
#include "lvsf.h"
#include <lv_ext_resource_manager.h>
#include <rtthread.h>
#include "gui_app_fwk.h"
#include "littlevgl2rtt.h"

LV_IMG_DECLARE(Rickroll_icon);

#define APP_ID "Rickroll"

static lv_obj_t *icon;

static void show_icon(lv_obj_t *parent)
{
    if (!parent || icon) return;
    icon = lv_img_create(parent);
    lv_img_set_src(icon, LV_EXT_IMG_GET(Rickroll_icon));
    lv_obj_center(icon);
}

static void msg_handler(gui_app_msg_type_t msg, void *param)
{
    (void)param;
    switch (msg)
    {
    case GUI_APP_MSG_ONSTART:
    case GUI_APP_MSG_ONRESUME:
        show_icon(lv_scr_act());
        break;
    case GUI_APP_MSG_ONPAUSE:
    case GUI_APP_MSG_ONSTOP:
        if (icon)
        {
            lv_obj_del(icon);
            icon = NULL;
        }
        break;
    default:
        break;
    }
}

static int app_main(intent_t i)
{
    (void)i;
    gui_app_regist_msg_handler(APP_ID, msg_handler);
    return 0;
}

BUILTIN_APP_EXPORT(LV_EXT_STR_ID(WatchfaceString),
                   LV_EXT_IMG_GET(Rickroll_icon), APP_ID, app_main, 1);
