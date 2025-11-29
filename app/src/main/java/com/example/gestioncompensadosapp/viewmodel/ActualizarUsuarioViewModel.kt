package com.example.gestioncompensadosapp.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.gestioncompensadosapp.data.model.UsuarioDetalle
import com.example.gestioncompensadosapp.repository.UsuarioRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class ActualizarUsuarioViewModel(
    private val repo: UsuarioRepository = UsuarioRepository()
) : ViewModel() {

    private val _loading = MutableStateFlow(false)
    val loading: StateFlow<Boolean> = _loading

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error

    private val _estado = MutableStateFlow<Boolean?>(null)
    val estado: StateFlow<Boolean?> = _estado


    /**
     * 🔥 ACTUALIZA UN USUARIO POR EMAIL
     */
    fun actualizarUsuario(email: String, detalle: UsuarioDetalle) {
        viewModelScope.launch {
            _loading.value = true
            _error.value = null
            _estado.value = null

            runCatching {
                repo.actualizar(email, detalle)
            }.onSuccess {
                _estado.value = true  // éxito → navegar atrás
            }.onFailure { e ->
                _error.value = "Error al actualizar usuario"
                _estado.value = false
            }

            _loading.value = false
        }
    }
}
