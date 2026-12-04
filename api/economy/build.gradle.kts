plugins {
    id("impactor.api-conventions")
    id("impactor.base-conventions")
}

dependencies {
    // Impactor
    api(projects.api.core)
    api(projects.api.commands)
    api(projects.api.config)
    api(projects.api.networking)
    api(projects.api.platform)
    api(projects.api.storage)

    // Adventure
    api(libs.adventure.api)
    api(libs.adventure.key)
    api(libs.adventure.minimessage)

    // Events
    implementation(libs.sponge.events.annotations)
    annotationProcessor(libs.sponge.events.processor)

    // JUnit
    testImplementation(libs.junit.api)
    testRuntimeOnly(libs.junit.engine)
    testImplementation(libs.slf4j.api)
    testRuntimeOnly(libs.slf4j.simple)
    testImplementation(testFixtures(projects.bootstrap))
}

val generated: File = project.file("src/main/generated")
tasks {
    compileJava {
        options.generatedSourceOutputDirectory.set(generated)
        options.compilerArgs.addAll(listOf(
            "-AeventGenInclusiveFolders=net/impactdev/impactor/api/economy/events",
            "-AeventGenFactory=net.impactdev.impactor.api.economy.events.EconomyEventFactory",
            "-AeventGenDebug=true"
        ))
    }
}
sourceSets {
    main {
        java.srcDir(generated)
    }
}