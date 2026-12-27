package org.janice.habits.data.repo

import com.mongodb.client.model.Filters.eq
import kotlinx.coroutines.flow.firstOrNull
import kotlinx.coroutines.flow.toList
import org.janice.habits.data.Mongo
import org.janice.habits.helper.FirebaseUserInfo
import org.janice.habits.models.User
import org.janice.habits.other.ext.insert

class UserRepo(
    val mongo: Mongo
) {

    //client -> idToken -> FirebaseUserInfo(email, name, profilePicUrl) -> User
    suspend fun login(userInfo: FirebaseUserInfo) : User {
       return mongo.users
            .find(eq(
                User::email.name, userInfo.email))
            .firstOrNull() ?: createNewUser(userInfo)
    }

    private suspend fun createNewUser(userInfo: FirebaseUserInfo): User {
//        val id = mongo.users.insertOne(
//            User.fromInfo(userInfo)
//        ).insertedId?.asObjectId()?.value
//
//        return mongo.users.find(
//            eq(User::_id.name, id)
//        ).toList().firstOrNull()
//            ?: error("User with $id doesn't exist")
        return mongo.users.insert(
            User.fromInfo(userInfo)
        )
    }
}