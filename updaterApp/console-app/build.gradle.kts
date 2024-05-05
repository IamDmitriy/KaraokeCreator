plugins {
    alias(libs.plugins.kotlinJVM)
    alias(libs.plugins.kotlinSerialization)
}

group = "org.example"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

sourceSets.main {
    kotlin.srcDir("src/local/kotlin")
    resources.srcDir("src/local/res")
}

dependencies {
    testImplementation("org.jetbrains.kotlin:kotlin-test")

    implementation(project(":updaterApp:updater-module"))

    implementation(libs.coroutines.core)

    implementation(platform(libs.koin.bom))
    implementation(libs.koin.core)

    implementation(libs.kotlinSerialization)

    implementation(libs.firebase.adminSdk)

}

tasks.test {
    useJUnitPlatform()
}
kotlin {
    jvmToolchain(libs.versions.java.get().toInt())
}