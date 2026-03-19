package com.miseauvert.ui.gap

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.core.os.bundleOf
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.miseauvert.R
import com.miseauvert.api.ApiClient
import com.miseauvert.databinding.FragmentMesAnimauxBinding
import kotlinx.coroutines.launch

class MesAnimauxFragment : Fragment() {

    private var _binding: FragmentMesAnimauxBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentMesAnimauxBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding.recyclerAnimaux.layoutManager = LinearLayoutManager(requireContext())

        binding.fabAjouterAnimal.setOnClickListener {
            findNavController().navigate(R.id.action_mesAnimaux_to_animalForm, bundleOf("animalId" to -1))
        }

        loadAnimaux()
    }

    override fun onResume() { super.onResume(); loadAnimaux() }

    private fun loadAnimaux() {
        binding.progressBar.visibility = View.VISIBLE
        binding.tvVide.visibility = View.GONE

        lifecycleScope.launch {
            try {
                val animaux = ApiClient.service.getAnimaux()
                binding.progressBar.visibility = View.GONE

                if (animaux.isEmpty()) {
                    binding.tvVide.visibility = View.VISIBLE
                } else {
                    binding.recyclerAnimaux.adapter = AnimalAdapter(animaux) { animal ->
                        findNavController().navigate(
                            R.id.action_mesAnimaux_to_animalDetail,
                            bundleOf("animalId" to animal.id)
                        )
                    }
                }
            } catch (e: Exception) {
                binding.progressBar.visibility = View.GONE
                Toast.makeText(requireContext(), "Erreur réseau", Toast.LENGTH_SHORT).show()
            }
        }
    }

    override fun onDestroyView() { super.onDestroyView(); _binding = null }
}
