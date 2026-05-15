package com.example.proyecto_final.ui.exercises

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class ExercisesViewModel : ViewModel() {
    val exercises = MutableLiveData(ExerciseData.list)
    val selectedExercise = MutableLiveData<Exercise?>()

    fun selectExercise(exercise: Exercise) {
        selectedExercise.value = exercise
    }
}
