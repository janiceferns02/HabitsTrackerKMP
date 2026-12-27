package org.janice.habits.data.repo

import com.mongodb.client.model.Filters.eq
import com.mongodb.client.model.Updates
import kotlinx.coroutines.flow.firstOrNull
import kotlinx.coroutines.flow.toList
import org.bson.types.ObjectId
import org.janice.habits.data.Mongo
import org.janice.habits.models.Habit
import org.janice.habits.other.ext.findById
import org.janice.habits.other.ext.insert
import org.janice.habits.other.util.DateUtil
import java.util.Date

class HabitRepo(
    val  mongo: Mongo
) {
    suspend fun getAllHabits(userId: String): List<Habit> {
        return mongo.habits.find(
            eq(Habit::userId.name, ObjectId(userId))
        ).toList()
    }

    suspend fun getHabit(id: String): Habit {
//        return mongo.habits.find(
//            eq(Habit::_id.name, ObjectId(id))
//        ).toList().firstOrNull()
//            ?: error("Habit with $id not found")
        return mongo.habits.findById(id)
            ?: error("Habit with id $id not found")
    }

    suspend fun createHabit(userId: String, habit: String) : Habit {
        val habit = Habit(userId = ObjectId(userId), name = habit)
        return mongo.habits.insert(habit)
    }

    suspend fun updateHabit(habit: Habit): Habit {
        val filter = eq(Habit::_id.name, habit._id)

        val updates = Updates.combine(
            Updates.set(Habit::name.name, habit.name),
            Updates.set(Habit::streak.name, habit.streak),
            Updates.set(Habit::completedDates.name, habit.completedDates),
            Updates.set(Habit::updatedAt.name, Date())
        )

        mongo.habits.updateOne(filter, updates)

        return habit
    }

    suspend fun deleteHabit(id: String) {
        val result = mongo.habits.deleteOne(
            eq(Habit::_id.name, ObjectId(id))
        )
        if(result.deletedCount == 0L) error("Habit with id $id could not be deleted")
    }

    suspend fun toggleHabitCompletion(id: String): Habit? {
        val habit = getHabit(id)
        val today = DateUtil.formatDateForStorage()
        val isCompletedToday = habit.completedDates.contains(today)

        return if (isCompletedToday) {
            // Remove today's completion and decrease streak if needed
            val newCompletedDates = habit.completedDates.filter { it != today }
            val newStreak = maxOf( 0, habit.streak - 1)

            updateHabit(
                habit.copy(
                    completedDates = newCompletedDates,
                    streak = newStreak
                )
            )

        } else {
            // Add today's completion and increase streak if appropriate
            val newCompletedDates = habit.completedDates + today
            // Check if yesterday was completed to determine streak logic

            val yesterday = DateUtil.getYesterdayForStorage()
            val isYesterdayCompleted = habit.completedDates.contains(yesterday)
            val newStreak = if (isYesterdayCompleted || habit.streak == 0) habit.streak + 1 else habit.streak
            updateHabit(
                habit.copy(
                    completedDates = newCompletedDates,
                    streak = newStreak
                )
            )
        }
    }

}