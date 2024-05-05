plugins {
    alias(libs.plugins.jetbrainsCompose)
    alias(libs.plugins.kotlinSerialization)
    alias(libs.plugins.androidApplication)
}

android {
    compileSdk = libs.versions.android.compileSdk.get().toInt()
    namespace = "com.easyapps.updaterAndroid"

    defaultConfig {
        minSdk = libs.versions.android.minSdk.get().toInt()
        targetSdk = libs.versions.android.targetSdk.get().toInt()
        multiDexEnabled = true
        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildFeatures {
        compose = true
    }

    compileOptions {
        val javaVersion = JavaVersion.values().find {
            it.majorVersion == libs.versions.java.get()
        }!!

        sourceCompatibility = javaVersion
        targetCompatibility = javaVersion
    }

    dependencies {
        implementation(compose.ui)
        implementation(compose.runtime)
        implementation(compose.foundation)
        implementation(compose.material)
        implementation(compose.animation)
        implementation(compose.components.resources)
        implementation(compose.components.uiToolingPreview)
        implementation(compose.uiUtil)

        implementation(libs.compose.ui.tooling.preview)
        implementation(libs.androidx.activity.compose)

        // implementation(project(":updaterApp:updater-module"))
    }
}
