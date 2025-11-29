package com.example.gestioncompensadosapp.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.gestioncompensadosapp.data.model.UsuarioDetalle
import com.example.gestioncompensadosapp.repository.UsuarioRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class ModificarUsuarioViewmodel(
    private val repo: UsuarioRepository = UsuarioRepository()
) : ViewModel() {

    // -----------------------------
    // LISTA DE USUARIOS
    // -----------------------------
    private val _usuarios = MutableStateFlow<List<UsuarioDetalle>>(emptyList())
    val usuarios: StateFlow<List<UsuarioDetalle>> = _usuarios

    // -----------------------------
    // USUARIO INDIVIDUAL
    // -----------------------------
    private val _usuario = MutableStateFlow<UsuarioDetalle?>(null)
    val usuario: StateFlow<UsuarioDetalle?> = _usuario

    // -----------------------------
    // ESTADOS GENERALES
    // -----------------------------
    private val _loading = MutableStateFlow(false)
    val loading: StateFlow<Boolean> = _loading

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error

    private val _mensaje = MutableStateFlow<String?>(null)
    val mensaje: StateFlow<String?> = _mensaje

    private val _actualizado = MutableStateFlow(false)
    val actualizado: StateFlow<Boolean> = _actualizado


    // -----------------------------
    // 🔵 LISTAR USUARIOS
    // -----------------------------
    fun listarUsuarios() {
        viewModelScope.launch {
            _loading.value = true
            _error.value = null

            runCatching { repo.listar() }
                .onSuccess { lista ->
                    _usuarios.value = lista
                }
                .onFailure { e ->
                    _error.value = "No se pudo cargar la lista: ${e.message}"
                }

            _loading.value = false
        }
    }

    // -----------------------------
    // 🔵 OBTENER USUARIO POR EMAIL
    // -----------------------------
    fun obtenerUsuario(email: String) {
        viewModelScope.launch {
            _loading.value = true
            _error.value = null

            runCatching { repo.getUsuarioPorEmail(email) }
                .onSuccess { u ->
                    _usuario.value = u
                }
                .onFailure {
                    _error.value = "Usuario no encontrado"
                    _usuario.value = null
                }

            _loading.value = false
        }
    }

    // -----------------------------
    // 🟢 ACTUALIZAR USUARIO
    // -----------------------------
    fun actualizarUsuario(email: String, detalle: UsuarioDetalle) {
        viewModelScope.launch {
            _loading.value = true
            _error.value = null

            runCatching { repo.actualizar(email, detalle) }
                .onSuccess {
                    _mensaje.value = "Usuario actualizado correctamente"
                    _actualizado.value = true
                }
                .onFailure { e ->
                    _mensaje.value = "Error al actualizar usuario: ${e.message}"
                    _actualizado.value = false
                }

            _loading.value = false
        }
    }

    // -----------------------------
    // 🔄 LIMPIAR ESTADOS (para volver a usar pantalla)
    // -----------------------------
    fun resetEstado() {
        _mensaje.value = null
        _actualizado.value = false
    }

    // -----------------------------
    // 🔄 LIMPIAR USUARIO CARGADO
    // -----------------------------
    fun limpiarUsuario() {
        _usuario.value = null
    }
}
