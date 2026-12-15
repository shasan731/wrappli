#!/usr/bin/env bash
set -euo pipefail

adb shell settings put secure show_ime_with_hard_keyboard 1
if ! ./gradlew --console=plain --no-daemon :shell:connectedDebugAndroidTest; then
  adb exec-out screencap -p > shell-emulator-failure.png || true
  exit 1
fi
