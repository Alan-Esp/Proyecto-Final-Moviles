package com.example.proyecto_final.ui.timer

import android.app.Application
import android.os.CountDownTimer
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewModelScope
import com.example.proyecto_final.data.db.entity.ExerciseHistory
import com.example.proyecto_final.data.repository.FitnessRepository
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.*

class TimerViewModel(app: Application) : AndroidViewModel(app) {
    private val repo = FitnessRepository(app)

    val timeLeftSeconds = MutableLiveData<Int>()
    val timerState = MutableLiveData(TimerState.STOPPED)
    val exerciseSaved = MutableLiveData(false)

    private var totalSeconds = 0
    private var remainingSeconds = 0
    private var countDownTimer: CountDownTimer? = null
    private var exerciseName = ""

    fun setup(name: String, durationSeconds: Int) {
        exerciseName = name
        totalSeconds = durationSeconds
        remainingSeconds = durationSeconds
        timeLeftSeconds.value = durationSeconds
        timerState.value = TimerState.STOPPED
        exerciseSaved.value = false
    }

    fun start() {
        if (timerState.value == TimerState.RUNNING) return
        timerState.value = TimerState.RUNNING
        countDownTimer = object : CountDownTimer(remainingSeconds * 1000L, 1000L) {
            override fun onTick(millisUntilFinished: Long) {
                remainingSeconds = (millisUntilFinished / 1000).toInt()
                timeLeftSeconds.value = remainingSeconds
            }
            override fun onFinish() {
                remainingSeconds = 0
                timeLeftSeconds.value = 0
                timerState.value = TimerState.FINISHED
                saveHistory(completed = true)
            }
        }.start()
    }

    fun pause() {
        countDownTimer?.cancel()
        timerState.value = TimerState.PAUSED
    }

    fun stop() {
        countDownTimer?.cancel()
        val elapsed = totalSeconds - remainingSeconds
        timerState.value = TimerState.STOPPED
        if (elapsed > 0) saveHistory(completed = false)
        remainingSeconds = totalSeconds
        timeLeftSeconds.value = totalSeconds
    }

    private fun saveHistory(completed: Boolean) {
        val elapsed = totalSeconds - remainingSeconds
        val now = Date()
        val dateStr = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(now)
        val timeStr = SimpleDateFormat("HH:mm:ss", Locale.getDefault()).format(now)
        viewModelScope.launch {
            repo.insertHistory(
                ExerciseHistory(
                    exerciseName = exerciseName,
                    durationSeconds = elapsed,
                    date = dateStr,
                    time = timeStr,
                    completed = completed
                )
            )
            exerciseSaved.postValue(true)
        }
    }

    override fun onCleared() {
        super.onCleared()
        countDownTimer?.cancel()
    }
}

enum class TimerState { STOPPED, RUNNING, PAUSED, FINISHED }
