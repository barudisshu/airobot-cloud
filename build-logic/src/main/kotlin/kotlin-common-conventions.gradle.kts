import org.gradle.api.tasks.testing.logging.TestLogEvent
import org.jetbrains.kotlin.gradle.dsl.JvmTarget
import org.jetbrains.kotlin.gradle.dsl.KotlinVersion

repositories {
  mavenCentral()
  gradlePluginPortal()
  google()
}

plugins {
  idea
  java
  signing
  jacoco
  `maven-publish`
  kotlin("jvm")
  kotlin("plugin.spring")
  id("org.jetbrains.dokka")
  id("org.jooq.jooq-codegen-gradle")
  id("org.springframework.boot")
  id("io.spring.dependency-management")
  id("org.jlleitschuh.gradle.ktlint")
  id("org.jetbrains.kotlin.plugin.serialization")
}

group = "com.aitoys.mgt"
version = "1.0.0"

dependencyManagement {
  repositories {
    mavenCentral()
    maven {
      url = uri("https://maven.pkg.github.com/alibaba/spring-cloud-alibaba")
      credentials {
        username = System.getenv("GITHUB_ACTOR")
        password = System.getenv("GITHUB_TOKEN")
      }
    }
  }
  imports {
    mavenBom("org.springframework.cloud:spring-cloud-dependencies:2025.1.0")
    mavenBom("com.alibaba.cloud:spring-cloud-alibaba-dependencies:2025.1.0.0-SNAPSHOT")
  }
}

dependencies {
  // Use the Kotlin JDK standard library
  api(kotlin("stdlib", embeddedKotlinVersion))
  api(kotlin("reflect"))

  implementation("com.fasterxml.jackson.module:jackson-module-kotlin")
  compileOnly("org.projectlombok:lombok")
  developmentOnly("org.springframework.boot:spring-boot-devtools")
  runtimeOnly("io.micrometer:micrometer-registry-prometheus")
  runtimeOnly("org.postgresql:postgresql")

  implementation("org.springframework.boot:spring-boot-starter-actuator")
  implementation("org.springframework.boot:spring-boot-starter-webmvc")
  implementation("org.springframework.boot:spring-boot-starter-log4j2")

  implementation("org.springframework.cloud:spring-cloud-starter-bootstrap")

  testImplementation("org.springframework.boot:spring-boot-starter-actuator-test")
  testImplementation(kotlin("test"))
}

configurations {
  compileOnly {
    extendsFrom(configurations.annotationProcessor.get())
  }
  all {
    exclude(
      group = "org.springframework.boot",
      module = "spring-boot-starter-logging",
    )
    exclude(group = "ch.qos.logback", module = "logback-classic")
  }
}

java {
  sourceCompatibility = JavaVersion.VERSION_25
  targetCompatibility = JavaVersion.VERSION_25
  withSourcesJar() // Include sources JAR
  toolchain {
    languageVersion.set(JavaLanguageVersion.of(25))
  }
}

kotlin {
  jvmToolchain(25)
  sourceSets.all {
    languageSettings {
      languageVersion = "2.3"
    }
  }
  compilerOptions {
    jvmTarget = JvmTarget.JVM_25
    languageVersion = KotlinVersion.KOTLIN_2_3
    apiVersion = KotlinVersion.KOTLIN_2_3
    progressiveMode = true
    freeCompilerArgs.addAll(
      "-Xjvm-default=all",
      "-Xjsr305=strict",
      "-Xexplicit-api=strict",
      "-Xannotation-default-target=param-property",
    )
  }
}

tasks.getByName<org.springframework.boot.gradle.tasks.bundling.BootJar>("bootJar") {
  enabled = false
}

tasks.withType<Test>().configureEach {
  useJUnitPlatform()
  testLogging {
    events(TestLogEvent.FAILED, TestLogEvent.PASSED, TestLogEvent.SKIPPED)
  }
  finalizedBy(tasks.jacocoTestReport)
  jvmArgs(
    "-ea",
    "-Djava.awt.headless=true",
    "-Djdk.attach.allowAttachSelf=true",
    "-Dio.netty.tryReflectionSetAccessible=true",
    "-XX:+EnableDynamicAgentLoading",
    "-Xshare:off",
    "--add-opens",
    "java.base/java.lang=ALL-UNNAMED",
    "--add-opens",
    "java.base/java.net=ALL-UNNAMED",
    "--add-opens",
    "java.base/java.lang.reflect=ALL-UNNAMED",
    "--add-opens",
    "java.base/java.time=ALL-UNNAMED",
    "--add-opens",
    "java.base/java.lang.module=ALL-UNNAMED",
    "--add-opens",
    "java.base/java.util=ALL-UNNAMED",
    "--add-opens",
    "java.base/java.util.concurrent=ALL-UNNAMED",
    "--add-opens",
    "java.base/java.io=ALL-UNNAMED",
    "--add-opens",
    "java.base/java.nio=ALL-UNNAMED",
    "--add-opens",
    "java.base/jdk.internal.loader=ALL-UNNAMED",
    "--add-opens",
    "java.base/jdk.internal.ref=ALL-UNNAMED",
    "--add-opens",
    "java.base/jdk.internal.reflect=ALL-UNNAMED",
    "--add-opens",
    "java.base/jdk.internal.math=ALL-UNNAMED",
    "--add-opens",
    "java.base/jdk.internal.module=ALL-UNNAMED",
  )
}

idea {
  module.isDownloadJavadoc = true
  module.isDownloadSources = true
}
ktlint {
  version.set("1.6.0")
  android = true
  ignoreFailures = false
  enableExperimentalRules = true
  filter {
    include("**/kotlin/**")
    exclude("**/generated/**")
    exclude("**/test/**")
  }
}

tasks.jacocoTestReport {
  dependsOn(tasks.test) // Ensure tests run before generating the report
  reports {
    xml.required.set(true) // Enable XML report
    html.required.set(true) // Enable HTML report
    csv.required.set(false) // Disable CSV report
  }
}
val sourcesjar: TaskProvider<Jar> by tasks.registering(Jar::class) {
  from(sourceSets.getByName("main").allSource)
  archiveClassifier.set("sources")
}

tasks.jar {
  manifest {
    attributes(
      "Implementation-Title" to project.name,
      "Implementation-Version" to project.version,
    )
  }
}

tasks.withType<JavaCompile>().configureEach {
  options.encoding = "UTF-8"
}

publishing {
  publications {
    create<MavenPublication>("maven") {
      from(components["kotlin"])
      artifact(sourcesjar.get())
      pom {
        name.set("Kotlin Easy BDD")
        description.set("An BDD framework for spring project")
        url.set("https://github.com/barudisshu/airobot-cloud")
        licenses {
          license {
            name.set("The Apache License, Version 2.0")
            url.set("https://www.apache.org/licenses/LICENSE-2.0.txt")
          }
        }
        developers {
          developer {
            id.set("barudisshu")
            name.set("Barudisshu")
            email.set("galudisu@gmail.com")
            url.set("https://galudisu.info")
            roles.set(listOf("owner", "developer"))
          }
        }
        scm {
          connection.set("scm:git:git@://github.com/barudisshu/airobot-cloud.git")
          developerConnection.set(
            "scm:git:git@://github.com/barudisshu/airobot-cloud.git",
          )
          url.set("https://github.com/barudisshu/airobot-cloud")
          tag.set("HEAD")
        }
        inceptionYear.set("2025")
      }
    }
    repositories {
      mavenCentral()
    }
  }
}
