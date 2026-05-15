package com.example.proyecto_final.ui.timer

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import com.example.proyecto_final.databinding.FragmentTimerBinding

class TimerFragment : Fragment() {
    private var _binding: FragmentTimerBinding? = null
    private val binding get() = _binding!!
    private val viewModel: TimerViewModel by viewModels()

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentTimerBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        val exerciseName = arguments?.getString("exerciseName") ?: "Ejercicio"
        val defaultDuration = arguments?.getInt("exerciseDuration") ?: 60

        binding.tvExerciseTitle.text = exerciseName
        binding.etCustomDuration.setText(defaultDuration.toString())

        viewModel.setup(exerciseName, defaultDuration)

        binding.btnStart.setOnClickListener {
            val durStr = binding.etCustomDuration.text.toString()
            val dur = durStr.toIntOrNull()
            if (dur == null || dur <= 0) {
                Toast.makeText(requireContext(), "Ingresa una duración válida", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            if (viewModel.timerState.value == TimerState.STOPPED) {
                viewModel.setup(exerciseName, dur)
            }
            viewModel.start()
        }

        binding.btnPause.setOnClickListener { viewModel.pause() }

        binding.btnStop.setOnClickListener { viewModel.stop() }

        viewModel.timeLeftSeconds.observe(viewLifecycleOwner) { secs ->
            val m = secs / 60
            val s = secs % 60
            binding.tvTimer.text = String.format("%02d:%02d", m, s)
            val total = binding.etCustomDuration.text.toString().toIntOrNull() ?: 1
            binding.progressTimer.max = total
            binding.progressTimer.progress = secs
        }

        viewModel.timerState.observe(viewLifecycleOwner) { state ->
            when (state) {
                TimerState.STOPPED -> {
                    binding.btnStart.isEnabled = true
                    binding.btnPause.isEnabled = false
                    binding.btnStop.isEnabled = false
                    binding.tvStatus.text = "Listo"
                }
                TimerState.RUNNING -> {
                    binding.btnStart.isEnabled = false
                    binding.btnPause.isEnabled = true
                    binding.btnStop.isEnabled = true
                    binding.tvStatus.text = "En progreso..."
                }
                TimerState.PAUSED -> {
                    binding.btnStart.isEnabled = true
                    binding.btnPause.isEnabled = false
                    binding.btnStop.isEnabled = true
                    binding.tvStatus.text = "Pausado"
                }
                TimerState.FINISHED -> {
                    binding.btnStart.isEnabled = false
                    binding.btnPause.isEnabled = false
                    binding.btnStop.isEnabled = false
                    binding.tvStatus.text = "¡Completado!"
                }
                null -> {}
            }
        }

        viewModel.exerciseSaved.observe(viewLifecycleOwner) { saved ->
            if (saved) {
                Toast.makeText(requireContext(), "Ejercicio guardado en historial", Toast.LENGTH_SHORT).show()
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
