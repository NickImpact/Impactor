plugins {
    id("impactor.base-conventions")
    id("impactor.minecraft-conventions")
}

dependencies {
    api(projects.api.core)
    api(projects.api.platform)
    api(projects.api.schedulers)
}