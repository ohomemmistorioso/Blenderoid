#!/usr/bin/env bash
set -euo pipefail

BLENDER_REF="${BLENDER_REF:-v2.79b}"
WORK_DIR="${WORK_DIR:-$PWD/work}"
SOURCE_DIR="$WORK_DIR/blender"

mkdir -p "$WORK_DIR"

if [[ -d "$SOURCE_DIR/.git" ]]; then
  git -C "$SOURCE_DIR" fetch --depth 1 origin "refs/tags/$BLENDER_REF:refs/tags/$BLENDER_REF"
  git -C "$SOURCE_DIR" checkout --detach "$BLENDER_REF"
else
  git clone --depth 1 --branch "$BLENDER_REF" https://projects.blender.org/blender/blender.git "$SOURCE_DIR"
fi

test -f "$SOURCE_DIR/CMakeLists.txt"
test -d "$SOURCE_DIR/source/blender"

COMMIT="$(git -C "$SOURCE_DIR" rev-parse HEAD)"
printf 'Blender ref: %s\nCommit: %s\n' "$BLENDER_REF" "$COMMIT" | tee "$WORK_DIR/SOURCE_REVISION.txt"

tar -czf "$WORK_DIR/blender-$BLENDER_REF-source.tar.gz" -C "$WORK_DIR" blender
sha256sum "$WORK_DIR/blender-$BLENDER_REF-source.tar.gz" | tee "$WORK_DIR/SOURCE_SHA256.txt"

echo "Source preparation complete. This script does not build an Android APK."
