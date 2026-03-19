package com.miseauvert.ui.fase

import android.os.Bundle
import android.view.*
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.miseauvert.api.ApiClient
import com.miseauvert.databinding.FragmentFaseBinding
import kotlinx.coroutines.launch

class FaSEFragment : Fragment() {

    private var _binding: FragmentFaseBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentFaseBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        binding.recyclerFactures.layoutManager = LinearLayoutManager(requireContext())
        loadFactures()
    }

    private fun loadFactures() {
        binding.progressBar.visibility = View.VISIBLE
        lifecycleScope.launch {
            try {
                val factures = ApiClient.service.getFactures()
                binding.progressBar.visibility = View.GONE
                if (factures.isEmpty()) {
                    binding.tvVide.visibility = View.VISIBLE
                } else {
                    binding.recyclerFactures.adapter = FactureAdapter(factures)
                }
            } catch (e: Exception) {
                binding.progressBar.visibility = View.GONE
                Toast.makeText(requireContext(), "Erreur réseau", Toast.LENGTH_SHORT).show()
            }
        }
    }

    override fun onDestroyView() { super.onDestroyView(); _binding = null }
}
