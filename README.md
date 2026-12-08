# OR-Tools for Fabric

[Google OR-Tools](https://developers.google.com/optimization) 9.15.6755 packaged as a Fabric library mod, so mods that use it don't each have to ship ~100 MB of native libraries.

Contains, as nested jars:
- `ortools-java` (Java API) and `protobuf-java`
- Natives for macOS (arm64, x64), Linux (x64, arm64) and Windows (x64)

It does nothing by itself. Install it when a mod (such as SkyGarden) requires it.

## For mod developers
Compile against OR-Tools without bundling it, and depend on this mod:

```kotlin
implementation("com.google.ortools:ortools-java:9.15.6755")
```
```json
"depends": { "ortools": ">=9.15.6755" }
```
Call `com.google.ortools.Loader.loadNativeLibraries()` before using the solvers; it picks the right native for the platform.

## Versioning
`<OR-Tools version>+<packaging revision>`, e.g. `9.15.6755+1`.

## Building
Java 25. `./gradlew build` → `build/libs/ortools-fabric-<version>.jar`. Set `ortools_platforms` in `gradle.properties` to change which natives are bundled.

## License
OR-Tools is Apache-2.0 (`LICENSE`), protobuf is BSD-3-Clause (`LICENSE-protobuf`). This packaging is also Apache-2.0. Not affiliated with Google.

## Downloads
Each release has `ortools-fabric-<version>.jar` with natives for every platform (~115 MB), and slim jars with natives for one platform only (~23 MB): `ortools-fabric-darwin-aarch64-…`, `darwin-x86-64`, `linux-x86-64`, `linux-aarch64`, `win32-x86-64`. Install one of them.

Build a single-platform jar with `./gradlew build -Portools_platforms=linux-x86-64`.
