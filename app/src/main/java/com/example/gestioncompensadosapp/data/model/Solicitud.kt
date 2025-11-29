package com.example.gestioncompensadosapp.data.model

data class Solicitud(
    val id: Long? = null,
    val emailUsuario: String,
    val tipo: String,
    val motivo: String?,
    val fechaInicio: String?,
    val fechaFin: String?,
    val horas: Int?,
    val diasSolicitados: Int,
    val estado: String
)
