#include "rtconfig.h"
#include "battery_status.h"

#include <rtthread.h>
#include <rthw.h>
#include <rtdevice.h>

#include "charge.h"

#ifndef BSP_BATTERY_DETECT_ADC
#define BSP_BATTERY_DETECT_ADC "bat1"
#endif
#ifndef BSP_BATTERY_DETECT_ADC_CHANNEL
#define BSP_BATTERY_DETECT_ADC_CHANNEL 1
#endif
#ifndef VBAT2ADC_KOHM
#define VBAT2ADC_KOHM 470
#endif
#ifndef GND2ADC_KOHM
#define GND2ADC_KOHM 1000
#endif

typedef struct
{
    uint8_t percent;
    uint32_t voltage;
} battery_point_t;

/*
 * Curves from the SiFli SDK battery_table.c, sampled every 5 %.
 * Values are 0.1 mV at the battery terminal (not at the ADC divider node).
 */
static const battery_point_t s_discharge_curve[] =
{
    { 100, 41808 }, { 95, 40647 }, { 90, 40317 }, { 85, 40195 },
    { 80, 40131 },  { 75, 40086 }, { 70, 39958 }, { 65, 39778 },
    { 60, 39606 },  { 55, 39390 }, { 50, 39002 }, { 45, 38748 },
    { 40, 38612 },  { 35, 38517 }, { 30, 38387 }, { 25, 38198 },
    { 20, 37962 },  { 15, 37605 }, { 10, 37194 }, { 5, 36813 },
    { 0, 35042 }
};

static const battery_point_t s_charging_curve[] =
{
    { 100, 41998 }, { 95, 41110 }, { 90, 40780 }, { 85, 40658 },
    { 80, 40594 },  { 75, 40549 }, { 70, 40421 }, { 65, 40241 },
    { 60, 40069 },  { 55, 39853 }, { 50, 39465 }, { 45, 39211 },
    { 40, 39075 },  { 35, 38980 }, { 30, 38850 }, { 25, 38661 },
    { 20, 38425 },  { 15, 38068 }, { 10, 37657 }, { 5, 37276 },
    { 0, 35577 }
};

#define CURVE_COUNT(t) (sizeof(t) / sizeof((t)[0]))
#define BATTERY_SAMPLE_PERIOD_MS 3000U
#define BATTERY_MIN_VALID_0P1MV 25000U
#define BATTERY_MAX_VALID_0P1MV 44000U

static struct rt_thread s_thread;
static uint8_t s_thread_stack[2048];
static struct rt_semaphore s_sem;
static bool s_started;

static battery_status_t s_status;
static uint32_t s_filtered_voltage;
static uint8_t s_percent;
static bool s_have_percent;

static uint8_t battery_curve_percent(uint32_t voltage, bool charging)
{
    const battery_point_t *table = charging ? s_charging_curve : s_discharge_curve;
    const int count = charging ? (int)CURVE_COUNT(s_charging_curve)
                               : (int)CURVE_COUNT(s_discharge_curve);

    if (voltage >= table[0].voltage)
        return table[0].percent;

    for (int i = 1; i < count; ++i)
    {
        if (voltage >= table[i].voltage)
        {
            const battery_point_t *hi = &table[i - 1]; /* higher voltage */
            const battery_point_t *lo = &table[i];
            const uint32_t dv = hi->voltage - lo->voltage;
            if (dv == 0)
                return lo->percent;
            const int dp = (int)hi->percent - (int)lo->percent;
            return (uint8_t)((int)lo->percent +
                             (int)(((voltage - lo->voltage) * (uint32_t)dp) / dv));
        }
    }
    return table[count - 1].percent;
}

static bool battery_read_raw(uint32_t *raw)
{
    rt_device_t dev = rt_device_find(BSP_BATTERY_DETECT_ADC);
    if (!dev)
        return false;

    rt_adc_device_t adc = (rt_adc_device_t)dev;
    if (rt_adc_enable(adc, BSP_BATTERY_DETECT_ADC_CHANNEL) != RT_EOK)
        return false;

    uint32_t value = rt_adc_read(adc, BSP_BATTERY_DETECT_ADC_CHANNEL);
    rt_adc_disable(adc, BSP_BATTERY_DETECT_ADC_CHANNEL);

    /* bat1/channel 1 sees the divider node, roughly 2.0..3.0 V. */
    if (value < 10000U || value > 40000U)
        return false;

    *raw = value;
    return true;
}

static uint32_t battery_compensate_divider(uint32_t raw)
{
    const uint32_t num = (uint32_t)VBAT2ADC_KOHM + (uint32_t)GND2ADC_KOHM;
    const uint32_t den = (uint32_t)GND2ADC_KOHM;
    if (den == 0U)
        return raw;
    return (uint32_t)(((uint64_t)raw * num + (den / 2U)) / den);
}

