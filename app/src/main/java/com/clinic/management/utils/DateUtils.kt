package com.clinic.management.utils

import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

object DateUtils {
    private const val DATE_FORMAT = "yyyy-MM-dd"
    private const val TIME_FORMAT = "HH:mm"
    private const val DISPLAY_DATE_FORMAT = "MMM dd, yyyy"

    fun getCurrentDate(): String {
        val sdf = SimpleDateFormat(DATE_FORMAT, Locale.getDefault())
        return sdf.format(Date())
    }

    fun getCurrentTime(): String {
        val sdf = SimpleDateFormat(TIME_FORMAT, Locale.getDefault())
        return sdf.format(Date())
    }

    fun formatDate(dateString: String): String {
        return try {
            val sdf = SimpleDateFormat(DATE_FORMAT, Locale.getDefault())
            val date = sdf.parse(dateString) ?: return dateString
            val displaySdf = SimpleDateFormat(DISPLAY_DATE_FORMAT, Locale.getDefault())
            displaySdf.format(date)
        } catch (e: Exception) {
            dateString
        }
    }

    fun isValidDate(dateString: String): Boolean {
        return try {
            val sdf = SimpleDateFormat(DATE_FORMAT, Locale.getDefault())
            sdf.parse(dateString)
            true
        } catch (e: Exception) {
            false
        }
    }
}