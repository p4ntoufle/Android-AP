package com.miseauvert.ui.gap

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.core.os.bundleOf
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import com.miseauvert.R
import com.miseauvert.api.ApiClient
import com.miseauvert.databinding.FragmentAnimalDetailBinding
import com.miseauvert.models.Animal
import kotlinx.coroutines.launch

class AnimalDetailFragment : Fragment() {

    private var _binding: FragmentAnimalDetailBinding? = null
    private val binding get() = _binding!!
    private var animalId = -1

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentAnimalDetailBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        animalId = arguments?.getInt("animalId") ?: -1
        loadAnimal()

        binding.btnModifier.setOnClickListener {
            findNavController().navigate(
                R.id.action_animalDetail_to_animalForm,
                bundleOf("animalId" to animalId)
            )
        }
        binding.btnSupprimer.setOnClickListener { confirmDelete() }
    }

    private fun loadAnimal() {
        lifecycleScope.launch {
            try {
                val animal = ApiClient.service.getAnimaux().firstOrNull { it.id == animalId }
                animal?.let { display(it) }
            } catch (e: Exception) {
                Toast.makeText(requireContext(), "Erreur chargement", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun display(a: Animal) {
        val isChat = a.espece.lowercase().contains("chat")
        binding.tvEmoji.text    = if (isChat) "🐱" else "🐶"
        binding.tvNom.text      = a.nom
        binding.tvEspece.text   = a.espece
        binding.tvAge.text      = a.age?.let { "$it an(s)" } ?: "Non renseigné"
        binding.tvPoids.text = a.poids?.let { "$it kg" } ?: "Non renseigné"
        binding.tvCarnet.text   = if (a.carnetVaccination) "✅ Présent"  else "❌ Absent"
        binding.tvVaccin.text   = if (a.vaccinAJour)      "✅ À jour"   else "❌ Non à jour"
        binding.tvVermifuge.text = if (a.vermifugeAJour)  "✅ À jour"   else "❌ Non à jour"
    }

    private fun confirmDelete() {
        AlertDialog.Builder(requireContext())
            .setTitle("Supprimer cet animal")
            .setMessage("Cette action est irréversible.")
            .setPositiveButton("Supprimer") { _, _ -> deleteAnimal() }
            .setNegativeButton("Annuler", null)
            .show()
    }

    private fun deleteAnimal() {
        lifecycleScope.launch {
            try {
                ApiClient.service.deleteAnimal(animalId)
                Toast.makeText(requireContext(), "Animal supprimé", Toast.LENGTH_SHORT).show()
                requireActivity().onBackPressed()
            } catch (e: Exception) {
                Toast.makeText(requireContext(), "Erreur suppression", Toast.LENGTH_SHORT).show()
            }
        }
    }

    override fun onDestroyView() { super.onDestroyView(); _binding = null }
}