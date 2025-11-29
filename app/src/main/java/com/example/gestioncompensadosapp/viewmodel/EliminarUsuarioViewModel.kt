package com.example.gestioncompensadosapp.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.gestioncompensadosapp.repository.UsuarioRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class EliminarUsuarioViewModel(
    private val repo: UsuarioRepository = UsuarioRepository()
) : ViewModel() {

    private val _estado = MutableStateFlow<Boolean?>(null)
    val estado: StateFlow<Boolean?> = _estado

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error

    private val _loading = MutableStateFlow(false)
    val loading: StateFlow<Boolean> = _loading


    fun eliminarUsuario(email: String) {
        viewModelScope.launch {
            _loading.value = true

            try {
                repo.eliminar(email)
                _estado.value = true
                _error.value = null
            } catch (e: Exception) {
                _estado.value = false
                _error.value = "Error eliminando usuario: ${e.message}"
            }

            _loading.value = false
        }
    }


    // Para evitar que el estado quede pegado entre pantallas
    fun resetEstado() {
        _estado.value = null
    }
}
