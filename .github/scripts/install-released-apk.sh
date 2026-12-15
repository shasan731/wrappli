#!/usr/bin/env bash
set -euo pipefail

trap 'adb logcat -d -b crash 2>/dev/null | tail -n 200 || true' ERR

for attempt in {1..30}; do
    if adb shell pm path android >/dev/null 2>&1; then
        break
    fi
    sleep 2
done
adb shell pm path android
adb shell df -h /data
adb install -r released.apk
adb shell pm path net.wzmn.wrappli
adb shell am start -n net.wzmn.wrappli/net.wzmn.wrappli.manager.MainActivity
sleep 5
adb shell pidof net.wzmn.wrappli
