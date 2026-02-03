package com.example.classesbell
import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "Days",
    indices = [ Index("Id") ]
)
data class EnitiyDays(
    @PrimaryKey val Id: Int,
    val Date: String,
    val dayName: String
)
