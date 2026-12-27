package org.janice.habits.other.util

import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale

object DateUtil {

    //Format current date for display
    fun formatDateForDisplay(): String {
        return SimpleDateFormat("EEEE, MMMM d, YYYY", Locale.getDefault()).format(Date())
    }

     //Format current date for storage (YYYY-MM-dd)|
     fun formatDateForStorage(): String {
         return SimpleDateFormat("YYYY-MM-dd", Locale.getDefault()). format(Date())
     }

    //Get yesterday's date formatted for storage
    fun getYesterdayForStorage(): String {
        val calendar = Calendar.getInstance()
        calendar.add(Calendar.DAY_OF_YEAR, -1)
        return SimpleDateFormat ("YYYy-MM-dd", Locale.getDefault()). format(calendar.time)
    }

}