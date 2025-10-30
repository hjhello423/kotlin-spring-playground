plugins {
    kotlin("jvm")
    kotlin("plugin.spring")

}

dependencies {
    implementation(project(":playground-domain"))

    implementation("org.springframework:spring-context")
    implementation("org.springframework:spring-tx")

    testImplementation(kotlin("test"))
}

kotlin { jvmToolchain(21) }
