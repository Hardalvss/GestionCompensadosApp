package com.example.gestioncompensadosapp.ui.screen

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.gestioncompensadosapp.viewmodel.AuthViewModel
import com.example.gestioncompensadosapp.viewmodel.SolicitudViewModel
import com.example.gestioncompensadosapp.utils.JwtUtils
import com.example.gestioncompensadosapp.data.model.Solicitud
import kotlinx.coroutines.launch

@Composable
fun CrearSolicitudScreen(
    navController: NavController,
    solicitudViewModel: SolicitudViewModel,
    modifier: Modifier = Modifier
) {
    // 🔥 Obtenemos AuthViewModel desde aquí (no se pasa por parámetros)
    val authViewModel: AuthViewModel = viewModel()

    val snackbarHost = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()

    var tipo by remember { mutableStateOf("COMPENSADO") }
    var fechaInicio by remember { mutableStateOf("") }
    var fechaFin by remember { mutableStateOf("") }
    var horas by remember { mutableStateOf("") }
    var mensajeError by remember { mutableStateOf("") }

    val token by authViewModel.jwtToken.collectAsState()
    val email = JwtUtils.getEmailFromToken(token ?: "")

    Scaffold(
        snackbarHost = { SnackbarHost(snackbarHost) }
    ) { padding ->

        Column(
            modifier = modifier
                .fillMaxSize()
                .padding(padding)
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {

            Text(
                text = "Crear Solicitud",
                style = MaterialTheme.typography.headlineMedium
            )

            // ---- TIPO DE SOLICITUD ----
            Text("Tipo de solicitud")
            TipoSolicitudSelector(
                tipoSeleccionado = tipo,
                onTipoSeleccionado = { tipo = it }
            )

            // ---- FECHA INICIO ----
            OutlinedTextField(
                value = fechaInicio,
                onValueChange = { fechaInicio = it },
                label = { Text("Fecha Inicio (YYYY-MM-DD)") },
                modifier = Modifier.fillMaxWidth()
            )

            // ---- FECHA FIN SOLO PARA VACACIONES ----
            if (tipo == "VACACIONES") {
                OutlinedTextField(
                    value = fechaFin,
                    onValueChange = { fechaFin = it },
                    label = { Text("Fecha Fin (YYYY-MM-DD)") },
                    modifier = Modifier.fillMaxWidth()
                )
            }

            // ---- HORAS SOLO PARA COMPENSADO ----
            if (tipo == "COMPENSADO") {
                OutlinedTextField(
                    value = horas,
                    onValueChange = { horas = it },
                    label = { Text("Horas") },
                    modifier = Modifier.fillMaxWidth()
                )
            }

            if (mensajeError.isNotEmpty()) {
                Text(
                    text = mensajeError,
                    color = MaterialTheme.colorScheme.error
                )
            }

            Button(
                onClick = {
                    mensajeError = validarSolicitud(tipo, fechaInicio, fechaFin, horas)

                    if (mensajeError.isEmpty() && email != null) {

                        val solicitud = Solicitud(
                            id = null,
                            emailUsuario = email,
                            tipo = tipo,
                            motivo = "Solicitud generada desde app",
                            fechaInicio = fechaInicio,
                            fechaFin = if (tipo == "VACACIONES") fechaFin else null,
                            horas = if (tipo == "COMPENSADO") horas.toInt() else null,
                            diasSolicitados = if (tipo == "VACACIONES") {
                                calcularDias(fechaInicio, fechaFin)
                            } else 0,
                            estado = "PENDIENTE"
                        )

                        solicitudViewModel.crearSolicitud(solicitud)

                        scope.launch {
                            snackbarHost.showSnackbar("Solicitud ingresada correctamente")
                            navController.popBackStack()
                        }
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Enviar Solicitud")
            }
        }
    }
}

@Composable
fun TipoSolicitudSelector(
    tipoSeleccionado: String,
    onTipoSeleccionado: (String) -> Unit
) {
    val opciones = listOf("COMPENSADO", "VACACIONES", "PERMISO")

    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        opciones.forEach { tipo ->
            FilterChip(
                selected = tipoSeleccionado == tipo,
                onClick = { onTipoSeleccionado(tipo) },
                label = { Text(tipo) }
            )
        }
    }
}

fun validarSolicitud(
    tipo: String,
    fechaInicio: String,
    fechaFin: String,
    horas: String
): String {
    if (fechaInicio.isBlank()) return "Debes ingresar fecha de inicio"

    if (tipo == "VACACIONES" && fechaFin.isBlank())
        return "Debes ingresar fecha fin para vacaciones"

    if (tipo == "COMPENSADO" &&
        (horas.isBlank() || horas.toIntOrNull() == null || horas.toInt() <= 0)
    ) return "Debes ingresar horas válidas"

    return ""
}

@RequiresApi(Build.VERSION_CODES.O)
fun calcularDias(inicio: String, fin: String): Int {
    return try {
        val di = java.time.LocalDate.parse(inicio)
        val df = java.time.LocalDate.parse(fin)
        java.time.temporal.ChronoUnit.DAYS.between(di, df).toInt()
    } catch (e: Exception) {
        0
    }
}
