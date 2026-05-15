package com.example.proyecto_final.ui.reports

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewModelScope
import com.example.proyecto_final.data.repository.FitnessRepository
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.*

class ReportsViewModel(app: Application) : AndroidViewModel(app) {
    private val repo = FitnessRepository(app)
    private val fmt = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())

    val todayHistory = MutableLiveData<List<com.example.proyecto_final.data.db.entity.ExerciseHistory>>()
    val weekStats = MutableLiveData<WeekStats>()
    val monthStats = MutableLiveData<MonthStats>()

    init { loadAll() }

    private fun loadAll() {
        val today = fmt.format(Date())
        repo.getHistoryByDate(today).observeForever { todayHistory.value = it }

        val cal = Calendar.getInstance()
        val endOfWeek = fmt.format(cal.time)
        cal.add(Calendar.DAY_OF_YEAR, -6)
        val startOfWeek = fmt.format(cal.time)

        val calM = Calendar.getInstance()
        val endOfMonth = fmt.format(calM.time)
        calM.set(Calendar.DAY_OF_MONTH, 1)
        val startOfMonth = fmt.format(calM.time)

        repo.getHistoryBetweenDates(startOfWeek, endOfWeek).observeForever { list ->
            val total = list.size
            val totalSecs = list.sumOf { it.durationSeconds }
            val completed = list.count { it.completed }
            val pct = if (total > 0) (completed * 100 / total) else 0
            weekStats.value = WeekStats(total, totalSecs, pct)
        }

        repo.getHistoryBetweenDates(startOfMonth, endOfMonth).observeForever { list ->
            val total = list.size
            val totalSecs = list.sumOf { it.durationSeconds }
            val completed = list.count { it.completed }
            val byExercise = list.groupBy { it.exerciseName }
                .mapValues { it.value.size }
            monthStats.value = MonthStats(total, totalSecs, completed, byExercise)
        }
    }

    fun updateCompleted(history: com.example.proyecto_final.data.db.entity.ExerciseHistory, completed: Boolean) {
        viewModelScope.launch {
            repo.updateHistory(history.copy(completed = completed))
        }
    }
}

data class WeekStats(val total: Int, val totalSeconds: Int, val completedPercent: Int)
data class MonthStats(val total: Int, val totalSeconds: Int, val completed: Int, val byExercise: Map<String, Int>)
