package com.miseauvert.ui.fase

import android.os.Bundle
import android.view.*
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.miseauvert.api.ApiClient
import com.miseauvert.databinding.FragmentFaseBinding
import com.miseauvert.models.Facture
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import retrofit2.HttpException
import android.util.Log
import java.io.File
import android.os.Environment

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
                    binding.recyclerFactures.adapter = FactureAdapter(factures) { facture ->
                        downloadFacture(facture)
                    }
                }
            } catch (e: HttpException) {
                binding.progressBar.visibility = View.GONE
                val errorBody = e.response()?.errorBody()?.string() ?: ""
                Log.e("FaSEFragment", "HTTP ${e.code()}: $errorBody")
                Toast.makeText(requireContext(), "Erreur ${e.code()} : Non autorisé ou serveur injoignable", Toast.LENGTH_LONG).show()
            } catch (e: Exception) {
                binding.progressBar.visibility = View.GONE
                Log.e("FaSEFragment", "Erreur Data/Réseau: ${e.message}", e)
                Toast.makeText(requireContext(), "Erreur : ${e.message}", Toast.LENGTH_LONG).show()
            }
        }
    }

    private fun downloadFacture(facture: Facture) {
        Toast.makeText(requireContext(), "Téléchargement de la facture ${facture.numero}...", Toast.LENGTH_SHORT).show()
        lifecycleScope.launch(Dispatchers.IO) {
            try {
                val response = ApiClient.service.downloadFacture(facture.id)
                val fileName = "Facture_${facture.numero}.pdf"
                val downloadsDir = requireContext().getExternalFilesDir(Environment.DIRECTORY_DOWNLOADS)
                if (downloadsDir == null) {
                    withContext(Dispatchers.Main) {
                        Toast.makeText(requireContext(), "Erreur : Stockage de téléchargement inaccessible", Toast.LENGTH_LONG).show()
                    }
                    return@launch
                }
                val file = File(downloadsDir, fileName)
                
                response.byteStream().use { inputStream ->
                    file.outputStream().use { outputStream ->
                        inputStream.copyTo(outputStream)
                    }
                }
                
                withContext(Dispatchers.Main) {
                    Toast.makeText(requireContext(), "Facture enregistrée dans les téléchargements", Toast.LENGTH_LONG).show()
                }
            } catch (e: HttpException) {
                Log.e("FaSEFragment", "Erreur HTTP: ${e.response()?.errorBody()?.string() ?: e.message}")
                withContext(Dispatchers.Main) {
                    Toast.makeText(requireContext(), "Erreur serveur HTTP ${e.code()}", Toast.LENGTH_LONG).show()
                }
            } catch (e: Exception) {
                Log.e("FaSEFragment", "Erreur Data/Réseau: ${e.message}", e)
                withContext(Dispatchers.Main) {
                    Toast.makeText(requireContext(), "Erreur locale : ${e.message}", Toast.LENGTH_LONG).show()
                }
            }
        }
    }

    override fun onDestroyView() { super.onDestroyView(); _binding = null }
}
