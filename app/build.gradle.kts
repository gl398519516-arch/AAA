plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}
android {
    namespace = "com.example.localphrasecounter"
    compileSdk = 35
    defaultConfig {
        applicationId = "com.example.localphrasecounter"
        minSdk = 26
        targetSdk = 35
        versionCode = 1
        versionName = "1.0"
    }
}
dependencies {
    implementation("com.alphacephei:vosk-android:0.3.47")
}
