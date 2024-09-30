import com.android.build.gradle.internal.api.BaseVariantOutputImpl
import com.google.firebase.crashlytics.buildtools.gradle.CrashlyticsExtension
import java.io.FileInputStream
import java.util.Properties

plugins {
    alias(libs.plugins.kotlinMultiplatform)
    alias(libs.plugins.androidApplication)
    alias(libs.plugins.jetbrainsCompose)
    alias(libs.plugins.kotlinSerialization)
    alias(libs.plugins.google.services)
    alias(libs.plugins.crashlytics)
}

kotlin {
    androidTarget {
        compilations.all {
            kotlinOptions {
                jvmTarget = "11"
            }
        }
    }

    listOf(
        iosX64(),
        iosArm64(),
        iosSimulatorArm64(),
        // macosArm64() либы Firebase в общем коде не доступны для мака
    ).forEach { iosTarget ->
        iosTarget.binaries.framework {
            baseName = "ComposeApp"
            isStatic = true
        }
    }

    sourceSets {
        commonMain.dependencies {
            implementation(compose.ui)
            implementation(compose.runtime)
            implementation(compose.foundation)
            implementation(compose.material3)
            implementation(compose.animation)
            implementation(compose.components.resources)
            implementation(compose.components.uiToolingPreview)
            implementation(compose.uiUtil)  // вроде были проблемы что прилошлось отдельную версию сделать  implementation("org.jetbrains.compose.ui:ui-util:1.5.2")

            // implementation("org.jetbrains.kotlin:kotlin-stdlib-common") ? нужна вообще она

            implementation(libs.compose.navigation)
            implementation(libs.compose.viewModel)

            // Сохранение файлов
            implementation(libs.kstore)
            implementation(libs.kstore.file)

            // Работа с датой и временем
            implementation(libs.datetime)

            // Корутины
            implementation(libs.coroutines.core)

            // Работа с сетью
            implementation(libs.ktor.client.core)
            implementation(libs.ktor.client.content.negotiation)
            implementation(libs.ktor.client.serialization.kotlinx.json)
            implementation(libs.ktor.logging)
            implementation(libs.loggingNapier)

            // DI
            implementation(project.dependencies.platform(libs.koin.bom))
            implementation(libs.koin.core)
            implementation(libs.koin.test)
            implementation(libs.koin.compose)

            // Большие числа
            implementation(libs.binnum)

            // Firebase сервисы
            api(libs.firebase.crashlytics)
            api(libs.firebase.remoteConfig)
            api(libs.firebase.storage)
            api(libs.firebase.firestore)

            // Language
            implementation(libs.multiplatformSettingsNoArg)

        }

        androidMain.dependencies {
            api(libs.compose.ui.tooling.preview)
            api(libs.androidx.activity.compose)

            implementation(libs.coroutines.android)
            implementation(libs.ktor.client.android)
            implementation(libs.koin.android)

            implementation(project.dependencies.platform(libs.firebase.android.bom))
            implementation(libs.firebase.android.analytics)
            implementation(libs.firebase.android.crashlytics)

            implementation(libs.yandex.ads)

            implementation(libs.googleBilling)
            implementation(libs.googleBillingKtx)

        }

        iosMain.dependencies {
            implementation(libs.ktor.client.ios)
        }
    }
}

android {
    namespace = "com.easyapps.currencyConverter"
    compileSdk = libs.versions.android.compileSdk.get().toInt()

    sourceSets["main"].manifest.srcFile("src/androidMain/AndroidManifest.xml")
    sourceSets["main"].res.srcDirs("src/androidMain/res")
    sourceSets["main"].resources.srcDirs("src/commonMain/resources")

    defaultConfig {
        applicationId = "com.quickapplications.quickcurrency"
        minSdk = libs.versions.android.minSdk.get().toInt()
        targetSdk = libs.versions.android.targetSdk.get().toInt()
        versionCode = 1
        versionName = "1.0"
    }
    packaging {
        resources {
            excludes += "/META-INF/{AL2.0,LGPL2.1}"
        }
    }
    buildFeatures {
        buildConfig = true
        compose = true
    }

    composeOptions {
        kotlinCompilerExtensionVersion = libs.versions.compose.compiler.get()
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }

    signingConfigs {
        val keystorePropertiesFile = rootProject.file("keystore.properties")
        val keystoreProperties = Properties()
        keystoreProperties.load(FileInputStream(keystorePropertiesFile))
        create("release") {
            storeFile = file("QuickAppsKeystore.jks")
            storePassword = keystoreProperties["storePassword"]?.toString()
            keyAlias = keystoreProperties["keyAlias"]?.toString()
            keyPassword = keystoreProperties["keyPassword"]?.toString()
        }
    }

    val modeDimensionName = "mode"
    flavorDimensions += listOf(modeDimensionName)
    productFlavors {
        create("prod") {
            dimension = modeDimensionName
            buildConfigField("Boolean", "IS_DEV", "false")
        }
        create("dev") {
            dimension = modeDimensionName
            applicationIdSuffix = ".dev"
            buildConfigField("Boolean", "IS_DEV", "true")
        }
    }

    buildTypes {
        release {
            isDebuggable = false
            isMinifyEnabled = true
            isShrinkResources = true

            configure<CrashlyticsExtension> {
                mappingFileUploadEnabled = true
            }

            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )

            signingConfig = signingConfigs.getByName("release")
        }
    }
    applicationVariants.all variant@{
        outputs.all output@{
            if (this@output is BaseVariantOutputImpl) {
                val buildTypePart = if (
                    this@variant.baseName.contains(
                        other = "debug",
                        ignoreCase = true
                    )
                ) {
                    "_debug"
                } else {
                    "_release"
                }

                val flavourPart = if (this@variant.baseName.contains(
                        other = "dev",
                        ignoreCase = true
                    )
                ) {
                    "_dev"
                } else {
                    "_prod"
                }

                this.outputFileName =
                    "QuickCurrency_${this@variant.versionName}_${this@variant.versionCode}$flavourPart$buildTypePart.apk"
            }
        }
    }


    dependencies {
        debugImplementation(libs.compose.ui.tooling)
    }
}
dependencies {
    implementation(libs.androidx.lifecycle.process)
}

