package org.janice.habits.plugins.jwt

import io.ktor.server.routing.*

fun RoutingContext.generateAndAppendJwt(claim: JwtClaim) {
    val token = JwtFactory.generate(claim)

    call.response.headers.append(
        io.ktor.http.HttpHeaders.Authorization, "Bearer $token"
    )

}