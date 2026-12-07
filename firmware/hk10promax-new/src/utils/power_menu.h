#ifndef POWER_MENU_H
#define POWER_MENU_H

#include <stdbool.h>

#ifdef __cplusplus
extern "C" {
#endif

void power_menu_show(void);
void power_menu_close(void);
bool power_menu_is_open(void);

#ifdef __cplusplus
}
#endif

#endif /* POWER_MENU_H */
