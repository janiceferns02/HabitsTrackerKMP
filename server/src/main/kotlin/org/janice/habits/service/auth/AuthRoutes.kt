package org.janice.habits.service.auth

import io.ktor.server.routing.Routing
import io.ktor.server.routing.post
import org.janice.habits.service.auth.route.login

fun Routing.authRoutes() {
    post("/login") {
        login()
    }
}