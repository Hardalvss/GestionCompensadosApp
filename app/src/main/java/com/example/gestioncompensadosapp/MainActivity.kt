package com.example.gestioncompensadosapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.gestioncompensadosapp.navigation.AppNavGraph
import com.example.gestioncompensadosapp.ui.components.BottomNavBar
import com.example.gestioncompensadosapp.ui.theme.GestionCompensadosAppTheme
import com.example.gestioncompensadosapp.viewmodel.AuthViewModel
import com.example.gestioncompensadosapp.viewmodel.UsuarioViewModel

class MainActivity : ComponentActivity() {

    private val authViewModel: AuthViewModel by viewModels()
    private val usuarioViewModel: UsuarioViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            GestionCompensadosAppTheme {

                val navController = rememberNavController()
                val backStackEntry by navController.currentBackStackEntryAsState()
                val currentRoute = backStackEntry?.destination?.route

                Scaffold(
                    bottomBar = {

                        // 🔥 Rutas donde NO se muestra el BottomBar
                        val hideBottomBar =
                            currentRoute == "login" ||
                                    currentRoute == "register" ||
                                    currentRoute == "redirect" ||
                                    currentRoute == "admin_graph" ||
                                    (currentRoute?.startsWith("admin_") == true) ||
                                    currentRoute == "user_graph"

                        if (!hideBottomBar) {
                            BottomNavBar(
                                currentRoute = currentRoute ?: "",
                                onNavigate = { route ->
                                    navController.navigate(route) {
                                        launchSingleTop = true
                                        popUpTo("home_user") { inclusive = false }
                                    }
                                }
                            )
                        }
                    }
                ) { padding ->

                    // 🔥 CORRECCIÓN: Aplicar padding al contenido
                    AppNavGraph(
                        navController = navController,
                        authViewModel = authViewModel,
                        modifier = Modifier.padding(padding)
                    )
                }
            }
        }
    }
}
