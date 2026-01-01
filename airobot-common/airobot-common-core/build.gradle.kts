plugins {
  id("kotlin-library-conventions")
}

dependencies {
  implementation(libs.findbugs)
  implementation(libs.guava)
  implementation(libs.gson)
  implementation(libs.spring.boot.starter.validation)
  implementation(libs.spring.boot.starter.security)
  implementation(libs.spring.boot.starter.jooq)
  implementation(libs.spring.cloud.starter.openfeign)
  implementation(libs.spring.cloud.starter.loadbalancer)

  implementation(libs.validation.api)
  implementation(libs.transmittable)
  implementation(libs.poi.ooxml)
  implementation(libs.commons.io)
  implementation(libs.commons.lang3)
  implementation(libs.commons.collections4)
  implementation(libs.jjwt)
  implementation(libs.fastjson2)

  testImplementation(libs.bundles.junit5.ecosystem)
}
