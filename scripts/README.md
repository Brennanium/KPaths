# Compatibility testing

KPaths uses Knapshots' Gradle tasks to test Kotlin compiler and Android Studio compatibility. The tasks resolve toolchain versions and run locally as well as in CI. The compiler task invokes KPaths’ compiler regression checks; Knapshots orchestrates editor tests directly.

```sh
./gradlew :kpaths-compatibility:compilerCompatibility --kotlin-version 2.4.21 --platform jvm
./gradlew :kpaths-compatibility:compilerCompatibility --kotlin-version '2.5.0-dev*' --platform jvm,native
./gradlew :kpaths-compatibility:editorCompatibility --ide-version 2026.2.2.8
```

Native verification requires an Apple Silicon Mac and an available iOS simulator. Android Studio verification uses an isolated IDE installation; on headless Linux set `KPATHS_USE_XVFB=true` and install Xvfb. The editor task prepares a local Maven repository containing the multi-version compiler plugin and runs the KPaths editor assertions. Pass `--ide-path "/path/to/Android Studio.app"` to use a local installation. The CI matrix builds one candidate and uses `--skip-preparation` to test the same JAR across IDEs. Reports are written under `kpaths-compatibility/build/reports/knapshots`.

A sibling Knapshots checkout is used by default. Pass `-Pknapshots.checkout=/path/to/Knapshots` to select another checkout; CI checks out a pinned Knapshots revision into `.knapshots`.

The earlier Python compatibility experiments remain as historical references. KPaths-specific publishing and documentation scripts also remain here.

## Inspiration

- [Metro](https://github.com/ZacSweers/metro) informed the compiler and IDE compatibility matrices and Linux editor testing.
- [Kotlin External FIR Support](https://github.com/Mr3zee/Kotlin-External-FIR-Support) provides the KEFS IDE integration and informed compiler-version discovery.
- The [Kotlin compiler plugin template](https://github.com/Kotlin/compiler-plugin-template) and [kotlin-structural-typing](https://github.com/obabichev/kotlin-structural-typing) informed compiler plugin fixture organization.
- Point-Free's [Macro Testing](https://github.com/pointfreeco/swift-macro-testing) inspired the inline compiler and KSP snapshot workflow.
