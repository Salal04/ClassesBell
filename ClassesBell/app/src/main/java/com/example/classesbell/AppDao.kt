
package com.example.classesbell

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update


import androidx.room.*

@Dao
interface AppDao {

    // ------------------- Days -------------------
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertDay(day: EnitiyDays): Long

    @Query("SELECT * FROM Days ORDER BY Date DESC")
    fun getAllDays(): List<EnitiyDays>


    @Query("SELECT * FROM Days WHERE Id = :dayId")
    fun getDayById(dayId: Int):EnitiyDays

    @Delete
    suspend fun deleteDay(day: EnitiyDays)


    // ------------------- Subjects -------------------
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertSubject(subject: Subjects): Long


    @Query("SELECT * FROM subjects WHERE startTime > :currentTime ORDER BY startTime ASC")
    fun getUpcomingSubjects(currentTime: Long): List<Subjects>

    @Query("SELECT * FROM Subjects WHERE DayId = :dayId ORDER BY StartTime DESC")
    fun getSubjectsForDay(dayId: Int): List<Subjects>


    @Query("SELECT * FROM Subjects ORDER BY StartTime DESC LIMIT 5")
    fun getTopTwoSubect(): List<Subjects>

    @Query("SELECT * FROM Subjects")
    fun getAllSubject(): List<Subjects>

    @Update
    suspend fun updateSubject(subject: Subjects)

    @Delete
    suspend fun deleteSubject(subject: Subjects)
}
