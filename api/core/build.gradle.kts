import extensions.moduleVersion

plugins {
    id("impactor.api-conventions")
    id("impactor.base-conventions")
}

version = moduleVersion()

dependencies {
    // Bootstrapping
    api(projects.bootstrap)

    // Adventure / Kyori
    api(libs.adventure.api)
    api(libs.adventure.key)

    // Google
    api(libs.google.gson)
    api(libs.google.guava)
    api(libs.google.guice)
    api(libs.google.auto.service)
    annotationProcessor(libs.google.auto.service)

    // Caffeine
    api(libs.caffeine.core)

    // Utility
    implementation(libs.apache.commons.lang3)

    // JUnit Testing
    testImplementation(libs.bundles.log4j)
    testImplementation(libs.junit.api)
    testRuntimeOnly(libs.junit.engine)
}