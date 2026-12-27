package org.janice.habits.plugins.jwt

import com.auth0.jwt.JWT
import com.auth0.jwt.algorithms.Algorithm
import com.google.gson.Gson
import io.ktor.http.HttpStatusCode
import io.ktor.server.auth.jwt.JWTAuthenticationProvider
import io.ktor.server.auth.jwt.JWTPrincipal
import io.ktor.server.response.respond

fun JWTAuthenticationProvider.Config.configure() {
    realm = JwtFactory.realm

    verifier(
        JWT.require(Algorithm.HMAC256(JwtFactory.secret))
        .withAudience(JwtFactory.audience)
            .withIssuer(JwtFactory.issuer)
            .build()
    )

    validate { credential ->
        val claimStr = credential.payload.getClaim("user").asString()
            ?: return@validate null
        val claim = Gson().fromJson(claimStr, JwtClaim::class.java)
        assert(claim.userId.isNotBlank())
        JWTPrincipal(credential.payload)
    }
    
    challenge { _, _ ->
        call.respond(HttpStatusCode.Unauthorized, "Missing / Invalid Token")
    }
}