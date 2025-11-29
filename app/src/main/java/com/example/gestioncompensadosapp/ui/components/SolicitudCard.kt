package com.example.gestioncompensadosapp.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.gestioncompensadosapp.data.model.Solicitud

@Composable
fun SolicitudCard(solicitud: Solicitud) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {

            Text(
                text = solicitud.tipo ?: "-",
                style = MaterialTheme.typography.titleMedium
            )

            Text(
                text = "Estado: ${solicitud.estado ?: "-"}"
            )

            solicitud.horas?.let {
                Text("Horas: $it")
            }

            Text("Días solicitados: ${solicitud.diasSolicitados}")

            solicitud.fechaInicio?.let {
                Text("Inicio: $it")
            }

            solicitud.fechaFin?.let {
                Text("Fin: $it")
            }
        }
    }
}
