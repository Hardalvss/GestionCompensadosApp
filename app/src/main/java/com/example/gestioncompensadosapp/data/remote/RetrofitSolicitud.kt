package com.example.gestioncompensadosapp.data.remote


import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitSolicitud {

    private const val BASE_URL = "http://10.0.2.2:8082/"   // PUERTO DEL MS DE SOLICITUDES

    val instance: Retrofit by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }
}
