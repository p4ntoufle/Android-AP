package com.miseauvert.ui.gap

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import com.miseauvert.api.ApiClient
import com.miseauvert.databinding.FragmentAnimalFormBinding
import com.miseauvert.models.Animal
import kotlinx.coroutines.launch

class AnimalFormFragment : Fragment() {

    private var _binding: FragmentAnimalFormBinding? = null
    private val binding get() = _binding!!

    private val especeOptions = listOf("Chien", "Chat", "Lapin", "Oiseau", "Autre")
    private var selectedEspece = "Chien"
    private var animalId = -1

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentAnimalFormBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        animalId = arguments?.getInt("animalId", -1) ?: -1

        // Spinner espèces statique
        binding.spinnerEspece.adapter = ArrayAdapter(
            requireContext(), android.R.layout.simple_spinner_dropdown_item, especeOptions
        )
        binding.spinnerEspece.onItemSelectedListener =
            object : android.widget.AdapterView.OnItemSelectedListener {
                override fun onItemSelected(p: android.widget.AdapterView<*>?, v: View?, pos: Int, id: Long) {
                    selectedEspece = especeOptions[pos]
                }
                override fun onNothingSelected(p: android.widget.AdapterView<*>?) {}
            }

        if (animalId != -1) loadAnimalForEdit()
        binding.btnSauvegarder.setOnClickListener { saveAnimal() }
    }

    private fun loadAnimalForEdit() {
        lifecycleScope.launch {
            try {
                val animal = ApiClient.service.getAnimaux().firstOrNull { it.id == animalId } ?: return@launch
                binding.etNomAnimal.setText(animal.nom)
                animal.age?.let { binding.etAge.setText(it.toString()) }
                animal.poids?.let { binding.etPoids.setText(it.toString()) }
                binding.switchCarnet.isChecked    = animal.carnetVaccination
                binding.switchVaccin.isChecked    = animal.vaccinAJour
                binding.switchVermifuge.isChecked = animal.vermifugeAJour
                val idx = especeOptions.indexOfFirst { it.lowercase() == animal.espece.lowercase() }
                if (idx >= 0) binding.spinnerEspece.setSelection(idx)
            } catch (_: Exception) {}
        }
    }

    private fun saveAnimal() {
        val nom = binding.etNomAnimal.text.toString().trim()
        if (nom.isEmpty()) { binding.etNomAnimal.error = "Nom obligatoire"; return }

        val animal = Animal(
            nom               = nom,
            espece            = selectedEspece,
            age               = binding.etAge.text.toString().toIntOrNull(),
            poids             = binding.etPoids.text.toString().toDoubleOrNull(),
            carnetVaccination = binding.switchCarnet.isChecked,
            vaccinAJour       = binding.switchVaccin.isChecked,
            vermifugeAJour    = binding.switchVermifuge.isChecked
        )

        lifecycleScope.launch {
            try {
                if (animalId == -1) ApiClient.service.createAnimal(animal)
                else                ApiClient.service.updateAnimal(animalId, animal)

                Toast.makeText(
                    requireContext(),
                    if (animalId == -1) "Animal ajouté ✓" else "Animal mis à jour ✓",
                    Toast.LENGTH_SHORT
                ).show()
                requireActivity().onBackPressed()
            } catch (e: Exception) {
            Toast.makeText(requireContext(), "Erreur : ${e.message}", Toast.LENGTH_LONG).show()
        }
        }
    }

    override fun onDestroyView() { super.onDestroyView(); _binding = null }
}