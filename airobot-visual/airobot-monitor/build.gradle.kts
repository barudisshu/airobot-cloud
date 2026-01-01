plugins {
  id("kotlin-application-conventions")
}

dependencies {
  implementation(libs.spring.boot.admin.starter.server)

  implementation(libs.spring.cloud.starter.alibaba.nacos.discovery)
  implementation(libs.spring.cloud.starter.alibaba.nacos.config)
  implementation(libs.spring.cloud.starter.alibaba.sentinel)

  implementation(libs.spring.boot.starter.actuator)
  implementation(libs.spring.boot.starter.web)
  implementation(libs.spring.boot.starter.security)
  implementation(libs.springdoc)

  implementation(libs.caffeine)
  implementation(libs.kaptcha)
  implementation(libs.sentinel.datasource.nacos)

  testImplementation(libs.bundles.junit5.ecosystem)
}
