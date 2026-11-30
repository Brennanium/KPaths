plugins {
  id("io.github.brennanium.knapshots.compatibility")
}

val defaultCheckout = if (rootProject.file(".knapshots/settings.gradle.kts").isFile) ".knapshots" else "../Knapshots"
val knapshotsCheckout = rootProject.file(
  providers.gradleProperty("knapshots.checkout")
    .orElse(providers.environmentVariable("KNAPSHOTS_CHECKOUT"))
    .orElse(defaultCheckout).get(),
).absolutePath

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
  driverEnvironment.put("KNAPSHOTS_CHECKOUT", knapshotsCheckout)
  driverEnvironment.put("ORG_GRADLE_PROJECT_knapshots.checkout", knapshotsCheckout)
}
