package com.example.classesbell

import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale

class TimeBusinessLogic {

    companion object {

        /**
         * Parses a time string like "2:30 PM" to a Pair of hour (24h) and minute.
         */
        fun parseHourMinute(timeStr: String): Pair<Int, Int>? {
            return try {
                val fmt = SimpleDateFormat("h:mm a", Locale.getDefault())
                val date = fmt.parse(timeStr)
                val calendar = Calendar.getInstance()
                calendar.time = date!!
                Pair(calendar.get(Calendar.HOUR_OF_DAY), calendar.get(Calendar.MINUTE))
            } catch (e: Exception) {
                null
            }
        }

        /**
         * Given a dayId (1=Monday, 7=Sunday), returns the next calendar date (year, month, day)
         * for that weekday starting from today.
         */
        fun getNextDateForDay(dayId: Int): Triple<Int, Int, Int> {
            val today = Calendar.getInstance()
            val targetDay = (dayId % 7) + 1  // To map 1..7 correctly for Calendar (Sun=1)

            while (today.get(Calendar.DAY_OF_WEEK) != targetDay) {
                today.add(Calendar.DAY_OF_YEAR, 1)
            }
            return Triple(
                today.get(Calendar.YEAR),
                today.get(Calendar.MONTH),  // zero-based
                today.get(Calendar.DAY_OF_MONTH)
            )
        }

        /**
         * Combine date + time string ("2:30 PM") to timestamp millis
         */
        fun getScheduleMillis(year: Int, month: Int, day: Int, timeStr: String): Long? {
            val hm = parseHourMinute(timeStr) ?: return null

            val calendar = Calendar.getInstance().apply {
                set(Calendar.YEAR, year)
                set(Calendar.MONTH, month)
                set(Calendar.DAY_OF_MONTH, day)
                set(Calendar.HOUR_OF_DAY, hm.first)
                set(Calendar.MINUTE, hm.second)
                set(Calendar.SECOND, 0)
                set(Calendar.MILLISECOND, 0)
            }
            return calendar.timeInMillis
        }

        /**
         * Validate that end time is after start time
         * Both times are millis from the same day
         */
        fun validateStartEndTime(startMillis: Long, endMillis: Long): Boolean {
            return endMillis > startMillis
        }

        /**
         * Format time millis to readable string like "2:30 PM"
         */
        fun formatTimeMillis(timeMillis: Long): String {
            val fmt = SimpleDateFormat("h:mm a", Locale.getDefault())
            return fmt.format(timeMillis)
        }

    }
}
