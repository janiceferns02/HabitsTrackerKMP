package org.janice.habits.plugins

import io.ktor.http.HttpStatusCode
import io.ktor.server.application.Application
import io.ktor.server.application.install
import io.ktor.server.auth.authenticate
import io.ktor.server.plugins.statuspages.StatusPages
import io.ktor.server.response.respond
import io.ktor.server.response.respondText
import io.ktor.server.routing.get
import io.ktor.server.routing.routing
import kotlinx.coroutines.flow.toList
import org.janice.habits.data.Mongo
import org.janice.habits.plugins.jwt.JwtClaim
import org.janice.habits.plugins.jwt.generateAndAppendJwt
import org.janice.habits.sayHello
import org.janice.habits.service.auth.authRoutes

fun Application.configureRouting() {
    install(StatusPages) {
        exception<Throwable> { call, cause ->
            call.respondText(text = "500, $cause", status = HttpStatusCode.InternalServerError)
        }
    }

    routing {
        get("/") {
            call.respondText(sayHello("Ktor"))
        }

        authRoutes()

//        get("/listCollections") {
//            call.respond(Mongo().database.listCollectionNames().toList())
//        }
//        get("/login") {
//            generateAndAppendJwt(
//                JwtClaim("temp")
//            )
//            call.respond(HttpStatusCode.OK)
//        }
//        authenticate {
//            get("/secret") {
//                call.respond("Here's a secret: 27sjdhsjdh")
//            }
//        }
    }
}