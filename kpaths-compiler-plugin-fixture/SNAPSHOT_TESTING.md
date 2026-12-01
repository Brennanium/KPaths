# Compiler snapshot assertions

KPaths uses Knapshots’ public `assertCompiler` to compare compiler output with inline expectations. The fixture configures the multi-version compiler plugin and its FIR and IR capture options once in Gradle; individual tests provide the source and the output they want to check.

```kotlin
assertCompiler("""
  @Pathable data class Person(val name: String)
  val path = Person.Paths.name
""") {
  fir("""/* expected FIR */""")
  ir("""/* expected IR */""")
}
```

For outputs that differ by compiler version, use the `default` and `versioned` blocks of the corresponding capture. Knapshots supports exact versions, families such as `2.4.*`, and ranges. Bytecode remains an explicit capture when a test needs it.

```kotlin
assertCompiler(source) {
  fir {
    default("""shared FIR""")
    versioned("2.5.*", """FIR for Kotlin 2.5""")
  }
}
```

Use `-Pkpaths.snapshotRecording=none`, `missing`, `failed`, or `all` to control recording for the KPaths fixture. `-Pkpaths.snapshotRecordVersion=true` records a compiler-specific override. Recording deliberately fails after writing expectations so they can be reviewed; rerun with recording disabled to verify. `-Pkpaths.testKotlinVersion=<version>` selects the compiler used by the compatibility tests.

The two captures have different scopes:

- **FIR** renders generated properties and functions that the source actually references and resolves. FIR generation is lazy, so add references for the declarations being checked. A FIR stub is not necessarily the final implementation.
- **IR** describes selected generated classes, supertypes, properties, and functions after generation. It does not show method bodies. Runtime and bytecode tests verify implementation details.

Both capture options are intended for compiler tests. The [compiler compatibility guide](../kpaths-compiler-plugin/COMPATIBILITY.md) describes supported versions and verification commands.
