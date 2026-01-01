plugins {
  id("kotlin-application-conventions")
}

dependencies {
  api(project(":airobot-common:airobot-common-log"))
  api(project(":airobot-common:airobot-common-swagger"))

  implementation(libs.spring.cloud.starter.alibaba.nacos.discovery)
  implementation(libs.spring.cloud.starter.alibaba.nacos.config)
  implementation(libs.spring.cloud.starter.alibaba.sentinel)

  implementation(libs.spring.boot.starter.validation)
  implementation(libs.spring.boot.starter.actuator)
  implementation(libs.spring.boot.starter.web)
  implementation(libs.spring.boot.starter.security)
  implementation(libs.spring.boot.starter.data.redis)
  implementation(libs.spring.boot.starter.jooq)

  implementation(libs.velocity.engine.core)
  implementation(libs.commons.io)
  implementation(libs.commons.lang3)
  implementation(libs.commons.collections4)

  testImplementation(libs.bundles.junit5.ecosystem)
}
