package com.miseauvert.api

import com.miseauvert.models.*
import retrofit2.http.*

interface ApiService {

    // ── Auth ─────────────────────────────────────────────────────────────────
    @POST("auth/login")
    suspend fun login(@Body body: LoginRequest): LoginResponse

    @POST("auth/logout")
    suspend fun logout()

    @GET("auth/me")
    suspend fun getProfil(): Proprietaire

    @PUT("auth/me")
    suspend fun updateProfil(@Body body: Proprietaire): Proprietaire

    // ── Espèces ──────────────────────────────────────────────────────────────
    @GET("especes")
    suspend fun getEspeces(): List<Espece>

    // ── Animaux ──────────────────────────────────────────────────────────────
    @GET("animaux")
    suspend fun getAnimaux(): List<Animal>

    @POST("animaux")
    suspend fun createAnimal(@Body body: Animal): Animal

    @PUT("animaux/{id}")
    suspend fun updateAnimal(@Path("id") id: Int, @Body body: Animal): Animal

    @DELETE("animaux/{id}")
    suspend fun deleteAnimal(@Path("id") id: Int)

    // ── Factures ─────────────────────────────────────────────────────────────
    @GET("factures")
    suspend fun getFactures(): List<Facture>

    @GET("factures/{id}/download")
    @Streaming
    suspend fun downloadFacture(@Path("id") id: Int): okhttp3.ResponseBody
}