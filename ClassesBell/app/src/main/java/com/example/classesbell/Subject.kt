package com.example.classesbell
import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "Subjects",
    foreignKeys = [
        ForeignKey(
            entity = EnitiyDays::class,
            parentColumns = ["Id"],      // must match case
            childColumns  = ["DayId"],
            onDelete      = ForeignKey.CASCADE
        )
    ],
    indices = [ Index("DayId") ]     // index on FK
)
data class Subjects(
    @PrimaryKey(autoGenerate = true) val Id: Int,
    val DayId: Int,
    val Subject: String,
    val room: String,
    val StartTime: Long,
    val endTime: Long,
    val ring: Boolean
)