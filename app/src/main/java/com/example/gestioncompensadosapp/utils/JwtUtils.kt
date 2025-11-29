package com.example.gestioncompensadosapp.utils

import android.util.Base64
import org.json.JSONObject

object JwtUtils {

    fun getEmailFromToken(token: String): String? {
        return try {
            val parts = token.split(".")
            val payload = String(Base64.decode(parts[1], Base64.DEFAULT))
            val json = JSONObject(payload)
            json.getString("sub")   // <- el EMAIL SIEMPRE viene en "sub"
        } catch (e: Exception) {
            null
        }
    }

    fun getRoleFromToken(token: String): String? {
        return try {
            val parts = token.split(".")
            val payload = String(Base64.decode(parts[1], Base64.DEFAULT))
            val json = JSONObject(payload)
            json.getString("rol")
        } catch (e: Exception) {
            null
        }
    }
}
