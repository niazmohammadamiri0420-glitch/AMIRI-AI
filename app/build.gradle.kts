plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "com.amiri.ai"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.amiri.ai"
        minSdk = 23
        targetSdk = 35
        versionCode = 1
        versionName = "0.2"
    }
}

dependencies {
    implementation("androidx.activity:activity-ktx:1.9.3")
    implementation("androidx.webkit:webkit:1.12.1")
}
