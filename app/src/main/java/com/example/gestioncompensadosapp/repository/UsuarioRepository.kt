package com.example.gestioncompensadosapp.repository

import com.example.gestioncompensadosapp.data.remote.UsuarioApiService
import com.example.gestioncompensadosapp.data.remote.RetrofitUsuario
import com.example.gestioncompensadosapp.data.model.UsuarioDetalle

class UsuarioRepository {

    private val api = RetrofitUsuario.instance.create(UsuarioApiService::class.java)

    // Obtener mi perfil con JWT
    suspend fun getPerfil(token: String): UsuarioDetalle {
        return api.getPerfil("Bearer $token")
    }

    // Obtener usuario por email (ADMIN)
    suspend fun getUsuarioPorEmail(email: String): UsuarioDetalle {
        return api.getUsuarioPorEmail(email)
    }

    // Listar todos los usuarios
    suspend fun listar(): List<UsuarioDetalle> {
        return api.listarUsuarios()
    }

    // Crear usuario detalle
    suspend fun crear(detalle: UsuarioDetalle): UsuarioDetalle {
        return api.crearUsuarioDetalle(detalle)
    }

    // ACTUALIZAR USUARIO (ADMIN)
    suspend fun actualizar(email: String, detalle: UsuarioDetalle): UsuarioDetalle {
        return api.actualizarUsuario(email, detalle)
    }

    // ELIMINAR USUARIO (ADMIN)
    suspend fun eliminar(email: String) {
        api.eliminarUsuario(email)
    }

}

