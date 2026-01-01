// The settings file is the entry point of every Gradle build.
// Its primary purpose is to define the subprojects.
// It is also used for some aspects of project-wide configuration, like managing plugins, dependencies, etc.
// https://docs.gradle.org/current/userguide/settings_file_basics.html

pluginManagement {
  repositories {
    gradlePluginPortal()
    mavenCentral()
  }
}

dependencyResolutionManagement {
  includeBuild("build-logic")
  // Use Maven Central as the default repository (where Gradle will download dependencies) in all subprojects.
  @Suppress("UnstableApiUsage")
  repositories {
    gradlePluginPortal()
    mavenCentral()
    maven {
      url = uri("https://maven.pkg.github.com/alibaba/spring-cloud-alibaba")
    }
    mavenLocal()
  }
}

plugins {
  // Use the Foojay Toolchains plugin to automatically download JDKs required by subprojects.
  id("org.gradle.toolchains.foojay-resolver-convention") version "1.0.0"
}

include(":airobot-api:airobot-api-system")
include(":airobot-common:airobot-common-core")
include(":airobot-common:airobot-common-datascope")
include(":airobot-common:airobot-common-datasource")
include(":airobot-common:airobot-common-log")
include(":airobot-common:airobot-common-redis")
include(":airobot-common:airobot-common-hazelcast")
include(":airobot-common:airobot-common-seata")
include(":airobot-common:airobot-common-security")
include(":airobot-common:airobot-common-sensitive")
include(":airobot-common:airobot-common-swagger")

include(":airobot-auth")
include(":airobot-gateway")

include(":airobot-modules:airobot-file")
include(":airobot-modules:airobot-gen")
include(":airobot-modules:airobot-job")
include(":airobot-modules:airobot-system")

include(":airobot-visual:airobot-monitor")

includeBuild("build-logic")

rootProject.name = "airobot-cloud"
