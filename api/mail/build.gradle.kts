plugins {
    id("impactor.base-conventions")
}

dependencies {
    // Impactor
    api(projects.api.core)
    implementation(projects.api.platform)

    // Event
    compileOnly(libs.sponge.events.annotations)
    annotationProcessor(libs.sponge.events.processor)
}

val generated: File = project.file("src/main/generated")
tasks {
    compileJava {
        options.generatedSourceOutputDirectory.set(generated)
        options.compilerArgs.addAll(listOf(
            "-AeventGenInclusiveFolders=net/impactdev/impactor/api/mail/events",
            "-AeventGenFactory=net.impactdev.impactor.api.mail.events.MailEventFactory",
            "-AeventGenDebug=true"
        ))
    }
}
sourceSets {
    main {
        java.srcDir(generated)
    }
}