package com.example.gestioncompensadosapp.data.remote

import com.example.gestioncompensadosapp.data.model.Solicitud
import retrofit2.http.*

interface SolicitudApiService {

    @POST("solicitud/crear")
    suspend fun crearSolicitud(@Body s: Solicitud): Solicitud

    @GET("solicitud/mis-solicitudes/{email}")
    suspend fun misSolicitudes(@Path("email") email: String): List<Solicitud>

    @GET("solicitud/listar")
    suspend fun listarTodas(): List<Solicitud>

    @GET("solicitud/{id}")
    suspend fun obtenerPorId(@Path("id") id: Long): Solicitud

    @PUT("solicitud/aprobar/{id}")
    suspend fun aprobarSolicitud(@Path("id") id: Long): Solicitud

    @PUT("solicitud/rechazar/{id}")
    suspend fun rechazarSolicitud(@Path("id") id: Long): Solicitud

    @DELETE("solicitud/eliminar/{id}")
    suspend fun eliminarSolicitud(@Path("id") id: Long): String
}


