package com.example.proyecto_final.data.db.dao

import androidx.lifecycle.LiveData
import androidx.room.*
import com.example.proyecto_final.data.db.entity.ExerciseHistory

@Dao
interface ExerciseHistoryDao {
    @Insert
    suspend fun insert(history: ExerciseHistory)

    @Update
    suspend fun update(history: ExerciseHistory)

    @Delete
    suspend fun delete(history: ExerciseHistory)

    @Query("SELECT * FROM exercise_history ORDER BY date DESC, time DESC")
    fun getAllHistory(): LiveData<List<ExerciseHistory>>

    @Query("SELECT * FROM exercise_history WHERE date = :date ORDER BY time DESC")
    fun getHistoryByDate(date: String): LiveData<List<ExerciseHistory>>

    @Query("SELECT * FROM exercise_history WHERE date >= :startDate AND date <= :endDate ORDER BY date DESC")
    fun getHistoryBetweenDates(startDate: String, endDate: String): LiveData<List<ExerciseHistory>>

    @Query("SELECT COUNT(*) FROM exercise_history WHERE date >= :startDate AND date <= :endDate")
    suspend fun countBetweenDates(startDate: String, endDate: String): Int

    @Query("SELECT SUM(durationSeconds) FROM exercise_history WHERE date >= :startDate AND date <= :endDate")
    suspend fun totalDurationBetweenDates(startDate: String, endDate: String): Int?

    @Query("SELECT COUNT(*) FROM exercise_history WHERE date >= :startDate AND date <= :endDate AND completed = 1")
    suspend fun countCompletedBetweenDates(startDate: String, endDate: String): Int
}
