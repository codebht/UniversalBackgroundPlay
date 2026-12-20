plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "com.codebht.backgroundplay"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.codebht.backgroundplay"
        minSdk = 29
        targetSdk = 35
        versionCode = 1
        versionName = "1.0"
    }
}
