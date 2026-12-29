#!/bin/sh
set -eu
cd "$(dirname "$0")"

bundle=out/Nearby.app/Contents
mkdir -p "$bundle/MacOS"
blood build "$@" -o "$bundle/MacOS/Nearby.new"
cp Info.plist "$bundle/"
mv "$bundle/MacOS/Nearby.new" "$bundle/MacOS/Nearby"
