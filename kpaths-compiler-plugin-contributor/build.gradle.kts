import org.jetbrains.kotlin.compiler.plugin.devkit.BetaAndRc

plugins {
  id("org.jetbrains.kotlin.compiler.plugin.devkit.compiler-plugin") version "0.1.0"
}

pluginDevKit {
  pluginPackage.set("dev.kpaths.contributor")
  cliVersions("2.4.20", "2.4.21", betaAndRc = BetaAndRc.NONE)
  ideaVersions("261", max = 262)
  componentRegistrar = "dev.kpaths.compiler.contributor.ContributedPathsPluginRegistrar"
  commandLineProcessor = "dev.kpaths.compiler.contributor.DevKitContributorProcessor"
}
kotlin.sourceSets {
  commonMain { kotlin.setSrcDirs(emptyList<String>()) }
  named("cliMain") {
    kotlin.srcDir("src/main/kotlin")
    dependencies { implementation(project(":kpaths-compiler-plugin")) }
  }
  named("ideMain") {
    kotlin.srcDir("src/main/kotlin")
    dependencies { implementation(project(":kpaths-compiler-plugin")) }
  }
}
