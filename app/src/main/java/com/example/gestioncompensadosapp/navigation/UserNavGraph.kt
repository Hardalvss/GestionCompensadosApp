package com.example.gestioncompensadosapp.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.gestioncompensadosapp.ui.screen.HomeScreen
import com.example.gestioncompensadosapp.ui.screen.PerfilScreen
import com.example.gestioncompensadosapp.ui.screen.CrearSolicitudScreen
import com.example.gestioncompensadosapp.ui.screen.SolicitudScreen
import com.example.gestioncompensadosapp.viewmodel.AuthViewModel
import com.example.gestioncompensadosapp.viewmodel.SolicitudViewModel

@Composable
fun UserNavGraph(
    navController: NavHostController,
    authViewModel: AuthViewModel,
    solicitudViewModel: SolicitudViewModel   // <-- YA NO SE CREA AQUÍ, VIENE DESDE ARRIBA
) {

    NavHost(
        navController = navController,
        startDestination = "home_user"
    ) {

        // HOME DE USUARIO NORMAL
        composable("home_user") {
            HomeScreen(
                navController = navController
            )
        }


        // PERFIL DEL USUARIO
        composable("perfil") {
            PerfilScreen(
                navController = navController,
                authViewModel = authViewModel
            )
        }

        // CREAR UNA SOLICITUD
        composable("crear_solicitud") {
            CrearSolicitudScreen(
                navController = navController,
                solicitudViewModel = solicitudViewModel
            )
        }

        // LISTAR MIS SOLICITUDES
        composable("mis_solicitudes") {
            SolicitudScreen(
                navController = navController,
                solicitudViewModel = solicitudViewModel
            )
        }
    }
}
