package com.example.proyecto_final.data.db

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.proyecto_final.data.db.dao.ExerciseHistoryDao
import com.example.proyecto_final.data.db.dao.UserProfileDao
import com.example.proyecto_final.data.db.entity.ExerciseHistory
import com.example.proyecto_final.data.db.entity.UserProfile

@Database(entities = [UserProfile::class, ExerciseHistory::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {
    abstract fun userProfileDao(): UserProfileDao
    abstract fun exerciseHistoryDao(): ExerciseHistoryDao

    companion object {
        @Volatile private var INSTANCE: AppDatabase? = null

        fun getInstance(context: Context): AppDatabase =
            INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "fitness_db"
                ).build().also { INSTANCE = it }
            }
    }
}
