plugins {
  id("io.github.brennanium.knapshots.compatibility")
}

knapshotsCompatibility {
  compilerDriver.set(rootProject.layout.projectDirectory.file("scripts/knapshots-compiler-driver.sh"))
  editorTestTask.set(":kpaths-editor-fixture:editorTest")
  editorPreparationTasks.set(listOf(
    ":kpaths-compiler-plugin:publishK${libs.versions.kotlin.get().substringBefore("-").replace(".", "")}PublicationToFunctionalTestRepository",
    ":kpaths-gradle-plugin:publishAllPublicationsToFunctionalTestRepository",
    ":kpaths-core:publishJvmPublicationToFunctionalTestRepository",
    ":kpaths-annotations:publishJvmPublicationToFunctionalTestRepository",
  ))
  useKefs.set(true)
  useXvfb.set(providers.environmentVariable("KPATHS_USE_XVFB").map { it.toBooleanStrict() }.orElse(false))
}
