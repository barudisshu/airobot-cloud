import org.gradle.api.tasks.testing.logging.TestLogEvent

plugins {
  id("kotlin-common-conventions")
  `java-library`
  jacoco
  signing
  `maven-publish`
}

tasks.withType<Test>().configureEach {
  useJUnitPlatform()
  testLogging {
    events(
      TestLogEvent.FAILED,
      TestLogEvent.PASSED,
      TestLogEvent.SKIPPED,
    )
  }
  jvmArgs(
    "-ea",
    "-Djava.awt.headless=true",
    "-Djdk.attach.allowAttachSelf=true",
    "-Dio.netty.tryReflectionSetAccessible=true",
    "-XX:+EnableDynamicAgentLoading",
    "-Xshare:off",
  )
  finalizedBy(tasks.jacocoTestReport)
}
