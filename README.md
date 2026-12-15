# Blenderoid

**Blenderoid** is an independent project to investigate and develop an Android ARM64 port of **Blender 2.79b**.

> This project is not affiliated with or endorsed by the Blender Foundation. Blender is a trademark of the Blender Foundation.

## Goal

Bring the complete Blender 2.79b application to Android, including its established 3D workflow: modeling, materials, animation, texturing and rendering. The first milestone is a reproducible source/build pipeline; an installable APK comes only after the native platform port and Android packaging work.

## Current status

- [x] Project repository created.
- [x] Blender 2.79b selected as the source baseline.
- [x] Initial project documentation and source-preparation workflow.
- [ ] Verify and pin the upstream 2.79b source revision.
- [ ] Build a native host-tools configuration.
- [ ] Port the GHOST window/input layer to Android.
- [ ] Port or provide Android-compatible third-party libraries.
- [ ] Cross-compile the Blender native library for `arm64-v8a`.
- [ ] Add Android Activity/JNI packaging and assets.
- [ ] Produce and test a debug APK on a real device.

## Important technical note

Blender 2.79b predates official Android platform support. A successful desktop build or an NDK compile alone is **not** an Android app. The port needs Android windowing/input integration, compatible dependencies, an application entry point, and APK packaging. Newer Blender Android work is useful as technical reference, but it cannot simply be applied to the 2.79b codebase.

## Build preparation

Run **Actions → Prepare Blender 2.79b source → Run workflow**. This first workflow checks out the pinned upstream tag and stores the source archive as an Actions artifact. It does not claim to compile an APK yet.

See [docs/ANDROID_PORTING.md](docs/ANDROID_PORTING.md) for the porting plan.

## Licensing

Blender is distributed under the GNU General Public License (GPL). Any redistributed Blender-derived build must comply with the applicable GPL version and include the required license notices and corresponding source. See the upstream Blender source tree for the exact license files and notices.
