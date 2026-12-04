plugins {
    id("impactor.base-conventions")
    id("impactor.minecraft-conventions")
}

dependencies {
    compileOnly(libs.bundles.mixins)

//    implementation(projects.api.commands)

    implementation(libs.adventure.platform.modded)
}

sourceSets {
    main {
        java.srcDirs(
            "src/accessor/java",
            "src/mixin/java"
        )

        resources.srcDirs(
            "src/accessor/resources",
            "src/mixin/resources"
        )
    }
}