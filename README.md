# Blenderoid

**Blenderoid** is an independent project to investigate and develop an Android ARM64 port of **Blender 2.79b**.

> This project is not affiliated with or endorsed by the Blender Foundation. Blender is a trademark of the Blender Foundation.

## Goal

Bring the complete Blender 2.79b application to Android, including its established 3D workflow: modeling, materials, animation, texturing and rendering. Development is split into small, verifiable milestones. An installable shell is not yet the Blender engine.

## Current status

- [x] Project repository created.
- [x] Blender 2.79b selected as the source baseline.
- [x] Source-preparation workflow completed; archive and provenance recorded.
- [x] Android application shell with Java Activity and JNI/C++ library.
- [x] ARM64-only Android build configuration.
- [ ] Verify Android shell build in GitHub Actions and test the APK on a device.
- [ ] Build and audit Blender 2.79b host tools.
- [ ] Port the GHOST window/input layer to Android.
- [ ] Port or provide Android-compatible third-party libraries.
- [ ] Cross-compile Blender native components for arm64-v8a.
- [ ] Package Blender Python runtime, scripts, fonts and data.
- [ ] Integrate viewport, touch controls and file access.
- [ ] Produce and test a Blender-powered APK.

## Important technical note

Blender 2.79b predates official Android platform support. A successful desktop build or an NDK compile alone is **not** an Android app. The port needs Android windowing/input integration, compatible dependencies, an application entry point, and APK packaging. Newer Blender Android work is useful as technical reference, but it cannot simply be applied to the 2.79b codebase.

## Workflows

- **Prepare Blender 2.79b source** downloads and archives the upstream source. It does not compile an APK.
- **Build Blenderoid Android** compiles the current Android shell and uploads a debug APK artifact. The shell currently reports that the Blender engine is not integrated.

Open **Actions** to run either workflow manually.

See [docs/ANDROID_PORTING.md](docs/ANDROID_PORTING.md) and [docs/ANDROID_SHELL.md](docs/ANDROID_SHELL.md).

## Licensing

Blender is distributed under the GNU General Public License (GPL). Any redistributed Blender-derived build must comply with the applicable GPL version and include the required license notices and corresponding source. See the upstream Blender source tree for the exact license files and notices.
