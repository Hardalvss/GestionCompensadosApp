package com.example.gestioncompensadosapp.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.gestioncompensadosapp.data.model.LoginRequest
import com.example.gestioncompensadosapp.data.model.RegisterRequest
import com.example.gestioncompensadosapp.data.model.Usuario
import com.example.gestioncompensadosapp.repository.AuthRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class AuthViewModel : ViewModel() {

    private val repo = AuthRepository()

    // TOKEN JWT DEL LOGIN
    private val _jwtToken = MutableStateFlow<String?>(null)
    val jwtToken: StateFlow<String?> = _jwtToken

    // ROL DEL USUARIO LOGUEADO
    private val _rol = MutableStateFlow<String?>(null)
    val rol: StateFlow<String?> = _rol

    // RESPUESTA LOGIN
    private val _loginResponse = MutableStateFlow<String?>(null)
    val loginResponse: StateFlow<String?> = _loginResponse

    // ERROR LOGIN
    private val _loginError = MutableStateFlow<String?>(null)
    val loginError: StateFlow<String?> = _loginError

    // RESPUESTA REGISTRO
    private val _registerResponse = MutableStateFlow<Usuario?>(null)
    val registerResponse: StateFlow<Usuario?> = _registerResponse


    /**
     * 🔐 LOGIN
     */
    fun login(email: String, password: String) {
        viewModelScope.launch {
            try {
                val response = repo.login(LoginRequest(email, password))

                // Guardar token
                _jwtToken.value = response.token

                // 🔥 NORMALIZAR ROL (EVITA ERRORES)
                _rol.value = response.rol?.uppercase()      // <---- AQUI ESTA LA SOLUCION

                // Login OK
                _loginResponse.value = response.token
                _loginError.value = null

            } catch (e: Exception) {
                e.printStackTrace()
                _loginError.value = "Credenciales incorrectas"
                _loginResponse.value = null
                _rol.value = null
            }
        }
    }


    /**
     * 📝 REGISTRO (solo admin)
     */
    fun register(email: String, password: String, rol: String) {
        viewModelScope.launch {
            try {
                val usuario = repo.register(RegisterRequest(email, password, rol))
                _registerResponse.value = usuario
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }


    /**
     * 🚪 LOGOUT
     */
    fun logout() {
        _jwtToken.value = null
        _rol.value = null
        _loginResponse.value = null
        _loginError.value = null
    }
}
