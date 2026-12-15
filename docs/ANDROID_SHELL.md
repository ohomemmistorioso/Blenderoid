# Blenderoid 0.1 — Android Shell

This milestone creates the first installable Android application shell.

## Included

- Android application entry point (Java Activity).
- ARM64-only native library target (arm64-v8a).
- JNI bridge proving that Java can load and call native C++.
- CMake-based native build.
- GitHub Actions workflow that builds and uploads a debug APK.

## Not included yet

- Blender 2.79b engine.
- Blender user interface, viewport, modeling tools or Python runtime.
- Android touch-to-GHOST input translation.
- File import/export or rendering.

The status shown in the app explicitly reports that the Blender engine is not integrated yet. This is an infrastructure milestone, not a Blender APK.

## Build

Run Actions → Build Blenderoid Android → Run workflow. The artifact is named blenderoid-0.1-debug-arm64.
