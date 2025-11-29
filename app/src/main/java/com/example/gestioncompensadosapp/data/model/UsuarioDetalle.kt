package com.example.gestioncompensadosapp.data.model

data class UsuarioDetalle(
    val email: String,
    val nombre: String,
    val apellido: String,
    val rut: String,
    val cargo: String,
    val area: String,
    val diasDisponibles: Int
)
