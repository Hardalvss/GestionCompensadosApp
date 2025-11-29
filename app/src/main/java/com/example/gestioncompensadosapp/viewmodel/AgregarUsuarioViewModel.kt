package com.example.gestioncompensadosapp.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.gestioncompensadosapp.data.model.RegisterRequest
import com.example.gestioncompensadosapp.data.model.UsuarioDetalle
import com.example.gestioncompensadosapp.repository.AuthRepository
import com.example.gestioncompensadosapp.repository.UsuarioRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class AgregarUsuarioViewModel(
    private val authRepo: AuthRepository = AuthRepository(),
    private val usuarioRepo: UsuarioRepository = UsuarioRepository()
) : ViewModel() {

    private val _mensaje = MutableStateFlow<String?>(null)
    val mensaje: StateFlow<String?> = _mensaje


    /** 🔵 Registrar cuenta en AUTH-SERVICE */
    fun registrarCuenta(email: String, password: String, rol: String) {
        viewModelScope.launch {
            try {
                val request = RegisterRequest(
                    email = email,
                    password = password,
                    rol = rol
                )

                authRepo.register(request)
                _mensaje.value = "Cuenta creada correctamente"

            } catch (e: Exception) {
                _mensaje.value = "Error creando cuenta: ${e.message}"
            }
        }
    }


    /** 🟢 Registrar detalle en USUARIO-SERVICE */
    fun registrarDetalle(detalle: UsuarioDetalle) {
        viewModelScope.launch {
            try {
                usuarioRepo.crear(detalle)
                _mensaje.value = "Detalles guardados correctamente"

            } catch (e: Exception) {
                _mensaje.value = "Error guardando detalles: ${e.message}"
            }
        }
    }


    /** Mensaje manual para validaciones */
    fun setMensaje(msg: String) {
        _mensaje.value = msg
    }
}
