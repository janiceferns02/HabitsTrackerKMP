package org.janice.habits

import io.ktor.server.application.*
import io.ktor.server.engine.*
import io.ktor.server.netty.*
import io.ktor.server.response.*
import io.ktor.server.routing.*
import org.janice.habits.plugins.configureAuthentication
import org.janice.habits.plugins.configureRouting
import org.janice.habits.plugins.configureSerialization

fun main() {
    embeddedServer(Netty, port = 8080, host = "0.0.0.0", module = Application::module)
        .start(wait = true)
}

fun Application.module() {
    configureAuthentication()
    configureRouting()
    configureSerialization()
}
