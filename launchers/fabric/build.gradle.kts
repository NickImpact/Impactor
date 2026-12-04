plugins {
    id("impactor.base-conventions")
    alias(libs.plugins.fabric.loom)
}

dependencies {
    sequenceOf(
        projects.api.core,
//        projects.api.commands,
        projects.api.networking,
        projects.api.storage,
        projects.api.schedulers,

        projects.modded
    ).forEach {
        api(it)
        bundle(it)
    }

    minecraft(libs.minecraft)
    mappings(loom.officialMojangMappings())

    modImplementation(libs.fabric.loader)

    modImplementation(platform(libs.fabric.bom))
    modImplementation(libs.bundles.fabric)

    modImplementation(libs.bundles.cloud.fabric)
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