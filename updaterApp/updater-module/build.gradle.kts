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

    implementation(libs.ktor.client.core)
    implementation(libs.ktor.client.engine.cio)
    implementation(libs.ktor.client.content.negotiation)
    implementation(libs.ktor.client.serialization.kotlinx.json)
    implementation(libs.ktor.logging)

    implementation(platform(libs.koin.bom))
    implementation(libs.koin.core)

    implementation(libs.datetime)

}

tasks.test {
    useJUnitPlatform()
}
kotlin {
    jvmToolchain(libs.versions.java.get().toInt())
}