package org.janice.habits.plugins

import io.ktor.server.application.Application
import io.ktor.server.application.install
import io.ktor.server.auth.Authentication
import io.ktor.server.auth.jwt.jwt
import org.janice.habits.plugins.jwt.configure

fun Application.configureAuthentication() {
    install(Authentication) {
        jwt {
            configure()
        }
    }
}