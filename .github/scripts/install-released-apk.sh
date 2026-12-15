#!/usr/bin/env bash
set -euo pipefail

adb shell df -h /data
adb install -r released.apk
adb shell pm path net.wzmn.wrappli
adb shell am start -n net.wzmn.wrappli/net.wzmn.wrappli.manager.MainActivity
sleep 5
adb shell pidof net.wzmn.wrappli
