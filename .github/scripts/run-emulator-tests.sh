#!/usr/bin/env bash
set -euo pipefail

if ! ./gradlew --console=plain --no-daemon :shell:connectedDebugAndroidTest; then
  adb exec-out screencap -p > shell-emulator-failure.png || true
  exit 1
fi
