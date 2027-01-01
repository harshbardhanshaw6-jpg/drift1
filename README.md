# SLIDE — S15 interactive live wallpaper (prototype 0.2.0)

This is an Android **live wallpaper source project**, not a rendered wallpaper video.
It uses Google Filament for real-time glTF rendering and includes the user-supplied
Nissan Silvia S15 custom OBJ/MTL model converted to GLB, plus a generated night-highway
scene module.

## Included in this build

- Android `WallpaperService` entry point and wallpaper picker activity.
- Filament 1.82.0 renderer and GLB loading via gltfio.
- User-supplied S15 geometry and the texture maps that could be resolved from the archive.
- A procedural night-highway scene module: wet dark asphalt, lane markings, guardrails,
  modular skyline blocks and cyan street lights.
- Touch drag steers the car's yaw; release returns steering toward centre and triggers
  a short drift-angle easing effect.
- Filament post-processing bloom and filmic tone mapping are enabled.
- Directional blue key light and dark night sky.

## Not finished yet — do not mistake these for implemented features

- The supplied MTL references several source textures that are not present in the
  uploaded archive. The GLB conversion resolves the maps available in the archive;
  it does not magically recreate missing maps. The current GLB has image textures on
  17 of its 32 material groups.
- The road module is a procedural *starter scene*, not an exact reconstruction of the
  Pinterest wallpaper. A clean copy of that wallpaper image is still needed to match
  its road layout, camera angle, buildings, signs, skyline and lighting precisely.
- Road transitions, true runtime GPU instancing, animated tyre smoke/dust particles,
  independent headlamp flicker, physically accurate wet-road planar reflections,
  and volumetric light shafts are not implemented in this prototype yet.
- Bloom and filmic grading are enabled. The scene still needs a proper HDR environment
  and calibrated material/lighting pass for final visual quality.
- The current touch response rotates the car; it is not a complete vehicle physics model
  with wheel steering, suspension, tyre slip and force-based drift simulation.

## Build

1. Open this folder in Android Studio (Giraffe or newer recommended).
2. Use JDK 17 and allow Gradle to sync the Filament 1.82.0 dependencies from Maven Central.
3. Build and install the `app` configuration on an Android device with OpenGL ES 3.0.
4. Launch **SLIDE** and tap **Set live wallpaper**.
5. Drag horizontally on the home/lock-screen wallpaper to steer.

This environment did not contain Android SDK/Gradle, so an APK could not be built or
runtime-tested here. Treat this as source code requiring an Android Studio build/test pass.

## Performance target

The scene is intentionally modest in geometry count. The S15 model itself is around
557k triangles before GPU upload. On mid-range phones, use a reduced-resolution model
or an LOD before enabling high-resolution reflection buffers and volumetric effects.

## References used for the renderer architecture

- Filament overview and Android artifacts: https://google.github.io/filament/
- Filament Android live-wallpaper sample: https://github.com/google/filament/tree/main/android/samples/sample-live-wallpaper
- Filament glTF viewer / GLB loading sample: https://github.com/google/filament/tree/main/android/samples/sample-gltf-viewer

## Asset note

The S15 model and textures were supplied by the user in this conversation. Confirm the
asset's redistribution rights before publishing this repository or sharing the model
outside a private build.
