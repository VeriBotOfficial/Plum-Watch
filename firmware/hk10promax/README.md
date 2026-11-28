# HK10 Pro Max Plus firmware workspace

This directory is the SiFli firmware application workspace for the HK10 Pro Max Plus.

- `project/`: SiFli SCons project and board configuration.
- `project/eh-lb525_hcpu/ptab.json`: build-time map updated from the watch's decoded live FTAB.
- `src/`: C application sources and resources.
- `disk/`: optional filesystem image input.

Build from `project/` in the configured SiFli SDK environment:

```powershell
scons --board=eh-lb525 -j8
```

The SDK board selector is `eh-lb525`; SFTool uses chip selector `SF32LB52`.

The live FTAB reports a 128 KiB FTAB allocation, 64 KiB bootloader, 3,903,488-byte main image, and a second HCPU image slot at `0x62680000`. It also reports calibration and flash/RAM boot-patch regions. The ptab uses SiFli's special `FLASH_BOOT_PATCH`, `FLASH_CAL_TABLE`, and `RAM_BOOT_PATCH` tags, and models the HCPU2 and bootloader pong slots as `app_img2` entries.

See [the live FTAB dump guide](../../docs/TUTORIAL_dump_edit_flash.md) for the exact address translation, full flash-read command, and dump contents.
