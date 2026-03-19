package com.miseauvert.ui.auth

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.miseauvert.MainActivity
import com.miseauvert.api.ApiClient
import com.miseauvert.databinding.ActivityLoginBinding
import com.miseauvert.models.LoginRequest
import com.miseauvert.utils.SessionManager
import kotlinx.coroutines.launch

class LoginActivity : AppCompatActivity() {

    private lateinit var binding: ActivityLoginBinding
    private lateinit var session: SessionManager

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)

        session = SessionManager(this)

        // Déjà connecté → on va direct sur MainActivity
        if (session.isLoggedIn) {
            ApiClient.setToken(session.token)
            goToMain()
            return
        }

        binding.btnLogin.setOnClickListener { attemptLogin() }
    }

    private fun attemptLogin() {
        val email    = binding.etEmail.text.toString().trim()
        val password = binding.etPassword.text.toString().trim()

        if (email.isEmpty() || password.isEmpty()) {
            Toast.makeText(this, "Merci de remplir tous les champs", Toast.LENGTH_SHORT).show()
            return
        }

        setLoading(true)

        lifecycleScope.launch {
            try {
                val response = ApiClient.service.login(LoginRequest(email, password))
                session.saveSession(
                    response.token,
                    response.user.id,
                    response.user.name,
                    response.user.email
                )
                ApiClient.setToken(response.token)
                goToMain()
            } catch (e: Exception) {
                Toast.makeText(
                    this@LoginActivity,
                    "Email ou mot de passe incorrect",
                    Toast.LENGTH_SHORT
                ).show()
            } finally {
                setLoading(false)
            }
        }
    }

    private fun goToMain() {
        startActivity(Intent(this, MainActivity::class.java))
        finish()
    }

    private fun setLoading(loading: Boolean) {
        binding.progressBar.visibility = if (loading) View.VISIBLE else View.GONE
        binding.btnLogin.isEnabled = !loading
        binding.btnLogin.text = if (loading) "" else "Se connecter"
    }
}
