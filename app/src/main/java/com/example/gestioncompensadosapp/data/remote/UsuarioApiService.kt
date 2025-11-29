package com.example.gestioncompensadosapp.data.remote

import com.example.gestioncompensadosapp.data.model.UsuarioDetalle
import retrofit2.http.*
import retrofit2.Response

interface UsuarioApiService {

    // ---------------------------
    // OBTENER PERFIL DESDE JWT
    // ---------------------------
    @GET("usuario/perfil")
    suspend fun getPerfil(
        @Header("Authorization") token: String
    ): UsuarioDetalle


    // ---------------------------
    // OBTENER USUARIO POR EMAIL
    // ---------------------------
    @GET("usuario/{email}")
    suspend fun getUsuarioPorEmail(
        @Path("email") email: String
    ): UsuarioDetalle


    // ---------------------------
    // LISTAR TODOS LOS USUARIOS
    // ---------------------------
    @GET("usuario/listar")
    suspend fun listarUsuarios(): List<UsuarioDetalle>


    // ---------------------------
    // CREAR USUARIO DETALLE
    // ---------------------------
    @POST("usuario/crear")
    suspend fun crearUsuarioDetalle(
        @Body detalle: UsuarioDetalle
    ): UsuarioDetalle


    // ---------------------------
    // ACTUALIZAR USUARIO DETALLE
    // ---------------------------
    @PUT("usuario/{email}")
    suspend fun actualizarUsuario(
        @Path("email") email: String,
        @Body detalle: UsuarioDetalle
    ): UsuarioDetalle


    // ---------------------------
    // ELIMINAR USUARIO
    // ---------------------------
    @DELETE("usuario/{email}")
    suspend fun eliminarUsuario(
        @Path("email") email: String
    ): Response<Unit>

}
