plugins {
    id("impactor.base-conventions")
}

dependencies {
    api(projects.api.core)
    api(projects.api.platform)

    api(libs.bundles.cloud.base)
}