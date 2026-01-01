plugins {
  id("kotlin-application-conventions")
}

dependencies {
  api(project(":airobot-common:airobot-common-redis"))

  implementation(libs.spring.cloud.starter.gateway.server.webmvc)
  implementation(libs.spring.cloud.starter.alibaba.nacos.discovery)
  implementation(libs.spring.cloud.starter.alibaba.nacos.config)
  implementation(libs.spring.cloud.starter.alibaba.sentinel)

  implementation(libs.spring.cloud.alibaba.sentinel.gateway)
  implementation(libs.spring.cloud.loadbalancer)

  implementation(libs.spring.boot.starter.actuator)
  implementation(libs.spring.boot.starter.cache)
  implementation(libs.springdoc)

  implementation(libs.caffeine)
  implementation(libs.kaptcha)
  implementation(libs.sentinel.datasource.nacos)

  testImplementation(libs.bundles.junit5.ecosystem)
}
