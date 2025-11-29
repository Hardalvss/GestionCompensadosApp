package com.example.gestioncompensadosapp.data.remote

import com.example.gestioncompensadosapp.data.model.LoginRequest
import com.example.gestioncompensadosapp.data.model.RegisterRequest
import com.example.gestioncompensadosapp.data.model.TokenResponse
import com.example.gestioncompensadosapp.data.model.Usuario
import retrofit2.http.Body
import retrofit2.http.POST

interface AuthApiService {

    @POST("auth/login")
    suspend fun login(@Body request: LoginRequest): TokenResponse

    @POST("auth/register")
    suspend fun register(@Body request: RegisterRequest): Usuario
}
