import org.jetbrains.kotlin.compiler.plugin.devkit.BetaAndRc

plugins {
  id("org.jetbrains.kotlin.compiler.plugin.devkit.compiler-plugin") version "0.1.0"
  `maven-publish`
}

pluginDevKit {
  pluginPackage.set("dev.kpaths.compiler.plugin")
  cliVersions("2.4.20", "2.4.21", betaAndRc = BetaAndRc.NONE)
  ideaVersions("261", max = 262)
  componentRegistrar = "dev.kpaths.compiler.PathsPluginRegistrar"
  commandLineProcessor = "dev.kpaths.compiler.PathsCommandLineProcessor"
}

kotlin.sourceSets {
  commonMain { kotlin.setSrcDirs(emptyList<String>()) }
  listOf("cliMain", "ideMain").forEach { name ->
    named(name) {
      kotlin.setSrcDirs(listOf(file("src/main/kotlin"), rootProject.file("kpaths-codegen-model/src/main/kotlin"), file("src/$name/kotlin")))
    }
  }
}

publishing.publications.named<MavenPublication>("k" + libs.versions.kotlin.get().substringBefore("-").replace(".", "")) {
  artifactId = "kpaths-compiler-plugin-jvm"
}
