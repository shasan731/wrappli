#!/usr/bin/env bash
set -euo pipefail

export GRADLE_USER_HOME="$HOME/gradle"
adb shell settings put secure show_ime_with_hard_keyboard 1
for attempt in 1 2 3; do
  if ./gradlew --console=plain --no-daemon help; then break; fi
  if [ "$attempt" -eq 3 ]; then exit 1; fi
  sleep 10
done
if ! ./gradlew --console=plain --no-daemon :shell:connectedDebugAndroidTest; then
  adb exec-out screencap -p > shell-emulator-failure.png || true
  exit 1
fi
