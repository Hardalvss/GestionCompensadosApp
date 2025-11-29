package com.example.gestioncompensadosapp.repository

import com.example.gestioncompensadosapp.data.model.Solicitud
import com.example.gestioncompensadosapp.data.remote.RetrofitSolicitud
import com.example.gestioncompensadosapp.data.remote.SolicitudApiService

class SolicitudRepository {

    private val api = RetrofitSolicitud.instance.create(SolicitudApiService::class.java)

    // ---------------------------------------------------------
    // CREAR SOLICITUD
    // ---------------------------------------------------------
    suspend fun crearSolicitud(s: Solicitud): Solicitud {
        return api.crearSolicitud(s)
    }

    // ---------------------------------------------------------
    // LISTAR MIS SOLICITUDES (por email)
    // ---------------------------------------------------------
    suspend fun misSolicitudes(email: String): List<Solicitud> {
        return api.misSolicitudes(email)
    }

    // ---------------------------------------------------------
    // LISTAR TODAS LAS SOLICITUDES (ADMIN)
    // ---------------------------------------------------------
    suspend fun listarTodas(): List<Solicitud> {
        return api.listarTodas()
    }

    // ---------------------------------------------------------
    // OBTENER SOLICITUD POR ID
    // ---------------------------------------------------------
    suspend fun obtenerPorId(id: Long): Solicitud {
        return api.obtenerPorId(id)
    }

    // ---------------------------------------------------------
    // APROBAR SOLICITUD
    // ---------------------------------------------------------
    suspend fun aprobar(id: Long): Solicitud {
        return api.aprobarSolicitud(id)
    }

    // ---------------------------------------------------------
    // RECHAZAR SOLICITUD
    // ---------------------------------------------------------
    suspend fun rechazar(id: Long): Solicitud {
        return api.rechazarSolicitud(id)
    }

    // ---------------------------------------------------------
    // ELIMINAR SOLICITUD
    // ---------------------------------------------------------
    suspend fun eliminar(id: Long): String {
        return api.eliminarSolicitud(id)
    }
}
