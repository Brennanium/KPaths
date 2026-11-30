import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
  alias(libs.plugins.kotlin.jvm)
  `java-gradle-plugin`
  `maven-publish`
}

kotlin {
  compilerOptions.jvmTarget.set(JvmTarget.JVM_11)
}

java {
  sourceCompatibility = JavaVersion.VERSION_11
  targetCompatibility = JavaVersion.VERSION_11
}

dependencies {
  // The consumer supplies its Kotlin Gradle plugin. Publishing this as a runtime dependency
  // would silently upgrade a consumer's Kotlin version to the version used to build KPaths.
  compileOnly("org.jetbrains.kotlin:kotlin-gradle-plugin-api:${libs.versions.kotlin.get()}")
  testImplementation("org.jetbrains.kotlin:kotlin-gradle-plugin-api:${libs.versions.kotlin.get()}")
  testImplementation(kotlin("test"))
  testImplementation(gradleTestKit())
  testImplementation(libs.junit.jupiter)
  testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}

gradlePlugin {
  plugins {
    create("kpathsCompiler") {
      id = "dev.kpaths.gradle-plugin"
      implementationClass = "dev.kpaths.gradle.KPathsGradlePlugin"
      displayName = "KPaths compiler plugin"
      description = "Generates nested KPaths catalogs with the Kotlin compiler."
    }
  }
}

val generateCoordinates = tasks.register("generateCoordinates") {
  val output = layout.buildDirectory.dir("generated/kpaths-coordinates")
  val artifactGroup = project.group.toString()
  val artifactVersion = project.version.toString()
  inputs.property("artifactGroup", artifactGroup)
  inputs.property("artifactVersion", artifactVersion)
  outputs.dir(output)
  doLast {
    val file = output.get().file("dev/kpaths/gradle/KPathsCoordinates.kt").asFile
    file.parentFile.mkdirs()
    file.writeText("""
      package dev.kpaths.gradle
      internal const val KPATHS_GROUP = "$artifactGroup"
      internal const val KPATHS_VERSION = "$artifactVersion"
    """.trimIndent() + "\n")
  }
}

kotlin.sourceSets.named("main") { kotlin.srcDir(generateCoordinates) }

tasks.test {
  useJUnitPlatform()
  dependsOn("jar")
  dependsOn(":kpaths-compiler-plugin:k${libs.versions.kotlin.get().substringBefore("-").replace(".", "")}Jar", ":kpaths-core:jvmJar", ":kpaths-annotations:jvmJar")
  inputs.file(rootProject.file("kpaths-compiler-plugin/build/libs/kpaths-compiler-plugin-k${libs.versions.kotlin.get().substringBefore("-").replace(".", "")}-${project.version}.jar"))
  systemProperty("kpaths.compilerTarget", "k" + libs.versions.kotlin.get().substringBefore("-").replace(".", ""))
  systemProperty("kpaths.projectDir", rootProject.projectDir.absolutePath)
  systemProperty("kpaths.version", project.version.toString())
  systemProperty("kpaths.kotlinVersion", libs.versions.kotlin.get())
  systemProperty("kpaths.testKotlinVersion", providers.gradleProperty("kpaths.testKotlinVersion").orElse(libs.versions.kotlin).get())
}
