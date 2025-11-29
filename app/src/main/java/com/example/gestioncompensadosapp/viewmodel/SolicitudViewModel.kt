package com.example.gestioncompensadosapp.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.gestioncompensadosapp.data.model.Solicitud
import com.example.gestioncompensadosapp.repository.SolicitudRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class SolicitudViewModel : ViewModel() {

    private val repo = SolicitudRepository()

    // Solicitudes del usuario
    private val _misSolicitudes = MutableStateFlow<List<Solicitud>>(emptyList())
    val misSolicitudes: StateFlow<List<Solicitud>> = _misSolicitudes

    // Solicitudes del sistema (ADMIN)
    private val _todas = MutableStateFlow<List<Solicitud>>(emptyList())
    val todas: StateFlow<List<Solicitud>> = _todas

    // Solicitud seleccionada (detalle)
    private val _detalle = MutableStateFlow<Solicitud?>(null)
    val detalle: StateFlow<Solicitud?> = _detalle

    private val _loading = MutableStateFlow(false)
    val loading: StateFlow<Boolean> = _loading

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error


    // ---------------------------------------------------------
    // 🔵 1) LISTAR TODAS LAS SOLICITUDES (ADMIN)
    // ---------------------------------------------------------
    fun listarTodas() {
        viewModelScope.launch {
            try {
                _loading.value = true
                val data = repo.listarTodas()
                _todas.value = data
                _error.value = null
            } catch (e: Exception) {
                e.printStackTrace()
                _error.value = "Error al listar todas las solicitudes"
            } finally {
                _loading.value = false
            }
        }
    }

    // ---------------------------------------------------------
    // 🔵 2) CARGAR MIS SOLICITUDES (usuario normal)
    // ---------------------------------------------------------
    fun cargarMisSolicitudes(email: String) {
        viewModelScope.launch {
            try {
                _loading.value = true
                val solicitudes = repo.misSolicitudes(email)
                _misSolicitudes.value = solicitudes
                _error.value = null
            } catch (e: Exception) {
                e.printStackTrace()
                _error.value = "Error al cargar solicitudes"
            } finally {
                _loading.value = false
            }
        }
    }

    // ---------------------------------------------------------
    // 🔵 3) CARGAR DETALLE POR ID (ADMIN o usuario)
    // ---------------------------------------------------------
    fun cargarDetalle(id: Long) {
        viewModelScope.launch {
            try {
                _loading.value = true
                val s = repo.obtenerPorId(id)
                _detalle.value = s
                _error.value = null
            } catch (e: Exception) {
                e.printStackTrace()
                _error.value = "No se pudo cargar el detalle"
            } finally {
                _loading.value = false
            }
        }
    }

    // ---------------------------------------------------------
    // 🔵 4) CREAR SOLICITUD
    // ---------------------------------------------------------
    fun crearSolicitud(s: Solicitud) {
        viewModelScope.launch {
            try {
                repo.crearSolicitud(s)
                _misSolicitudes.value = _misSolicitudes.value + s
            } catch (e: Exception) {
                e.printStackTrace()
                _error.value = "Error al crear solicitud"
            }
        }
    }

    // ---------------------------------------------------------
    // 🔵 5) APROBAR (ADMIN)
    // ---------------------------------------------------------
    fun aprobar(id: Long) {
        viewModelScope.launch {
            try {
                _loading.value = true
                repo.aprobar(id)

                _todas.value = _todas.value.map {
                    if (it.id == id) it.copy(estado = "APROBADO") else it
                }

            } catch (e: Exception) {
                e.printStackTrace()
                _error.value = "Error al aprobar"
            } finally {
                _loading.value = false
            }
        }
    }

    // ---------------------------------------------------------
    // 🔵 6) RECHAZAR (ADMIN)
    // ---------------------------------------------------------
    fun rechazar(id: Long) {
        viewModelScope.launch {
            try {
                _loading.value = true
                repo.rechazar(id)

                _todas.value = _todas.value.map {
                    if (it.id == id) it.copy(estado = "RECHAZADO") else it
                }

            } catch (e: Exception) {
                e.printStackTrace()
                _error.value = "Error al rechazar"
            } finally {
                _loading.value = false
            }
        }
    }

    // ---------------------------------------------------------
    // 🔵 7) ELIMINAR (ADMIN)
    // ---------------------------------------------------------
    fun eliminar(id: Long) {
        viewModelScope.launch {
            try {
                _loading.value = true
                repo.eliminar(id)

                _todas.value = _todas.value.filter { it.id != id }

            } catch (e: Exception) {
                e.printStackTrace()
                _error.value = "Error al eliminar"
            } finally {
                _loading.value = false
            }
        }
    }
}
