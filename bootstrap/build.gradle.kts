plugins {
    id ("impactor.base-conventions")
    `java-test-fixtures`
}

dependencies {
    // Google
    api(libs.google.gson)
    api(libs.google.guava)

    // Adventure
    api(libs.adventure.key)

    // Logging
    api(libs.slf4j.api)
}