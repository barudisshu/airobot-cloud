plugins {
  id("kotlin-application-conventions")
}

dependencies {
  api(project(":airobot-common:airobot-common-core"))

  implementation(libs.spring.boot.starter.web)
  implementation(libs.spring.boot.starter.actuator)
  implementation(libs.spring.boot.starter.jooq)
  implementation(libs.spring.boot.starter.security)

  implementation(libs.spring.cloud.starter.openfeign)

  implementation(libs.commons.lang3)
  implementation(libs.validation.api)

  testImplementation(libs.bundles.junit5.ecosystem)
}
