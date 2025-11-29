package com.example.gestioncompensadosapp.ui.screen

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.gestioncompensadosapp.navigation.Routes
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*

@Composable
fun HomeScreen(
    navController: NavController,
    modifier: Modifier = Modifier
) {

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text(
            text = "Bienvenido",
            style = MaterialTheme.typography.headlineMedium
        )

        // --------------------------------------------------------
        // Mi Perfil
        // --------------------------------------------------------
        HomeButton(
            text = "Mi Perfil",
            icon = Icons.Default.Person,
            onClick = { navController.navigate(Routes.Perfil.route) }
        )

        // --------------------------------------------------------
        // Nueva Solicitud
        // --------------------------------------------------------
        HomeButton(
            text = "Nueva Solicitud",
            icon = Icons.Default.AddCircle,
            onClick = { navController.navigate(Routes.CrearSolicitud.route) }
        )

        // --------------------------------------------------------
        // Mis Solicitudes
        // --------------------------------------------------------
        HomeButton(
            text = "Mis Solicitudes",
            icon = Icons.Default.List,
            onClick = { navController.navigate(Routes.MisSolicitudes.route) }
        )
    }
}

@Composable
fun HomeButton(
    text: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    onClick: () -> Unit
) {
    Button(
        onClick = onClick,
        shape = RoundedCornerShape(16.dp),
        modifier = Modifier
            .fillMaxWidth()
            .height(70.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Icon(imageVector = icon, contentDescription = text)
            Text(text)
        }
    }
}