static void battery_read_charger(bool *connected, bool *charging, bool *full)
{
    uint8_t detect = 0;
    uint8_t status = 0;
    uint8_t full_status = 0;

    if (rt_charge_get_detect_status(&detect) != RT_CHARGE_EOK)
        detect = 0;
    if (rt_charge_get_status(&status) != RT_CHARGE_EOK)
        status = 0;
    if (rt_charge_get_full_status(&full_status) != RT_CHARGE_EOK)
        full_status = 0;

    *connected = detect ? true : false;
    *charging = status ? true : false;
    *full = full_status ? true : false;
}

static uint8_t battery_smooth_percent(uint8_t target, bool input_changed)
{
    if (!s_have_percent)
    {
        s_percent = target;
        s_have_percent = true;
        return s_percent;
    }

    int diff = (int)target - (int)s_percent;
    int limit = input_changed ? 8 : 2;
    if (diff > limit)
        diff = limit;
    else if (diff < -limit)
        diff = -limit;

    s_percent = (uint8_t)((int)s_percent + diff);
    return s_percent;
}

static void battery_sample(void)
{
    bool connected = false;
    bool charging = false;
    bool full = false;
    battery_read_charger(&connected, &charging, &full);

    const bool input_changed = (connected != s_status.usb_connected) ||
                               (charging != s_status.charging) ||
                               (full != s_status.full);

    uint32_t raw = 0;
    if (battery_read_raw(&raw))
    {
        uint32_t voltage = battery_compensate_divider(raw);
        if (voltage >= BATTERY_MIN_VALID_0P1MV && voltage <= BATTERY_MAX_VALID_0P1MV)
        {
            if (!s_status.valid || input_changed)
                s_filtered_voltage = voltage;
            else
                s_filtered_voltage = (s_filtered_voltage * 3U + voltage) / 4U;

            /* While charging, use the charge curve.  A full charger is
             * authoritative even if the sampled terminal voltage sags. */
            uint32_t curve_voltage = s_filtered_voltage;
            if (full)
                curve_voltage = s_charging_curve[0].voltage;

            uint8_t target = battery_curve_percent(curve_voltage, charging);
            if (full)
                target = 100;

            uint8_t percent = battery_smooth_percent(target, input_changed);
            if (full)
            {
                percent = 100;
                s_percent = 100;
            }
            else if (connected && charging && percent >= 100)
            {
                /* Do not show 100 % until the charger actually reports EOC. */
                percent = 99;
            }

            s_status.valid = true;
            s_status.voltage_0p1mv = s_filtered_voltage;
            s_status.percent = percent;
        }
    }
    else if (!s_status.valid)
    {
        s_status.voltage_0p1mv = 0;
        s_status.percent = 0;
    }

    s_status.usb_connected = connected;
    s_status.charging = connected && charging;
    s_status.full = connected && full;
}

static rt_err_t battery_event(rt_device_t dev, rt_size_t size)
{
    (void)dev;
    (void)size;
    rt_sem_release(&s_sem);
    return RT_EOK;
}

static void battery_thread_entry(void *parameter)
{
    (void)parameter;
    while (1)
    {
        rt_sem_take(&s_sem, rt_tick_from_millisecond(BATTERY_SAMPLE_PERIOD_MS));
        battery_sample();
    }
}

void battery_status_init(void)
{
    if (s_started)
        return;

    rt_sem_init(&s_sem, "batt", 0, RT_IPC_FLAG_FIFO);
    s_status.valid = false;
    s_have_percent = false;

    /* Take one sample synchronously so the first frame is never blank. */
    battery_sample();

    if (rt_thread_init(&s_thread, "batt", battery_thread_entry, RT_NULL,
                       s_thread_stack, sizeof(s_thread_stack),
                       RT_THREAD_PRIORITY_LOW, 10) == RT_EOK)
    {
        rt_thread_startup(&s_thread);
        s_started = true;
    }

    (void)rt_charge_set_rx_ind(battery_event);
}

void battery_status_refresh(void)
{
    if (s_started)
        rt_sem_release(&s_sem);
}

bool battery_status_get(battery_status_t *out)
{
    if (!out)
        return false;

    rt_base_t level = rt_hw_interrupt_disable();
    *out = s_status;
    rt_hw_interrupt_enable(level);
    return out->valid;
}

uint8_t battery_status_percent(void)
{
    battery_status_t status;
    return battery_status_get(&status) ? status.percent : 0;
}

bool battery_status_is_charging(void)
{
    battery_status_t status;
    return battery_status_get(&status) && status.charging;
}

bool battery_status_is_connected(void)
{
    battery_status_t status;
    return battery_status_get(&status) && status.usb_connected;
}

uint32_t battery_status_voltage_mv(void)
{
    battery_status_t status;
    if (!battery_status_get(&status))
        return 0;
    return (status.voltage_0p1mv + 5U) / 10U;
}
