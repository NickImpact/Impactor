plugins {
    id("impactor.base-conventions")
}

repositories {
    maven(url = "https://repo.lucko.me")
}

dependencies {
    api(projects.api.core)
    api(libs.adventure.api)

    // Events
    compileOnly(libs.sponge.events.annotations)
    annotationProcessor(libs.sponge.events.processor)

    // Math
    implementation(libs.sponge.math)

    // Permissions + Performance
    implementation(libs.luckperms)
    implementation(libs.spark)
}

val generatedEventSourcesDir = project.file("src/main/generated")
tasks {
    compileJava {
        options.generatedSourceOutputDirectory.set(generatedEventSourcesDir)
        options.compilerArgs.addAll(listOf(
            "-AeventGenInclusiveFolders=net/impactdev/impactor/api/platform/events",
            "-AeventGenFactory=net.impactdev.impactor.api.platform.events.PlatformEventFactory",
            "-AeventGenDebug=true"
        ))
    }
}
sourceSets {
    main {
        java.srcDir(generatedEventSourcesDir)
    }
}