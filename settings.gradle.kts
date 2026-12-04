import java.nio.file.Files

enableFeaturePreview("TYPESAFE_PROJECT_ACCESSORS")
pluginManagement {
    repositories {
        mavenCentral()
        gradlePluginPortal()
        maven("https://repo.spongepowered.org/repository/maven-public/")
        maven("https://repo.spongepowered.org/repository/maven-releases/")
        maven("https://repo.spongepowered.org/repository/maven-snapshots")
        maven("https://maven.fabricmc.net/")
        maven("https://maven.architectury.dev/")
        maven("https://maven.minecraftforge.net/")
        maven("https://repo.papermc.io/repository/maven-public/")
    }

    includeBuild("gradle/build-logic")
}

rootProject.name = "Impactor"

// Bootstrapper
include("bootstrap")

// API Components
include("api:core")
include("api:commands")
include("api:config")
include("api:economy")
include("api:mail")
include("api:networking")
include("api:placeholders")
include("api:platform")
include("api:schedulers")
include("api:storage")

// Minecraft API Components
include("api:minecraft:scoreboards")

// Core Logic
include("common")

//include("minecraft")
//include("modded")

// Launching
//include("launchers:fabric")
//include("launchers:hytale")
//include("launchers:hytale:bootstrapper")

fun setupProject(project: String) {
    include(project)
    val options = listOf("fabric", "forge", "paper", "velocity")

    options.forEach {
        val path = project(":$project").projectDir.toPath().resolve("launchers").resolve(it)
        if (Files.exists(path)) {
            include("$project:launchers:$it")
        }
    }
}
