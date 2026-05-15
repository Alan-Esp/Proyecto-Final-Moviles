package com.example.proyecto_final.data.db.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "exercise_history")
data class ExerciseHistory(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val exerciseName: String,
    val durationSeconds: Int,
    val date: String,
    val time: String,
    val completed: Boolean
)
