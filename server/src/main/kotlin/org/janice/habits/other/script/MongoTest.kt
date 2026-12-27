package org.janice.habits.other.script

import com.google.gson.GsonBuilder
import com.mongodb.kotlin.client.coroutine.MongoClient
import com.mongodb.kotlin.client.coroutine.MongoDatabase
import kotlinx.coroutines.flow.toList

data class User(val id: Int, val name: String)

val mongoClient = MongoClient.create("mongodb://localhost:27017")

val database: MongoDatabase = mongoClient.getDatabase("habitsDB")

private val coll = database.getCollection<User>("users")

suspend fun main() {
    readAll()
}

private suspend fun readAll() {
    val users = coll.find().toList()
    println(users.toJson())
}

private suspend fun insert() {
    coll.insertOne(User(1, "John"))
}

private suspend fun insertMultiple() {
    coll.insertMany(
        listOf(
            User(2, "Mary"),
            User(3, "Jesus"),
            User(4, "Simon"),
            User(5, "Mathew"),
            User(6, "Joseph")
        )

    )
}

private fun Any.toJson(): String {
    return GsonBuilder().setPrettyPrinting().create().toJson(this)
}