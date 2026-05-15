package com.example.proyecto_final.data.db.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "user_profile")
data class UserProfile(
    @PrimaryKey val id: Int = 1,
    val gender: String,
    val weight: Float,
    val height: Float,
    val bodyFatPercentage: Float
)
