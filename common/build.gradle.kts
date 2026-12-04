plugins {
    id ("impactor.base-conventions")
}

dependencies {
    // Impactor
    api(projects.api.core)
    api(projects.api.platform)

    api(projects.api.commands)
    api(projects.api.config)
    api(projects.api.economy)
    api(projects.api.networking)
    api(projects.api.schedulers)
    api(projects.api.storage)
//    api(projects.api.text)

    // Integration
    implementation(libs.luckperms)
    implementation(libs.spark)

    // Cloud
    implementation(libs.bundles.cloud.base)

    // Google
    annotationProcessor(libs.google.auto.service)



    // Utility
    implementation(libs.okhttp)
    implementation(libs.apache.commons.lang3)
}