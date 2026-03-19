package com.miseauvert.ui.gap

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import com.miseauvert.R
import com.miseauvert.api.ApiClient
import com.miseauvert.databinding.FragmentGapBinding
import com.miseauvert.ui.auth.LoginActivity
import com.miseauvert.utils.SessionManager
import kotlinx.coroutines.launch

class GAPFragment : Fragment() {

    private var _binding: FragmentGapBinding? = null
    private val binding get() = _binding!!
    private lateinit var session: SessionManager

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentGapBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        session = SessionManager(requireContext())

        // Affichage immédiat depuis la session locale
        binding.tvNomUtilisateur.text = session.name
        binding.tvEmail.text = session.email

        binding.cardMonCompte.setOnClickListener {
            findNavController().navigate(R.id.action_gap_to_monCompte)
        }
        binding.cardMesAnimaux.setOnClickListener {
            findNavController().navigate(R.id.action_gap_to_mesAnimaux)
        }
        binding.btnDeconnexion.setOnClickListener { logout() }
    }

    override fun onResume() {
        super.onResume()
        // Recharge le profil depuis l'API à chaque retour sur cet écran
        lifecycleScope.launch {
            try {
                val p = ApiClient.service.getProfil()
                // Met à jour la session locale avec les nouvelles valeurs
                session.saveSession(session.token ?: "", p.id, p.name, p.email)
                // Met à jour l'affichage
                binding.tvNomUtilisateur.text = p.name
                binding.tvEmail.text = p.email
            } catch (_: Exception) {
                // En cas d'erreur réseau, on garde les valeurs de la session locale
            }
        }
    }

    private fun logout() {
        lifecycleScope.launch {
            try { ApiClient.service.logout() } catch (_: Exception) {}
            session.clearSession()
            ApiClient.setToken(null)
            val intent = Intent(requireActivity(), LoginActivity::class.java).apply {
                flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            }
            startActivity(intent)
        }
    }

    override fun onDestroyView() { super.onDestroyView(); _binding = null }
}