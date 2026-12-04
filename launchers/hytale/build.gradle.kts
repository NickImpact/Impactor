plugins {
    id ("impactor.base-conventions")
}

dependencies {
//    implementation("com.hypixel.hytale:server:xxx")

    implementation(projects.api.dependencies)
    implementation(projects.common)
    compileOnly(files(file("E:\\Games\\Hytale\\install\\release\\package\\game\\latest\\Server\\HytaleServer.jar")))
}