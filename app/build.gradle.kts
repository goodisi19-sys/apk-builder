plugins {
    id("com.android.application")
}

android {
    namespace = "com.example.hellobuild"
    compileSdk = 34

    defaultConfig {
        applicationId = "com.example.hellobuild"
        minSdk = 24
        targetSdk = 34
        versionCode = 1
        versionName = "1.0"
    }
}
