package com.example.proyecto_final.ui.reports

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.proyecto_final.databinding.FragmentReportsBinding

class ReportsFragment : Fragment() {
    private var _binding: FragmentReportsBinding? = null
    private val binding get() = _binding!!
    private val viewModel: ReportsViewModel by viewModels()

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentReportsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        val adapter = HistoryAdapter { history, checked ->
            viewModel.updateCompleted(history, checked)
        }
        binding.recyclerHistory.layoutManager = LinearLayoutManager(requireContext())
        binding.recyclerHistory.adapter = adapter

        viewModel.todayHistory.observe(viewLifecycleOwner) { list ->
            adapter.submitList(list)
            binding.tvTodayCount.text = "Ejercicios hoy: ${list.size}"
            binding.tvTodayCompleted.text = "Completados: ${list.count { it.completed }}"
            val totalSecs = list.sumOf { it.durationSeconds }
            binding.tvTodayDuration.text = "Tiempo total: ${formatDuration(totalSecs)}"
        }

        viewModel.weekStats.observe(viewLifecycleOwner) { stats ->
            binding.tvWeekTotal.text = "Total ejercicios: ${stats.total}"
            binding.tvWeekTime.text = "Tiempo acumulado: ${formatDuration(stats.totalSeconds)}"
            binding.tvWeekPercent.text = "Completado: ${stats.completedPercent}%"
            binding.progressWeek.progress = stats.completedPercent
        }

        viewModel.monthStats.observe(viewLifecycleOwner) { stats ->
            binding.tvMonthTotal.text = "Total ejercicios: ${stats.total}"
            binding.tvMonthTime.text = "Tiempo total: ${formatDuration(stats.totalSeconds)}"
            binding.tvMonthCompleted.text = "Completados: ${stats.completed}"
            val topExercise = stats.byExercise.maxByOrNull { it.value }
            binding.tvMonthTop.text = if (topExercise != null)
                "Ejercicio favorito: ${topExercise.key} (${topExercise.value}x)"
            else "Sin datos este mes"
            buildBarChart(stats.byExercise)
        }
    }

    private fun buildBarChart(data: Map<String, Int>) {
        if (data.isEmpty()) {
            binding.llBarChart.removeAllViews()
            return
        }
        binding.llBarChart.removeAllViews()
        val maxVal = data.values.maxOrNull() ?: 1
        for ((name, count) in data.entries.sortedByDescending { it.value }.take(5)) {
            val row = layoutInflater.inflate(
                com.example.proyecto_final.R.layout.item_bar_chart,
                binding.llBarChart, false
            )
            val tvName = row.findViewById<android.widget.TextView>(com.example.proyecto_final.R.id.tvBarName)
            val progressBar = row.findViewById<android.widget.ProgressBar>(com.example.proyecto_final.R.id.progressBar)
            val tvCount = row.findViewById<android.widget.TextView>(com.example.proyecto_final.R.id.tvBarCount)
            tvName.text = name
            progressBar.max = maxVal
            progressBar.progress = count
            tvCount.text = count.toString()
            binding.llBarChart.addView(row)
        }
    }

    private fun formatDuration(secs: Int): String {
        val h = secs / 3600
        val m = (secs % 3600) / 60
        val s = secs % 60
        return if (h > 0) "${h}h ${m}min" else if (m > 0) "${m}min ${s}s" else "${s}s"
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
