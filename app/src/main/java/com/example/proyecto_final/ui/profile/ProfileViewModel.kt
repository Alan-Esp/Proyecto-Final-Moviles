package com.example.proyecto_final.ui.profile

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.proyecto_final.data.db.entity.UserProfile
import com.example.proyecto_final.data.repository.FitnessRepository
import kotlinx.coroutines.launch

class ProfileViewModel(app: Application) : AndroidViewModel(app) {
    private val repo = FitnessRepository(app)
    val userProfile = repo.getUserProfile()

    fun saveProfile(gender: String, weight: Float, height: Float, bodyFat: Float) {
        viewModelScope.launch {
            repo.saveUserProfile(UserProfile(gender = gender, weight = weight, height = height, bodyFatPercentage = bodyFat))
        }
    }

    fun classify(gender: String, bodyFat: Float): FitnessClassification {
        return if (gender == "Masculino") {
            when {
                bodyFat < 6 -> FitnessClassification.BAJO_EN_GRASA
                bodyFat <= 17 -> FitnessClassification.SALUDABLE
                bodyFat <= 24 -> FitnessClassification.SOBREPESO
                else -> FitnessClassification.OBESIDAD
            }
        } else {
            when {
                bodyFat < 14 -> FitnessClassification.BAJO_EN_GRASA
                bodyFat <= 24 -> FitnessClassification.SALUDABLE
                bodyFat <= 31 -> FitnessClassification.SOBREPESO
                else -> FitnessClassification.OBESIDAD
            }
        }
    }
}

enum class FitnessClassification(val label: String, val description: String, val colorRes: Int) {
    BAJO_EN_GRASA("Bajo en grasa", "Tu porcentaje de grasa es muy bajo. Considera aumentar masa muscular.", android.R.color.holo_blue_light),
    SALUDABLE("Saludable", "Excelente condición física. ¡Sigue así!", android.R.color.holo_green_light),
    SOBREPESO("Sobrepeso", "Tu índice de grasa es elevado. Se recomienda más actividad física.", android.R.color.holo_orange_light),
    OBESIDAD("Obesidad", "Tu índice de grasa es muy alto. Consulta a un profesional de salud.", android.R.color.holo_red_light)
}
