package org.janice.habits.models

import com.google.gson.annotations.SerializedName
import org.bson.codecs.pojo.annotations.BsonId
import org.bson.types.ObjectId
import org.janice.habits.helper.FirebaseUserInfo
import java.util.Date

data class User(
    val name: String?,

    val email: String,

    val profilePicUrl: String?,

    val firebaseUid: String,

    val createdAt: Date = Date(),
    val updatedAt: Date = Date(),

    @BsonId @SerializedName("id")
    val _id: ObjectId = ObjectId()
) {
    companion object {
        fun fromInfo(info: FirebaseUserInfo): User {
            return with(info) {
                User(
                    name = name,
                    email = email,
                    profilePicUrl = userProfileUrl,
                    firebaseUid = uid
                )
            }
        }
    }
}