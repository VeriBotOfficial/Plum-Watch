#!/usr/bin/env bash
#
# Flash primary HK10 Pro Max Plus images using the live FTAB addresses.
#
# Usage:
#   ./scripts/flash_firmware.sh [SERIAL_PORT] [BUILD_DIR]
#
# The low-flash FTAB and flash-boot-patch ranges overlap in the decoded table.
# This helper leaves that area untouched and writes only the non-overlapping
# bootloader and main image regions.
#
set -Eeuo pipefail

ROOT_DIR="$(cd -- "$(dirname -- "${BASH_SOURCE[0]}")/.." && pwd)"
PROJECT_DIR="$ROOT_DIR/firmware/hk10promax/project"
PORT="${1:-/dev/ttyUSB0}"

if (($# > 0)); then shift; fi
BUILD_DIR="${1:-$PROJECT_DIR/build_eh-lb525_hcpu}"

SFTOOL_BIN="${SFTOOL_BIN:-sftool}"
CHIP="${CHIP:-SF32LB52}"
MEM="${MEM:-nor}"
BAUD="${BAUD:-1000000}"
CONNECT_ATTEMPTS="${CONNECT_ATTEMPTS:-0}"

command -v "$SFTOOL_BIN" >/dev/null 2>&1 || {
    echo "[ERROR] sftool not found: $SFTOOL_BIN" >&2
    exit 1
}

[[ -d "$BUILD_DIR" ]] || {
    echo "[ERROR] Build directory not found: $BUILD_DIR" >&2
    exit 1
}

check_image() {
    local file="$1"
    local max_size="$2"
    local size
    [[ -f "$file" ]] || {
        echo "[ERROR] Required image missing: $file" >&2
        exit 1
    }
    size="$(wc -c < "$file" | tr -d '[:space:]')"
    if (( size == 0 || size > max_size )); then
        echo "[ERROR] Invalid image size for $file: $size bytes (max $max_size)." >&2
        exit 1
    fi
}

check_image "$BUILD_DIR/bootloader.bin" 65536
check_image "$BUILD_DIR/main.bin" 3903488

declare -a WRITE_IMAGES=(
    "$BUILD_DIR/bootloader.bin@0x12060000"
    "$BUILD_DIR/main.bin@0x122C0000"
)

echo "[*] Target: HK10 Pro Max Plus / SF32LB52"
echo "    Port : $PORT"
echo "    Build: $BUILD_DIR"
echo "    Write:"
printf '      %s\n' "${WRITE_IMAGES[@]}"
echo
echo "[!] FTAB and flash_boot_patch occupy overlapping low-flash addresses."
echo "[!] This helper leaves that area untouched."
echo "[!] Keep a complete original dump before writing firmware."
read -r -p "Type FLASH HK10PROMAX to continue: " confirmation
if [[ "$confirmation" != "FLASH HK10PROMAX" ]]; then
    echo "[CANCELLED] No write was started."
    exit 1
fi

echo
echo "[!] SFTool will retry the ROM connection. Once it is waiting, reset/"
echo "[!] power-cycle the watch into its confirmed ROM UART download interface."
"$SFTOOL_BIN" \
    -c "$CHIP" -m "$MEM" -p "$PORT" --baud "$BAUD" \
    --before no_reset --after no_reset --connect-attempts "$CONNECT_ATTEMPTS" \
    write_flash --verify "${WRITE_IMAGES[@]}"

echo
echo "[+] SFTool completed the requested write with verification enabled."
