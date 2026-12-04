plugins {
    id ("impactor.base-conventions")
}

dependencies {
    api(projects.api.core)
    api(projects.api.platform)

    // Adventure
    api(libs.adventure.minimessage)
    api(libs.adventure.serializers.legacy)
    api(libs.adventure.serializers.gson)
}