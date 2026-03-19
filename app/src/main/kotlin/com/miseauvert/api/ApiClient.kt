package com.miseauvert.api

import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object ApiClient {

    // ⚠️ Remplace par l'IP de ton serveur Laravel
    const val BASE_URL = "http://10.129.136.88:8000/api/"

    private var token: String? = null
    private var _retrofit: Retrofit? = null

    fun setToken(t: String?) {
        token = t
        _retrofit = null // force reconstruction avec le nouveau token
    }

    private val retrofit: Retrofit
        get() {
            if (_retrofit == null) {
                val logging = HttpLoggingInterceptor().apply {
                    level = HttpLoggingInterceptor.Level.BODY
                }

                val client = OkHttpClient.Builder()
                    .addInterceptor { chain ->
                        val request = chain.request().newBuilder()
                            .addHeader("Accept", "application/json")
                            .addHeader("Content-Type", "application/json")
                            .apply { token?.let { addHeader("Authorization", "Bearer $it") } }
                            .build()
                        chain.proceed(request)
                    }
                    .addInterceptor(logging)
                    .build()

                _retrofit = Retrofit.Builder()
                    .baseUrl(BASE_URL)
                    .client(client)
                    .addConverterFactory(GsonConverterFactory.create())
                    .build()
            }
            return _retrofit!!
        }

    val service: ApiService
        get() = retrofit.create(ApiService::class.java)
}



