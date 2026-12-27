package org.janice.habits.helper

data class FirebaseUserInfo(
    val email: String,
    val name: String?,
    val uid: String,
    val userProfileUrl: String?
)