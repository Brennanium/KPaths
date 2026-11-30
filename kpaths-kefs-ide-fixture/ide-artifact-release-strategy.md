# IDE compatibility and releases

KPaths builds one multi-version compiler plugin JAR for Kotlin and the supported IDE compiler families. KEFS can discover its IDE implementation from that same JAR, so releases do not need a separate IDE-artifact repository.

The [IDE compatibility workflow](../.github/workflows/ide-compatibility.yml) uses Knapshots to test the bundled plugin with selected Android Studio versions. A successful result applies to the tested versions; compiling an IDE implementation into the JAR does not establish compatibility on its own.

Android Studio 2026.2.2.8 (build 262) passed a local imported-project check with KEFS 0.5.0-262. Android Studio 2026.1.4.8 (build 261) with KEFS 0.5.0-261 is under investigation: a headless property-path check passed, but a nested case path triggered a Kotlin analysis exception while rendering a generated declaration inlay. The imported-project check was stopped while that reference remained unresolved. The compiler plugin and IDE matrix remain experimental until these checks and their CI integration have been verified.
