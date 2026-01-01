plugins {
  id("kotlin-application-conventions")
}

dependencies {
  api(project(":airobot-common:airobot-common-core"))

  implementation(libs.spring.boot.starter.data.redis)

  implementation(libs.fastjson2)

  testImplementation(libs.bundles.junit5.ecosystem)
}
