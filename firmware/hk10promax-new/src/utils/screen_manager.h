#ifndef SCREEN_MANAGER_H
#define SCREEN_MANAGER_H

#include <stdbool.h>
#include <stdint.h>

#include <rtthread.h>

#ifdef __cplusplus
extern "C" {
#endif

#define SCREEN_TIMEOUT_DEFAULT_S 10
#define SCREEN_TIMEOUT_NEVER 0

void screen_manager_init(rt_device_t lcd);
void screen_manager_set_timeout_s(int seconds);
int screen_manager_get_timeout_s(void);

/* Safe from any thread/IRQ: records interaction without touching LVGL. */
void screen_manager_mark_activity(void);

/* Returns true when the input woke the display and should be swallowed. */
bool screen_manager_note_input(void);
bool screen_manager_wake(void);
bool screen_manager_is_asleep(void);

/* Suspend automatic timeout while a system overlay is open. */
void screen_manager_hold(bool hold);

#ifdef __cplusplus
}
#endif

#endif /* SCREEN_MANAGER_H */
