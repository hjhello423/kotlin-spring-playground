plugins {
    kotlin("jvm")
    kotlin("plugin.jpa")

}

dependencies {
    api("jakarta.persistence:jakarta.persistence-api:3.2.0")

    implementation("org.jetbrains.kotlin:kotlin-reflect")

    testImplementation(kotlin("test"))
}

kotlin { jvmToolchain(21) }
