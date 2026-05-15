package com.example.proyecto_final.ui.reports

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.proyecto_final.data.db.entity.ExerciseHistory
import com.example.proyecto_final.databinding.ItemHistoryBinding

class HistoryAdapter(private val onCheckedChange: (ExerciseHistory, Boolean) -> Unit) :
    ListAdapter<ExerciseHistory, HistoryAdapter.VH>(DIFF) {

    inner class VH(val binding: ItemHistoryBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(h: ExerciseHistory) {
            binding.tvHistoryName.text = h.exerciseName
            binding.tvHistoryDate.text = "${h.date} ${h.time}"
            binding.tvHistoryDuration.text = formatDuration(h.durationSeconds)
            binding.cbCompleted.setOnCheckedChangeListener(null)
            binding.cbCompleted.isChecked = h.completed
            binding.cbCompleted.setOnCheckedChangeListener { _, checked ->
                onCheckedChange(h, checked)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int) =
        VH(ItemHistoryBinding.inflate(LayoutInflater.from(parent.context), parent, false))

    override fun onBindViewHolder(holder: VH, position: Int) = holder.bind(getItem(position))

    companion object {
        val DIFF = object : DiffUtil.ItemCallback<ExerciseHistory>() {
            override fun areItemsTheSame(a: ExerciseHistory, b: ExerciseHistory) = a.id == b.id
            override fun areContentsTheSame(a: ExerciseHistory, b: ExerciseHistory) = a == b
        }
    }

    private fun formatDuration(secs: Int): String {
        val m = secs / 60
        val s = secs % 60
        return if (m > 0) "${m}min ${s}s" else "${s}s"
    }
}
