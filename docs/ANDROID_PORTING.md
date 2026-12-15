# Blenderoid Android porting plan

## Baseline

- Upstream project: Blender
- Source baseline: **v2.79b**
- Android ABI target: **arm64-v8a**
- Initial device target: Android 14 ARM64
- App identity: Blenderoid (independent, unofficial port)

## Why this is a real port

Blender 2.79b was designed for desktop operating systems. Producing an Android APK requires more than changing the compiler target:

1. **Host tools:** Blender's build generates tools that must run on the build machine while the application itself is cross-compiled.
2. **Platform/window system:** the 2.79 GHOST layer needs an Android-capable window, event, input and lifecycle backend. Touch must be translated into useful Blender navigation and selection events.
3. **Dependencies:** every enabled third-party library must be available for Android ARM64 or be ported/disabled with a documented feature impact.
4. **Runtime assets:** Python modules, scripts, fonts, shaders, configuration and other data must be packaged where Blender can find them.
5. **Android entry point:** native code must be loaded by an Android Activity through JNI or an appropriate native-app glue layer.
6. **Graphics:** the chosen OpenGL ES/Vulkan integration must match the rendering code available in the 2.79b baseline and the target device drivers.
7. **Validation:** startup, viewport interaction, saving/loading, basic modeling, materials and rendering must be tested on an actual Android device.

## Milestones

### M0 — Source provenance and reproducibility
- Fetch the upstream `v2.79b` tag.
- Record the resolved commit SHA in build logs.
- Preserve upstream license files.
- Produce a source archive as a CI artifact.

### M1 — Host build investigation
- Identify the exact compiler, CMake, Python and library versions compatible with 2.79b.
- Build host-side code generators.
- Establish a reproducible Linux build before attempting Android cross-compilation.

### M2 — Android platform layer
- Audit the 2.79 GHOST backends.
- Select and integrate a suitable Android window/input backend.
- Implement lifecycle, surface recreation, keyboard, pointer and touch handling.
- Keep desktop backends unchanged.

### M3 — ARM64 dependencies and cross-build
- Create a pinned Android NDK toolchain configuration.
- Build or source compatible ARM64 dependencies.
- Separate host executables from Android target libraries.
- Cross-compile the Blender native components.

### M4 — Android application
- Add the Java/Kotlin Activity and JNI bridge.
- Package native libraries, Python runtime/modules and Blender data.
- Add storage access through Android's supported document/file APIs.
- Produce a debug APK.

### M5 — Device testing
- Verify install and launch on ARM64 Android.
- Test viewport, input, file open/save, materials and rendering.
- Record crashes, memory use and unsupported features.

## CI status

The initial workflow is intentionally a **source preparation** workflow, not an APK build. Do not label an artifact as an APK until the Android platform layer and packaging are implemented and the artifact has passed installation/startup tests.

## Reference material

- Blender upstream source: https://projects.blender.org/blender/blender
- Blender Android platform-support work (newer code; reference only): https://projects.blender.org/blender/blender/pulls/164188
- Android NDK documentation: https://developer.android.com/ndk
