plugins {
    id ("impactor.base-conventions")
}

dependencies {
    implementation(projects.api.dependencies)
    implementation(projects.launchers.hytale)

    compileOnly(files(file("E:\\Games\\Hytale\\install\\release\\package\\game\\latest\\Server\\HytaleServer.jar")))
}