plugins {
    id("org.gradle.toolchains.foojay-resolver-convention") version "0.8.0"
}

rootProject.name = "kotlin-spring-playground"

include(
    "playground-api",
    "playground-application",
    "playground-domain",
    "playground-infrastructure"
)
