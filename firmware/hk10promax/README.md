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

The live FTAB reports a 128 KiB FTAB allocation, 64 KiB bootloader, 3,903,488-byte main image, and a second HCPU image slot at `0x62680000`. It also reports calibration and flash/RAM boot-patch regions. The low-flash patch and calibration entries overlap the FTAB address range, so the ptab records their addresses as custom metadata rather than treating them as independent writable partitions.

See [the live FTAB dump guide](../../docs/TUTORIAL_dump_edit_flash.md) for the exact address translation, full flash-read command, and dump contents.
