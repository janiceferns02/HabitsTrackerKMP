package org.janice.habits.service.auth.route

import io.ktor.server.routing.*
import io.ktor.server.request.*
import io.ktor.server.response.respond
import org.janice.habits.data.Mongo
import org.janice.habits.data.repo.UserRepo
import org.janice.habits.helper.FirebaseUserAuthenticator
import org.janice.habits.plugins.jwt.JwtClaim
import org.janice.habits.plugins.jwt.generateAndAppendJwt
import org.janice.habits.service.auth.dto.LoginDto

val authenticator = FirebaseUserAuthenticator()

//Main function when the login request is made
suspend fun RoutingContext.login() {
    val idToken = call.receive<LoginDto>().idToken
    val info = authenticator.validate(idToken)
    val user = UserRepo(Mongo()).login(info)

    generateAndAppendJwt(
        JwtClaim(userId = user._id.toHexString())
    )
    call.respond(user)
}