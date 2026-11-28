# HK 10 Pro Max Plus — live FTAB dump and firmware guide

This guide documents the decoded FTAB from the HK 10 Pro Max Plus currently being used for Plum Watch. The SDK board remains `eh-lb525_hcpu`, and SFTool selects the chip family with `SF32LB52`.

## Live FTAB summary

Decoded from `dumps/original/ftab-nand-test.bin` using:

```powershell
sdk.py ftab-dump --path "B:\PlumOS\dumps\original\ftab-nand-test.bin" --format json
```

The FTAB reports these entries:

| Name | FTAB base | Size | XIP / execution base |
|---|---:|---:|---:|
| ftab | `0x62000000` | `0x20000` | — |
| calibration | `0x12005000` | `0x2000` | — |
| bootloader | `0x62060000` | `0x10000` | `0x20020000` |
| main | `0x622C0000` | `0x3B9000` | `0x60000000` |
| flash_boot_patch | `0x12000000` | `0x10000` | `0x20010000` |
| bootloader_pong | `0x62060000` | `0x10000` | `0x20020000` |
| main_pong | `0x62680000` | `0x3B9000` | `0x60000000` |
| ram_boot_patch | `0x20010000` | `0x10000` | `0x20010000` |

The image-description table marks **Bootloader**, **HCPU**, and **HCPU2** valid. LCPU and Boot are invalid in this dump.

The file itself is 32 KiB (`0x8000`), while the FTAB partition allocation is 128 KiB (`0x20000`). The full dump preserves both the 32 KiB decoded FTAB payload and the complete 128 KiB low-flash allocation (`ftab_partition.bin`), then writes separate 64 KiB flash-boot-patch and 8 KiB calibration views for convenient inspection.

## Address translation for SFTool

The FTAB reports flash/XIP aliases beginning at `0x62000000`; SFTool reads the QSPI2 controller address space beginning at `0x12000000`. The flash offsets used by the scripts are:

| Region | SFTool address | Size |
|---|---:|---:|
| FTAB payload | `0x12000000` | `0x8000` |
| Flash boot patch | `0x12000000` | `0x10000` |
| Calibration | `0x12005000` | `0x2000` |
| Bootloader | `0x12060000` | `0x10000` |
| Main / HCPU | `0x122C0000` | `0x3B9000` |
| Main pong / HCPU2 | `0x12680000` | `0x3B9000` |

The flash-boot-patch and calibration entries overlap the low-flash FTAB address range. They are retained as separate raw read views; do not treat them as independent, non-overlapping erase/write targets. `bootloader_pong` is an alias of the bootloader at the same address, not another physical region. `ram_boot_patch` is in RAM and is not read by SFTool's flash-read command.

No DFU or filesystem partition is present in this decoded FTAB. The former reference layout's DFU, DFU-download, DFU-info, and filesystem offsets must not be used for this device.

## Dump the FTAB only

From the repository root:

```bash
./scripts/dump_firmware.sh /dev/ttyUSB0 ./dumps/hk10promax-live ftab
```

## Dump all known flash-resident regions

```bash
./scripts/dump_firmware.sh /dev/ttyUSB0 ./dumps/hk10promax-live all
```

On Windows, use the PowerShell SFTool command in the repository README. The script reads the FTAB payload and full 128 KiB FTAB allocation, the flash-boot-patch and calibration views, bootloader, main, and main-pong. It does not invent a flash size or read RAM as if it were flash.

## UART connection

Read [HARDWARE_PINOUT_CP2102.md](HARDWARE_PINOUT_CP2102.md) before connecting an adapter. Confirm the ROM UART pins on the actual PCB. Use 3.3 V logic, connect GND/TX/RX only, and power the watch separately.

## Build

Use the configured SiFli SDK environment:

```powershell
cd B:\PlumOS\firmware\hk10promax\project
sdk.py ftab-dump --path build_eh-lb525_hcpu\ftab.bin --format json
scons --board=eh-lb525 -j8
```

The updated `eh-lb525_hcpu/ptab.json` uses SiFli ptab v2 syntax and the live FTAB's `FLASH_TABLE`, `FLASH_CAL_TABLE`, `FLASH_BOOT_PATCH`, and `RAM_BOOT_PATCH` tags. It also models the bootloader and main backup slots with `app_img2`. The SDK ptab is a build-time memory map; it does not turn the RAM patch into a flash partition.

## Flashing

The flash helper writes only the non-overlapping bootloader and main image regions at the live FTAB addresses. It deliberately leaves the low-flash FTAB/patch area untouched because those decoded entries overlap. Keep a complete original dump before any write.

The filesystem-formatting path in `src/fs/fs.c` should also be reviewed before booting modified firmware on a watch containing original data.
