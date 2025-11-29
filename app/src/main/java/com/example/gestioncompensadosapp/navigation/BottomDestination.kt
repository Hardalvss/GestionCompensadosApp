package com.example.gestioncompensadosapp.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.ui.graphics.vector.ImageVector

enum class BottomDestination(
    val route: String,
    val label: String,
    val icon: ImageVector,
    val contentDescription: String
) {

    HOME(
        route = "home",
        label = "Inicio",
        icon = Icons.Default.Home,
        contentDescription = "Ir a inicio"
    ),

    SOLICITUDES(
        route = "solicitudes",
        label = "Solicitudes",
        icon = Icons.Default.List,
        contentDescription = "Ver solicitudes"
    ),

    PERFIL(
        route = "perfil",
        label = "Perfil",
        icon = Icons.Default.Person,
        contentDescription = "Ver perfil"
    );
}
