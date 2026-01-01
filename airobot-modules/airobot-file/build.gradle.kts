plugins {
  id("kotlin-application-conventions")
}

dependencies {
  api(project(":airobot-api:airobot-api-system"))

  implementation(libs.spring.cloud.starter.alibaba.nacos.discovery)
  implementation(libs.spring.cloud.starter.alibaba.nacos.config)
  implementation(libs.spring.cloud.starter.alibaba.sentinel)

  implementation(libs.spring.boot.starter.actuator)
  implementation(libs.spring.boot.starter.web)

  implementation(libs.minio)

  testImplementation(libs.bundles.junit5.ecosystem)
}
