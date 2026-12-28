plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}
android {
    namespace = "com.thomson.wifimouse.phone"
    compileSdk = 35
    defaultConfig { applicationId = "com.thomson.wifimouse.phone"; minSdk = 23; targetSdk = 28; versionCode = 1; versionName = "0.1.0" }
}
