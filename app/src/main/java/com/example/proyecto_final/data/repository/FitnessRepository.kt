package com.example.proyecto_final.data.repository

import android.content.Context
import com.example.proyecto_final.data.db.AppDatabase
import com.example.proyecto_final.data.db.entity.ExerciseHistory
import com.example.proyecto_final.data.db.entity.UserProfile

class FitnessRepository(context: Context) {
    private val db = AppDatabase.getInstance(context)
    private val userDao = db.userProfileDao()
    private val historyDao = db.exerciseHistoryDao()

    fun getUserProfile() = userDao.getUserProfile()
    suspend fun getUserProfileOnce() = userDao.getUserProfileOnce()
    suspend fun saveUserProfile(profile: UserProfile) = userDao.insertOrUpdate(profile)

    fun getAllHistory() = historyDao.getAllHistory()
    fun getHistoryByDate(date: String) = historyDao.getHistoryByDate(date)
    fun getHistoryBetweenDates(start: String, end: String) = historyDao.getHistoryBetweenDates(start, end)
    suspend fun insertHistory(h: ExerciseHistory) = historyDao.insert(h)
    suspend fun updateHistory(h: ExerciseHistory) = historyDao.update(h)
    suspend fun deleteHistory(h: ExerciseHistory) = historyDao.delete(h)
    suspend fun countBetweenDates(start: String, end: String) = historyDao.countBetweenDates(start, end)
    suspend fun totalDurationBetweenDates(start: String, end: String) = historyDao.totalDurationBetweenDates(start, end) ?: 0
    suspend fun countCompletedBetweenDates(start: String, end: String) = historyDao.countCompletedBetweenDates(start, end)
}
