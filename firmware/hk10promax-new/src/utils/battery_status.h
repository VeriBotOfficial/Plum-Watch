#ifndef BATTERY_STATUS_H
#define BATTERY_STATUS_H

#include <stdbool.h>
#include <stdint.h>

#ifdef __cplusplus
extern "C" {
#endif

typedef struct
{
    bool valid;              /* A plausible battery sample has been seen. */
    bool usb_connected;      /* Charger/cable detect input. */
    bool charging;           /* Charger reports active charging. */
    bool full;               /* Charger reports end-of-charge. */
    uint32_t voltage_0p1mv;  /* Divider-compensated battery voltage. */
    uint8_t percent;         /* 0..100, filtered. */
} battery_status_t;

void battery_status_init(void);
void battery_status_refresh(void);
bool battery_status_get(battery_status_t *out);

uint8_t battery_status_percent(void);
bool battery_status_is_charging(void);
bool battery_status_is_connected(void);
uint32_t battery_status_voltage_mv(void);

#ifdef __cplusplus
}
#endif

#endif /* BATTERY_STATUS_H */
