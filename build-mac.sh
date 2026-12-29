#!/bin/sh
set -eu
cd "$(dirname "$0")"

bundle=out/Nearby.app/Contents
mkdir -p "$bundle/MacOS"
if [ "$#" -eq 0 ]; then
  set -- --release --opt 3 --lto full
fi
blood build "$@" -o "$bundle/MacOS/Nearby.new"
cp Info.plist "$bundle/"
if [ -n "${NEARBY_VERSION:-}" ]; then
  /usr/libexec/PlistBuddy -c "Set :CFBundleShortVersionString $NEARBY_VERSION" "$bundle/Info.plist"
  /usr/libexec/PlistBuddy -c "Set :CFBundleVersion $NEARBY_VERSION" "$bundle/Info.plist"
fi
mv "$bundle/MacOS/Nearby.new" "$bundle/MacOS/Nearby"
codesign --force --deep --sign - out/Nearby.app
