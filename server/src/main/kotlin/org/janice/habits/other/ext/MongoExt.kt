package org.janice.habits.other.ext

import com.mongodb.client.model.Filters
import com.mongodb.kotlin.client.coroutine.MongoCollection
import kotlinx.coroutines.flow.firstOrNull
import org.bson.types.ObjectId

suspend fun <T: Any> MongoCollection<T>.findById(id: String): T? {
    return find(Filters.eq("_id", ObjectId(id))).firstOrNull()
}

suspend fun <T: Any> MongoCollection<T>.insert(
    doc: T
): T {
    val id = insertOne(doc).insertedId
        ?.asObjectId()
        ?.value
        ?.toHexString()
        ?: error("Unable to insert doc")
    return findById(id)
        ?: error("Doc inserted but not found")
}