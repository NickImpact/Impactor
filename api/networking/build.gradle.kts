plugins {
    id("impactor.api-conventions")
    id("impactor.base-conventions")
}

dependencies {
    // Core
    api(projects.api.core)
    api(projects.api.schedulers)

    annotationProcessor(libs.google.auto.service)

    // Implementations
    implementation(libs.networking.jedis)
}