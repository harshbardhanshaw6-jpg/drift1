plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "com.slide.wallpaper"
    compileSdk = 35
    defaultConfig {
        applicationId = "com.slide.wallpaper"
        minSdk = 26
        targetSdk = 35
        versionCode = 2
        versionName = "0.2.0"
    }
}

dependencies {
    implementation("com.google.android.filament:filament-android:1.82.0")
    implementation("com.google.android.filament:gltfio-android:1.82.0")
    implementation("com.google.android.filament:filament-utils-android:1.82.0")
}
