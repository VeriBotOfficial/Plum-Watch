# Plum Watch

Custom firmware and companion app for the HK 10 Pro Max Plus (SiFli SF32LB525).

This repository contains the Android companion app, the SiFli firmware project, UART dump/flash tools, and reverse-engineering documentation.

## Repository layout

```
Plum-Watch/
├── app/                         # Android companion app
├── docs/                        # Hardware and firmware guides
├── firmware/hk10promax/         # SiFli SDK project
├── scripts/                     # Dump and guarded flash helpers
├── dumps/                       # Local firmware backups
└── store/                       # Watchface and app catalogue
```

## Start here

1. Read [the live FTAB dump guide](docs/TUTORIAL_dump_edit_flash.md).
2. Check [the UART wiring guide](docs/HARDWARE_PINOUT_CP2102.md).
3. Dump the live FTAB first, then dump all known flash-resident regions:

```bash
./scripts/dump_firmware.sh /dev/ttyUSB0 ./dumps/hk10promax-live ftab
./scripts/dump_firmware.sh /dev/ttyUSB0 ./dumps/hk10promax-live all
```

## Live FTAB map

The checked-in `firmware/hk10promax/project/eh-lb525_hcpu/ptab.json` now follows the decoded HK10 Pro Max Plus FTAB.

| Region | FTAB base | SFTool address | Size |
|---|---:|---:|---:|
| FTAB | `0x62000000` | `0x12000000` | `0x20000` allocation |
| Calibration | `0x12005000` | `0x12005000` | `0x2000` |
| Bootloader | `0x62060000` | `0x12060000` | `0x10000` |
| Main / HCPU | `0x622C0000` | `0x122C0000` | `0x3B9000` |
| Flash boot patch | `0x12000000` | `0x12000000` | `0x10000` |
| Main pong / HCPU2 | `0x62680000` | `0x12680000` | `0x3B9000` |
| RAM boot patch | `0x20010000` | — | `0x10000` |

The FTAB file supplied for decoding is 32 KiB (`0x8000`); the FTAB allocation is 128 KiB (`0x20000`). The flash boot patch and calibration views overlap the low-flash address range. `bootloader_pong` aliases the primary bootloader address. `ram_boot_patch` is RAM, not a flash region.

The decoded image table marks Bootloader, HCPU, and HCPU2 valid. It does not report valid LCPU or Boot images. The previous reference DFU and filesystem offsets are not part of this live map and are no longer used by the dump or flash scripts.

## Windows: dump all firmware

Run this in PowerShell. Change `COM7` to the watch's actual serial port:

```powershell
Set-Location B:\SiFli
. .\export.ps2 sifli
$Out = "B:\PlumOS\dumps\original\full-$(Get-Date -Format yyyyMMdd-HHmmss)"
New-Item -ItemType Directory -Force $Out | Out-Null
sftool -c SF32LB52 -m nor -p COM7 --baud 1000000 --before no_reset --after no_reset --connect-attempts 0 read_flash `
  "$Out\ftab.bin@0x12000000:0x00008000" `
  "$Out\ftab_partition.bin@0x12000000:0x00020000" `
  "$Out\flash_boot_patch.bin@0x12000000:0x00010000" `
  "$Out\calibration.bin@0x12005000:0x00002000" `
  "$Out\bootloader.bin@0x12060000:0x00010000" `
  "$Out\main.bin@0x122C0000:0x003B9000" `
  "$Out\main_pong.bin@0x12680000:0x003B9000"
Get-ChildItem $Out -Filter *.bin | Get-FileHash -Algorithm SHA256
```

The low-flash reads intentionally include overlapping views. SFTool supports multiple `FILE@ADDRESS:SIZE` inputs in one `read_flash` session. This captures every flash-resident region identified by the decoded FTAB; it cannot read `ram_boot_patch` because that entry is in RAM.

## Build

Use the configured SiFli SDK environment:

```powershell
cd B:\PlumOS\firmware\hk10promax\project
scons --board=eh-lb525 -j8
```

The SFTool chip selector is `SF32LB52`; the SDK board selector remains `eh-lb525`.

## Flashing

The flash helper writes the non-overlapping bootloader and main image regions at the live addresses and deliberately leaves the overlapping low-flash FTAB/patch area untouched. Keep a complete original dump before any write.

The reference source in `src/fs/fs.c` also contains an automatic filesystem-format path when mounting fails. Review that behaviour before booting modified firmware on a watch containing original data.

## Hardware

- Use 3.3 V UART logic and confirm the ROM-UART pads on the actual PCB.
- Connect GND, adapter TX to confirmed watch RX, and adapter RX to confirmed watch TX.
- Do not connect adapter VCC; power the watch separately.
- Disconnect the battery before soldering.
