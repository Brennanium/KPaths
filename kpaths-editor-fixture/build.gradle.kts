plugins {
  alias(libs.plugins.kotlin.jvm)
  id("io.github.brennanium.knapshots")
}

dependencies {
  testImplementation(libs.junit.jupiter)
  testRuntimeOnly("org.junit.platform:junit-platform-launcher")
  testRuntimeOnly(project(":kpaths-core"))
  testRuntimeOnly(project(":kpaths-annotations"))
}

knapshots {
  repository.set(rootProject.layout.buildDirectory.dir("functionalTestRepo"))
  editor {
    gradlePlugin {
      id.set("dev.kpaths.gradle-plugin")
      version.set(project.version.toString())
    }
    idePlugin { kefs { } }
  }
}

tasks.test {
  useJUnitPlatform { excludeTags("ide-integration") }
}

tasks.register<Test>("editorTest") {
  description = "Runs the imported-project editor assertions in Android Studio."
  group = "verification"
  testClassesDirs = sourceSets.test.get().output.classesDirs
  classpath = sourceSets.test.get().runtimeClasspath
  useJUnitPlatform { includeTags("ide-integration") }
  shouldRunAfter(tasks.test)
}
