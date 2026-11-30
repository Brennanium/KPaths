# KEFS integration research

This directory contains earlier experiments with distributing IDE-specific compiler plugin JARs through a separate repository. KPaths now builds one multi-version compiler plugin JAR for both Gradle and KEFS. The old fixture and its scripts remain as research; they are not the current consumer setup or compatibility workflow.

Use Knapshots to test the bundled JAR with Android Studio:

```sh
./gradlew :kpaths-compatibility:editorCompatibility --ide-version 2026.2.2.8
```

See [IDE compatibility and releases](ide-artifact-release-strategy.md) for the current verification status and [compatibility testing](../scripts/README.md) for local and CI usage.
