package com.miseauvert.ui.gap

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import com.miseauvert.api.ApiClient
import com.miseauvert.databinding.FragmentMonCompteBinding
import com.miseauvert.models.Proprietaire
import kotlinx.coroutines.launch

class MonCompteFragment : Fragment() {

    private var _binding: FragmentMonCompteBinding? = null
    private val binding get() = _binding!!

    private var currentEmail = ""

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentMonCompteBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        loadProfil()
        binding.btnSauvegarder.setOnClickListener { saveProfil() }
    }

    private fun loadProfil() {
        lifecycleScope.launch {
            try {
                val p = ApiClient.service.getProfil()
                binding.etNom.setText(p.name)
                currentEmail = p.email
                binding.tvEmailInfo.text = "Email : ${p.email}"
            } catch (e: Exception) {
                Toast.makeText(requireContext(), "Erreur chargement profil", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun saveProfil() {
        val p = Proprietaire(
            name  = binding.etNom.text.toString().trim(),
            email = currentEmail
        )
        lifecycleScope.launch {
            try {
                ApiClient.service.updateProfil(p)
                Toast.makeText(requireContext(), "Profil mis à jour ✓", Toast.LENGTH_SHORT).show()
                requireActivity().onBackPressed()
            } catch (e: Exception) {
                Toast.makeText(requireContext(), "Erreur sauvegarde", Toast.LENGTH_SHORT).show()
            }
        }
    }

    override fun onDestroyView() { super.onDestroyView(); _binding = null }
}