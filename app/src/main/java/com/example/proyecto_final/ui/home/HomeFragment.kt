package com.example.proyecto_final.ui.home

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import com.example.proyecto_final.databinding.FragmentHomeBinding
import com.example.proyecto_final.ui.profile.FitnessClassification
import java.text.SimpleDateFormat
import java.util.*

class HomeFragment : Fragment() {
    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!
    private val viewModel: HomeViewModel by viewModels()

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        val today = SimpleDateFormat("EEEE, d 'de' MMMM", Locale("es", "MX")).format(Date())
        binding.tvDate.text = today

        viewModel.userProfile.observe(viewLifecycleOwner) { profile ->
            if (profile != null) {
                binding.tvWelcome.text = "Bienvenido"
                binding.tvBmi.text = "Peso: ${profile.weight} kg  |  Talla: ${profile.height} cm"
                val classification = getClassification(profile.gender, profile.bodyFatPercentage)
                binding.tvClassification.text = classification.label
                binding.tvClassification.setBackgroundColor(
                    resources.getColor(classification.colorRes, null)
                )
                binding.cardProfile.visibility = View.VISIBLE
            } else {
                binding.tvWelcome.text = "Configura tu perfil"
                binding.cardProfile.visibility = View.GONE
            }
        }

        viewModel.todayHistory.observe(viewLifecycleOwner) { list ->
            binding.tvTodayCount.text = "Ejercicios hoy: ${list.size}"
            val completedToday = list.count { it.completed }
            binding.tvTodayCompleted.text = "Completados: $completedToday"
        }
    }

    private fun getClassification(gender: String, bodyFat: Float): FitnessClassification {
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

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
