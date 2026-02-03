package com.example.classesbell

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

import androidx.room.*
import androidx.room.TypeConverters
import java.time.LocalDate

@Database(
    entities = [EnitiyDays::class, Subjects::class],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {

    abstract fun appDao(): AppDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "study_scheduler_db"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}
