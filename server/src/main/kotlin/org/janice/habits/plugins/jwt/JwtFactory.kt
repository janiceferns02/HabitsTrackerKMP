package org.janice.habits.plugins.jwt

import com.auth0.jwt.JWT
import com.auth0.jwt.algorithms.Algorithm
import com.google.gson.Gson
import io.github.cdimascio.dotenv.dotenv
import java.time.Duration
import java.util.Date

object JwtFactory {

    val secret: String = dotenv().get("jwt-secret")

    val audience: String = "https://habits-tracker.com"

    val issuer: String = "https://habits-tracker.com"

    val realm: String = "HabitsTrackerAPI"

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