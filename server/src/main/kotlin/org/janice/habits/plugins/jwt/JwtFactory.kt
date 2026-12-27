package org.janice.habits.plugins.jwt

import com.auth0.jwt.JWT
import com.auth0.jwt.algorithms.Algorithm
import com.google.gson.Gson
import java.time.Duration
import java.util.Date

object JwtFactory {

    val secret: String = "jwt-secret"

    val audience: String = "jwt-audience"

    val issuer: String = "jwt-issuer"

    val realm: String = "jwt-realm"

    fun generate(claim: JwtClaim) : String {
        return JWT.create()
            .withAudience(audience)
            .withIssuer(issuer)
            .withIssuedAt(Date())
            .withClaim("user", Gson().toJson(claim))
            .withExpiresAt(
                Date(
                    System.currentTimeMillis() + Duration.ofDays(60).toMillis()
                )
            )
            .sign(Algorithm.HMAC256(secret))
    }

}