plugins {
  // The Kotlin DSL plugin provides a convenient way to develop convention plugins.
  // Convention plugins are located in `src/main/kotlin`, with the file extension `.gradle.kts`,
  // and are applied in the project's `build.gradle.kts` files as required.
  `kotlin-dsl`
}

kotlin {
  jvmToolchain(25)
}

dependencies {
  // Add a dependency on the Kotlin Gradle plugin, so that convention plugins can apply it.
  implementation(libs.kotlin.gradle.plugin)
  implementation(libs.kotlin.serialization.gradle.plugin)
  implementation(libs.ktlint.gradle.plugin)
  implementation(libs.shadow.gradle.plugin)
  implementation(libs.dokka.gradle.plugin)
  implementation(libs.jooq.gradle.plugin)
  implementation(libs.kotlin.spring.gradle.plugin)
  implementation(libs.spring.boot.gradle.plugin)
  implementation(libs.spring.dependency.management.gradle.plugin)
}
