#!/usr/bin/env bash
#
# Read every flash-resident region identified by the live HK10 Pro Max Plus FTAB.
#
# Usage:
#   ./scripts/dump_firmware.sh [SERIAL_PORT] [OUTPUT_DIR] [ftab|all]
#
# The default is "ftab". Use "all" to read all known flash-resident FTAB
# regions, including overlapping boot-patch/calibration views and HCPU2 pong.
#
set -Eeuo pipefail

ROOT_DIR="$(cd -- "$(dirname -- "${BASH_SOURCE[0]}")/.." && pwd)"
PORT="${1:-/dev/ttyUSB0}"
OUT_DIR="${2:-${ROOT_DIR}/dumps/hk10promax-live-$(date +%Y%m%d-%H%M%S)}"
SCOPE="${3:-ftab}"

SFTOOL_BIN="${SFTOOL_BIN:-sftool}"
CHIP="${CHIP:-SF32LB52}"
MEM="${MEM:-nor}"
BAUD="${BAUD:-1000000}"
CONNECT_ATTEMPTS="${CONNECT_ATTEMPTS:-0}"

command -v "$SFTOOL_BIN" >/dev/null 2>&1 || {
    echo "[ERROR] sftool not found: $SFTOOL_BIN" >&2
    echo "Install OpenSiFli/sftool or set SFTOOL_BIN=/path/to/sftool." >&2
    exit 1
}

case "$SCOPE" in
    ftab|all) ;;
    *)
        echo "[ERROR] Scope must be 'ftab' or 'all'." >&2
        exit 2
        ;;
esac

mkdir -p "$OUT_DIR"

# SFTool uses the QSPI2 controller address space (0x12000000).
# The FTAB reports the corresponding flash/XIP aliases (0x62000000+).
declare -a READS
READS+=("$OUT_DIR/ftab.bin@0x12000000:0x00008000")

if [[ "$SCOPE" == "all" ]]; then
    READS+=(
        "$OUT_DIR/ftab_partition.bin@0x12000000:0x00020000"
        "$OUT_DIR/flash_boot_patch.bin@0x12000000:0x00010000"
        "$OUT_DIR/calibration.bin@0x12005000:0x00002000"
        "$OUT_DIR/bootloader.bin@0x12060000:0x00010000"
        "$OUT_DIR/main.bin@0x122C0000:0x003B9000"
        "$OUT_DIR/main_pong.bin@0x12680000:0x003B9000"
    )
fi

echo "[*] HK10 Pro Max Plus live FTAB dump"
echo "    Port : $PORT"
echo "    Chip : $CHIP"
echo "    Mem  : $MEM"
echo "    Baud : $BAUD"
echo "    Scope: $SCOPE"
echo "    Out  : $OUT_DIR"
echo
if [[ "$SCOPE" == "ftab" ]]; then
    echo "[!] Reading the 32 KiB FTAB payload only."
else
    echo "[!] Reading all known flash-resident regions from the decoded live FTAB."
    echo "[!] flash_boot_patch and calibration are overlapping views within the"
    echo "[!] low flash area; bootloader_pong aliases bootloader at the same address."
    echo "[!] ram_boot_patch is in RAM and is not part of this flash read."
fi
echo "[!] SFTool will retry the connection. Once it is waiting, reset/power-cycle"
echo "[!] the watch into its ROM UART download interface."
echo

"$SFTOOL_BIN" \
    -c "$CHIP" -m "$MEM" -p "$PORT" --baud "$BAUD" \
    --before no_reset --after no_reset --connect-attempts "$CONNECT_ATTEMPTS" \
    read_flash "${READS[@]}"

{
    echo "HK10 Pro Max Plus live FTAB dump"
    echo "Scope: $SCOPE"
    echo "SFTool chip: $CHIP"
    echo "Memory: $MEM"
    echo "Baud: $BAUD"
    echo "FTAB source: firmware/hk10promax/project/eh-lb525_hcpu/ptab.json"
    echo "FTAB file length: 0x8000 (32768 bytes)"
    echo "FTAB partition allocation: 0x20000 (131072 bytes)"
    echo "Flash boot patch: 0x12000000 / 0x10000 (overlaps FTAB address range)"
    echo "Calibration: 0x12005000 / 0x2000 (overlaps low flash area)"
    echo "Bootloader pong aliases bootloader at 0x12060000."
    echo "RAM boot patch at 0x20010000 is not included in flash reads."
} > "$OUT_DIR/manifest.txt"

if command -v sha256sum >/dev/null 2>&1; then
    (cd "$OUT_DIR" && sha256sum ./*.bin > SHA256SUMS)
fi

echo
echo "[+] Dump complete:"
ls -lh "$OUT_DIR"
