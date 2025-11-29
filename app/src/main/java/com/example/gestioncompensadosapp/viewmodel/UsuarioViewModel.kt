package com.example.gestioncompensadosapp.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.gestioncompensadosapp.data.model.UsuarioDetalle
import com.example.gestioncompensadosapp.repository.UsuarioRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class UsuarioViewModel(
    private val repo: UsuarioRepository = UsuarioRepository()
) : ViewModel() {

    // Usuario logueado (perfil)
    private val _miPerfil = MutableStateFlow<UsuarioDetalle?>(null)
    val miPerfil: StateFlow<UsuarioDetalle?> = _miPerfil

    // Perfil consultado (admin)
    private val _perfil = MutableStateFlow<UsuarioDetalle?>(null)
    val perfil: StateFlow<UsuarioDetalle?> = _perfil

    // Lista de usuarios
    private val _usuarios = MutableStateFlow<List<UsuarioDetalle>>(emptyList())
    val usuarios: StateFlow<List<UsuarioDetalle>> = _usuarios

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error

    private val _loading = MutableStateFlow(false)
    val loading: StateFlow<Boolean> = _loading


    // ---------------------------------------------------------
    // 1) Perfil del usuario logueado
    // ---------------------------------------------------------
    fun cargarMiPerfil(token: String) {
        viewModelScope.launch {
            runCatching {
                _loading.value = true
                repo.getPerfil(token)
            }.onSuccess {
                _miPerfil.value = it
                _error.value = null
            }.onFailure {
                _error.value = "No se pudo obtener el perfil"
            }
            _loading.value = false
        }
    }

    // ---------------------------------------------------------
    // 2) Obtener perfil por email (admin)
    // ---------------------------------------------------------
    fun obtenerUsuario(email: String) {
        viewModelScope.launch {
            runCatching {
                _loading.value = true
                repo.getUsuarioPorEmail(email)
            }.onSuccess {
                _perfil.value = it
                _error.value = null
            }.onFailure {
                _error.value = "Usuario no encontrado"
            }
            _loading.value = false
        }
    }

    // ---------------------------------------------------------
    // 3) Listar usuarios
    // ---------------------------------------------------------
    fun listarUsuarios() {
        viewModelScope.launch {
            runCatching {
                _loading.value = true
                repo.listar()
            }.onSuccess {
                _usuarios.value = it
                _error.value = null
            }.onFailure {
                _error.value = "No se pudo listar usuarios"
            }
            _loading.value = false
        }
    }

    // ---------------------------------------------------------
    // 4) Crear detalle usuario
    // ---------------------------------------------------------
    fun crearUsuario(detalle: UsuarioDetalle) {
        viewModelScope.launch {
            runCatching {
                repo.crear(detalle)
            }.onFailure {
                _error.value = "Error al crear usuario"
            }
        }
    }

    // ---------------------------------------------------------
    // 5) Actualizar usuario (MODIFICAR)
    // ---------------------------------------------------------
    fun actualizarUsuario(detalle: UsuarioDetalle) {
        viewModelScope.launch {
            runCatching {
                _loading.value = true
                repo.actualizar(detalle.email, detalle)
            }.onSuccess {
                obtenerUsuario(detalle.email) // refrescar
                _error.value = null
            }.onFailure {
                _error.value = "No se pudo actualizar usuario"
            }
            _loading.value = false
        }
    }

    // ---------------------------------------------------------
    // 6) Eliminar usuario
    // ---------------------------------------------------------
    fun eliminarUsuario(email: String) {
        viewModelScope.launch {
            runCatching {
                _loading.value = true
                repo.eliminar(email)
            }.onSuccess {
                listarUsuarios()
            }.onFailure {
                _error.value = "No se pudo eliminar usuario"
            }
            _loading.value = false
        }
    }

}
