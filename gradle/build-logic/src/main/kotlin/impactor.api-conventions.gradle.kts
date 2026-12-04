import tasks.GenerateApiMetadata

plugins {
    `java-library`
}

tasks {
    val metadata = tasks.maybeCreate<GenerateApiMetadata>("generateMetadata")
    processResources {
        dependsOn(metadata)
    }
}