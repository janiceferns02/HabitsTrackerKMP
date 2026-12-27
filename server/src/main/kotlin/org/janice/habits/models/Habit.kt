package org.janice.habits.models

import com.google.gson.annotations.SerializedName
import org.bson.codecs.pojo.annotations.BsonId
import org.bson.types.ObjectId
import java.io.Serial
import java.util.Date

data class Habit(
    val userId: ObjectId,

    val name: String,
    val completedDates: List<String> = emptyList(),
    val streak: Int = 0,

    val createdAt: Date = Date(),
    val updatedAt: Date = Date(),

    @BsonId @SerializedName("id")
    val _id: ObjectId = ObjectId()
)