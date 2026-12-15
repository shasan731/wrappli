#!/usr/bin/env bash
set -euo pipefail

trap 'adb logcat -d -b crash 2>/dev/null | tail -n 200 || true' ERR

apk="${1:-released.apk}"

# The package name comes from the APK itself, so this also checks APKs of older tags.
aapt2="$(find "${ANDROID_HOME:-${ANDROID_SDK_ROOT:-/usr/local/lib/android/sdk}}/build-tools" -name aapt2 -type f | sort -V | tail -n 1)"
test -n "$aapt2" || { echo 'aapt2 not found in the Android SDK build-tools.' >&2; exit 1; }
pkg="$("$aapt2" dump packagename "$apk")"
echo "APK package: $pkg"
bash "$(dirname "$0")/check-app-id.sh" "$pkg"

for attempt in {1..30}; do
    if adb shell pm path android >/dev/null 2>&1; then
        break
    fi
    sleep 2
done
adb shell pm path android
adb shell df -h /data
adb install -r "$apk"
adb shell pm path "$pkg"
adb shell am start -W -n "$pkg/net.wzmn.wrappli.manager.MainActivity"
sleep 5
adb shell pidof "$pkg"
