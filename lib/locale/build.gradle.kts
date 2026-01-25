plugins {
  id("signal-library")
}

android {
  namespace = "org.signal.locale"

  flavorDimensions += listOf("gms")
  productFlavors {
    create("gms") {
      dimension = "gms"
      isDefault = true
    }

    create("foss") {
      dimension = "gms"
    }
  }
}

dependencies {
  implementation(project(":core:util"))

  "gmsApi"(libs.google.play.feature.delivery)
  "gmsImplementation"(libs.google.play.services.base)
  implementation(libs.kotlinx.coroutines.core)
  "gmsImplementation"(libs.kotlinx.coroutines.play.services)

  testImplementation(testLibs.assertk)
  testImplementation(testLibs.mockk)
  testImplementation(testLibs.kotlinx.coroutines.test)
}
