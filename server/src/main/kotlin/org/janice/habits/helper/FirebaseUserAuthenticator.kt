package org.janice.habits.helper

import com.google.auth.oauth2.GoogleCredentials
import com.google.firebase.FirebaseApp
import com.google.firebase.FirebaseOptions
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseToken
import org.janice.habits.other.util.getResource

data class FirebaseUserInfo(
    val email: String,
    val name: String?,
    val uid: String,
    val userProfileUrl: String?
) {
    companion object {
        fun fromFirebaseToken(token: FirebaseToken): FirebaseUserInfo {
            return with(token) {
                FirebaseUserInfo(
                    email = email,
                    name = name,
                    uid = uid,
                    userProfileUrl = picture
                )
            }
        }
    }
}

class FirebaseUserAuthenticator {
    init {
        val credentials = GoogleCredentials.fromStream(
            getResource("secrets/habitstracker-firebase-svc-ac.json")
        )
        val options = FirebaseOptions
            .builder()
            .setCredentials(credentials)
            .build()

        FirebaseApp.initializeApp(options)
    }

    fun validate(token: String): FirebaseUserInfo {
        val cred = FirebaseAuth.getInstance().verifyIdToken(token)
        return FirebaseUserInfo.fromFirebaseToken(cred)
    }
}
