package com.example.proyecto_final.ui.home

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import com.example.proyecto_final.data.repository.FitnessRepository
import java.text.SimpleDateFormat
import java.util.*

class HomeViewModel(app: Application) : AndroidViewModel(app) {
    private val repo = FitnessRepository(app)
    val userProfile = repo.getUserProfile()
    val todayHistory = repo.getHistoryByDate(
        SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(Date())
    )
}
