#!/usr/bin/env bash
# Fails when the Wrappli manager would ship under upstream's package name.
#
# Upstream Wrappli is published as net.wzmn.wrappli, signed with its author's key. This fork signs
# with its own key, so an APK of this fork with that package name looks like a repackaged copy of
# upstream's app: Play Protect blocks it as harmful and phones refuse to install it, even after
# "Install anyway". The emulators in CI have no Play Protect, so only this check catches it.
#
# Usage: check-app-id.sh [package]   (default: the applicationId in manager/build.gradle.kts)
set -euo pipefail

root="$(cd "$(dirname "$0")/../.." && pwd)"
upstream='net.wzmn.wrappli'

pkg="${1:-}"
if [ -z "$pkg" ]; then
    pkg="$(awk -F '"' '/^[[:space:]]*applicationId =/ {print $2; exit}' "$root/manager/build.gradle.kts")"
fi
test -n "$pkg" || { echo 'Could not read the manager applicationId.' >&2; exit 1; }

if [ "$pkg" = "$upstream" ] || [ "$pkg" = "$upstream.smoke" ]; then
    echo "The manager's package name is upstream's ($pkg). Phones refuse it under this fork's key; set applicationId in manager/build.gradle.kts to this fork's own name." >&2
    exit 1
fi

# Generated apps look for the manager by package name (shell <queries>); without it they cannot
# find or verify the manager.
if [ -z "${1:-}" ] && ! grep -q "<package android:name=\"$pkg\" />" "$root/shell/src/main/AndroidManifest.xml"; then
    echo "shell/src/main/AndroidManifest.xml does not list the manager ($pkg) in <queries>." >&2
    exit 1
fi

echo "Manager package name: $pkg (not upstream's)"
