package com.example.proyecto_final.ui.exercises

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.proyecto_final.databinding.ItemExerciseBinding

class ExercisesAdapter(private val onClick: (Exercise) -> Unit) :
    ListAdapter<Exercise, ExercisesAdapter.VH>(DIFF) {

    inner class VH(val binding: ItemExerciseBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(ex: Exercise) {
            binding.tvExerciseName.text = ex.name
            binding.tvExerciseDescription.text = ex.description
            binding.tvDuration.text = formatDuration(ex.defaultDurationSeconds)
            binding.root.setOnClickListener { onClick(ex) }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int) =
        VH(ItemExerciseBinding.inflate(LayoutInflater.from(parent.context), parent, false))

    override fun onBindViewHolder(holder: VH, position: Int) = holder.bind(getItem(position))

    companion object {
        val DIFF = object : DiffUtil.ItemCallback<Exercise>() {
            override fun areItemsTheSame(a: Exercise, b: Exercise) = a.id == b.id
            override fun areContentsTheSame(a: Exercise, b: Exercise) = a == b
        }
    }

    private fun formatDuration(secs: Int): String {
        val m = secs / 60
        val s = secs % 60
        return if (m > 0) "${m}min ${s}s" else "${s}s"
    }
}
