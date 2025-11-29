package com.example.gestioncompensadosapp.repository

import com.example.gestioncompensadosapp.data.model.LoginRequest
import com.example.gestioncompensadosapp.data.model.RegisterRequest
import com.example.gestioncompensadosapp.data.model.Usuario
import com.example.gestioncompensadosapp.data.model.TokenResponse
import com.example.gestioncompensadosapp.data.remote.AuthApiService
import com.example.gestioncompensadosapp.data.remote.RetrofitAuth

class AuthRepository {

    private val api = RetrofitAuth.instance.create(AuthApiService::class.java)

    suspend fun login(request: LoginRequest): TokenResponse {
        return api.login(request)
    }

    suspend fun register(request: RegisterRequest): Usuario {
        return api.register(request)
    }
}
