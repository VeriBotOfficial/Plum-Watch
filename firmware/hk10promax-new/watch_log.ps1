#Requires -Version 5.1
# Watch UART log viewer for the ESP8266 bridge (COM port).
# Usage: .\watch_log.ps1 -Port COM4 -Baud 1000000
#   Then power-cycle / press reset on the watch and watch the boot log.
#   Ctrl+C stops. If output is garbage or empty, try -Baud 921600 / 460800 / 115200.
param(
    [string]$Port = "COM3",
    [int]$Baud = 1000000
)

# Windows PowerShell 5.1: SerialPort is in System.dll (already loaded).
# PowerShell 7+: it lives in a separate System.IO.Ports assembly.
if (-not ('System.IO.Ports.SerialPort' -as [type])) {
    try { Add-Type -AssemblyName System.IO.Ports } catch { }
}
if (-not ('System.IO.Ports.SerialPort' -as [type])) {
    Write-Host "System.IO.Ports is not available in this PowerShell. Try pwsh 7+ or use PuTTY." -ForegroundColor Red
    exit 1
}

$sp = New-Object System.IO.Ports.SerialPort $Port, $Baud, "None", 8, "One"
$sp.ReadTimeout = 500
try { $sp.Open() } catch { Write-Host "Cannot open ${Port}: $_" -ForegroundColor Red; exit 1 }
Write-Host "Listening on $Port @ ${Baud} baud - reset the watch now. Ctrl+C to stop." -ForegroundColor Green
$sw = [System.Diagnostics.Stopwatch]::StartNew()
while ($true) {
    try {
        $line = $sp.ReadLine()
        $ts = $sw.Elapsed.TotalSeconds.ToString("F1")
        Write-Host ("[" + $ts + "s] " + $line)
    } catch [System.TimeoutException] {
        # no data, keep waiting
    } catch {
        # partial line / disconnect noise, keep going
    }
}
