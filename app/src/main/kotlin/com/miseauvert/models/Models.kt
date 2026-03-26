package com.miseauvert.models

import com.google.gson.annotations.SerializedName

// ── Auth ─────────────────────────────────────────────────────────────────────

data class LoginRequest(
    val email: String,
    val password: String
)

data class LoginResponse(
    val token: String,
    val user: Proprietaire
)

// ── Entités métier ────────────────────────────────────────────────────────────

data class Proprietaire(
    val id: Int = 0,
    val name: String = "",
    val email: String = ""
)

data class Espece(
    val id: Int = 0,
    val libelle: String = ""
)

data class Animal(
    val id: Int = 0,
    val nom: String = "",
    val espece: String = "",
    val age: Int? = null,
    val poids: Double? = null,
    val description: String? = null,
    @SerializedName("carnet_vaccination") val carnetVaccination: Boolean = false,
    @SerializedName("vaccin_a_jour")      val vaccinAJour: Boolean = false,
    @SerializedName("vermifuge_a_jour")   val vermifugeAJour: Boolean = false
)

data class Facture(
    val id: Int = 0,
    val numero: String = "",
    @SerializedName("issued_at") val date: String = "",
    @SerializedName("total_ttc") val montantTtc: Double = 0.0,
    @SerializedName("pdf_path")  val pdfUrl: String? = null,
    val pension: Pension? = null
)

data class Pension(
    val id: Int = 0,
    val nom: String = ""
)