package com.example.proyecto_final.ui.profile

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import com.example.proyecto_final.R
import com.example.proyecto_final.databinding.FragmentProfileBinding

class ProfileFragment : Fragment() {
    private var _binding: FragmentProfileBinding? = null
    private val binding get() = _binding!!
    private val viewModel: ProfileViewModel by viewModels()

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentProfileBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        val genders = arrayOf("Masculino", "Femenino")
        val adapter = ArrayAdapter(requireContext(), android.R.layout.simple_spinner_item, genders)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        binding.spinnerGender.adapter = adapter

        viewModel.userProfile.observe(viewLifecycleOwner) { profile ->
            if (profile != null) {
                val idx = genders.indexOf(profile.gender)
                if (idx >= 0) binding.spinnerGender.setSelection(idx)
                binding.etWeight.setText(profile.weight.toString())
                binding.etHeight.setText(profile.height.toString())
                binding.etBodyFat.setText(profile.bodyFatPercentage.toString())
                showClassification(profile.gender, profile.bodyFatPercentage)
            }
        }

        binding.btnSave.setOnClickListener {
            val gender = binding.spinnerGender.selectedItem.toString()
            val weightStr = binding.etWeight.text.toString()
            val heightStr = binding.etHeight.text.toString()
            val fatStr = binding.etBodyFat.text.toString()

            if (weightStr.isBlank() || heightStr.isBlank() || fatStr.isBlank()) {
                Toast.makeText(requireContext(), "Completa todos los campos", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            val weight = weightStr.toFloatOrNull()
            val height = heightStr.toFloatOrNull()
            val fat = fatStr.toFloatOrNull()
            if (weight == null || height == null || fat == null) {
                Toast.makeText(requireContext(), "Ingresa valores numéricos válidos", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            viewModel.saveProfile(gender, weight, height, fat)
            showClassification(gender, fat)
            Toast.makeText(requireContext(), "Perfil guardado", Toast.LENGTH_SHORT).show()
        }

        binding.etBodyFat.setOnFocusChangeListener { _, hasFocus ->
            if (!hasFocus) {
                val fatStr = binding.etBodyFat.text.toString().toFloatOrNull()
                val gender = binding.spinnerGender.selectedItem.toString()
                if (fatStr != null) showClassification(gender, fatStr)
            }
        }
    }

    private fun showClassification(gender: String, bodyFat: Float) {
        val classification = viewModel.classify(gender, bodyFat)
        binding.cardClassification.visibility = View.VISIBLE
        binding.tvClassLabel.text = classification.label
        binding.tvClassDescription.text = classification.description
        binding.cardClassification.setCardBackgroundColor(
            resources.getColor(classification.colorRes, null)
        )
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
