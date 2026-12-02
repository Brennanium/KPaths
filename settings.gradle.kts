pluginManagement {
  plugins {
    id("io.github.brennanium.knapshots") version "0.1.0"
    id("io.github.brennanium.knapshots.compatibility") version "0.1.0"
  }
  resolutionStrategy {
    eachPlugin {
      if (requested.id.id == "org.jetbrains.kotlin.compiler.plugin.devkit") useModule("org.jetbrains.kotlin.compiler.plugin.devkit:settings:0.1.0")
      if (requested.id.id.startsWith("org.jetbrains.kotlin.compiler.plugin.devkit.")) useModule("org.jetbrains.kotlin.compiler.plugin.devkit:plugins:0.1.0")
    }
  }
  repositories {
    gradlePluginPortal()
    mavenCentral()
  }
}

plugins { id("org.jetbrains.kotlin.compiler.plugin.devkit") version "0.1.0" }

dependencyResolutionManagement {
  repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
  repositories {
    if (providers.gradleProperty("kpaths.testKotlinVersion").orNull?.contains("-dev-") == true) {
      listOf("dev", "experimental", "bootstrap").forEach { channel ->
        maven("https://packages.jetbrains.team/maven/p/kt/$channel/") {
          content { includeGroupByRegex("org\\.jetbrains\\.kotlin(\\..*)?") }
        }
      }
    }
    mavenCentral()
  }
}

rootProject.name = "KPaths"

include(
  ":kpaths-annotations",
  ":kpaths-core",
  ":kpaths-jvm",
  ":kpaths-native",
  ":kpaths-reflection-jvm",
  ":kpaths-codegen-model",
  ":kpaths-ksp-codegen",
  ":kpaths-ksp",
  ":kpaths-sample",
  ":kpaths-compiler-plugin",
  ":kpaths-gradle-plugin",
  ":kpaths-compiler-plugin-contributor",
  ":kpaths-compiler-plugin-integration-fixture",
  ":kpaths-compiler-plugin-fixture",
  ":kpaths-compiler-plugin-consumer",
  ":kpaths-editor-fixture",
  ":kpaths-compatibility",
)
