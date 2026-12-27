package org.janice.habits.data

import com.mongodb.kotlin.client.coroutine.MongoClient
import com.mongodb.kotlin.client.coroutine.MongoDatabase
import org.janice.habits.models.Habit
import org.janice.habits.models.User

class Mongo {

    // Create a new client and connect to the server
    val mongoClient = MongoClient.create("mongodb://localhost:27017")
    val database: MongoDatabase = mongoClient.getDatabase("habitsDB")

    val users = database.getCollection<User>("users")
    val habits = database.getCollection<Habit>("habits")
}