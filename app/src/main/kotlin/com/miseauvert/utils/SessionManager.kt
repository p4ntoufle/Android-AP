package com.miseauvert.utils

import android.content.Context
import android.content.SharedPreferences

class SessionManager(context: Context) {

    private val prefs: SharedPreferences =
        context.getSharedPreferences("MiseAuVertSession", Context.MODE_PRIVATE)

    fun saveSession(token: String, id: Int, name: String, email: String) {
        prefs.edit()
            .putString("token", token)
            .putInt("user_id", id)
            .putString("name", name)
            .putString("email", email)
            .apply()
    }

    val token:  String? get() = prefs.getString("token", null)
    val userId: Int     get() = prefs.getInt("user_id", -1)
    val name:   String  get() = prefs.getString("name", "") ?: ""
    val email:  String  get() = prefs.getString("email", "") ?: ""

    val isLoggedIn: Boolean get() = token != null

    fun clearSession() = prefs.edit().clear().apply()
}