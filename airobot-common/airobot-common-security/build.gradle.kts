plugins {
  id("kotlin-library-conventions")
}

dependencies {
  api(project(":airobot-api:airobot-api-system"))
  api(project(":airobot-common:airobot-common-redis"))

  implementation(libs.findbugs)
  implementation(libs.guava)
  implementation(libs.gson)

  implementation(libs.spring.boot.starter.validation)
  implementation(libs.spring.boot.starter.data.redis)
  implementation(libs.spring.boot.starter.web)
  implementation(libs.spring.boot.starter.aspectj)
  implementation(libs.spring.boot.starter.jooq)
  implementation(libs.spring.boot.autoconfigure)

  implementation(libs.spring.cloud.starter.openfeign)
  implementation(libs.spring.cloud.starter.loadbalancer)

  implementation(libs.transmittable)
  implementation(libs.poi.ooxml)
  implementation(libs.commons.io)
  implementation(libs.commons.lang3)
  implementation(libs.commons.collections4)
  implementation(libs.jjwt)

  testImplementation(libs.bundles.junit5.ecosystem)
}
