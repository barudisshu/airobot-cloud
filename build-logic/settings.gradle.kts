pluginManagement {
  repositories {
    gradlePluginPortal()
    google()
    mavenCentral()
    maven {
      url = uri("https://maven.pkg.github.com/alibaba/spring-cloud-alibaba")
    }
    mavenLocal()
  }
}

dependencyResolutionManagement {

  // Use Maven Central and the Gradle Plugin Portal for resolving dependencies in the shared build logic (`buildSrc`) project.
  @Suppress("UnstableApiUsage")
  repositories {
    google()
    mavenCentral()
    gradlePluginPortal()
    maven {
      url = uri("https://maven.pkg.github.com/alibaba/spring-cloud-alibaba")
    }
    mavenLocal()
  }

  // Reuse the version catalog from the main build.
  versionCatalogs {
    create("libs") {
      from(files("../gradle/libs.versions.toml"))
    }
  }
}

rootProject.name = "build-logic"
