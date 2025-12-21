plugins {
  id("kotlin-application-conventions")
}

dependencies {

  implementation(libs.spring.cloud.starter.gateway.server.webflux)
  implementation(libs.spring.cloud.starter.alibaba.nacos.discovery)
  implementation(libs.spring.cloud.starter.alibaba.nacos.config)
  implementation(libs.spring.cloud.starter.alibaba.sentinel)

  testImplementation(libs.bundles.junit5.ecosystem)
}
