#include "rtconfig.h"
#include <time.h>
#include "lvsf.h"
#include <lv_ext_resource_manager.h>
#include <rtthread.h>
#include "gui_app_fwk.h"
#include "littlevgl2rtt.h"

LV_IMG_DECLARE(Rickroll_icon);

#define APP_ID "Rickroll"

static lv_obj_t *image;

static void image_init(lv_obj_t *parent)
{
    image = lv_img_create(parent);
    lv_img_set_src(image, LV_EXT_IMG_GET(Rickroll_icon));
    lv_obj_center(image);
}

static void image_deinit(void)
{
    if (image)
    {
        lv_obj_del(image);
        image = NULL;
    }
}

static void msg_handler(gui_app_msg_type_t msg, void *param)
{
    rt_thread_t self = rt_thread_self();
    rt_kprintf("--------------------------------------[MSG] %d on thread: %s\\n", msg, self ? self->name : "NULL");

    switch (msg)
    {
    case GUI_APP_MSG_ONSTART:
        image_init(lv_scr_act());
        break;
    case GUI_APP_MSG_ONSTOP:
        image_deinit();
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
                   LV_EXT_IMG_GET(Rickroll_icon), APP_ID, app_main);
