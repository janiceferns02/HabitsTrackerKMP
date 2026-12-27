plugins {
    alias(libs.plugins.kotlinJvm)
    alias(libs.plugins.ktor)
}

group = "org.janice.habits"
version = "1.0.0"
application {
    mainClass = "org.janice.habits.ApplicationKt"
}

dependencies {
    api(project(":core"))
    implementation(libs.logback)
    implementation(libs.ktor.serverCore)
    implementation(libs.ktor.serverNetty)
    testImplementation(libs.ktor.serverTestHost)
    testImplementation(libs.kotlin.testJunit)

    implementation("io.ktor:ktor-server-auth-jvm")
    implementation("io.ktor:ktor-server-auth-jwt-jvm")

    //To read secret from .env file
    implementation("io.github.cdimascio:dotenv-kotlin:6.4.1")

    implementation("com.google.firebase:firebase-admin:9.4.3")

    // Content Negotiation
    implementation(libs.ktor.server.content.negotiation)
    implementation(libs.ktor.serialization.gson)
    implementation(libs.gson)
    // Status Pages
    implementation(libs.ktor.server.status.pages)

    // Import the MongoDB BOM
    implementation(platform("org.mongodb:mongodb-driver-bom:5.17.0"))

    // Add desired driver dependencies without version numbers
    implementation("org.mongodb:mongodb-driver-kotlin-coroutine") // Example: Kotlin Coroutine driver
    implementation("org.mongodb:bson-kotlinx")                    // Example: Kotlinx serialization
}
