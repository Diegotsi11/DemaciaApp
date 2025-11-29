package com.example.demaciaapp.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import androidx.navigation.NavType
import com.example.demaciaapp.ui.screens.PantallaSplash
import com.example.demaciaapp.ui.screens.PantallaLore
import com.example.demaciaapp.ui.screens.PantallaDetalleCampeon

@Composable
fun NavGraph(navController: NavHostController) {
    NavHost(
        navController = navController,
        startDestination = RutaNavegacion.PantallaSplash.ruta
    ) {
        // Pantalla Splash
        composable(route = RutaNavegacion.PantallaSplash.ruta) {
            PantallaSplash(
                onNavigateToLore = {
                    navController.navigate(RutaNavegacion.PantallaLore.ruta)
                }
            )
        }

        // Pantalla Lore de Demacia
        composable(route = RutaNavegacion.PantallaLore.ruta) {
            PantallaLore(
                onNavigateToCampeon = { campeonId ->
                    navController.navigate(RutaNavegacion.DetalleCampeon.crearRuta(campeonId))
                }
            )
        }

        // Pantalla Detalle de Campeón
        composable(
            route = RutaNavegacion.DetalleCampeon.ruta,
            arguments = listOf(
                navArgument("campeonId") { type = NavType.StringType }
            )
        ) { backStackEntry ->
            val campeonId = backStackEntry.arguments?.getString("campeonId") ?: ""
            PantallaDetalleCampeon(
                campeonId = campeonId,
                onNavigateBack = { navController.popBackStack() },
                onNavigateToCampeon = { id ->
                    navController.navigate(RutaNavegacion.DetalleCampeon.crearRuta(id))
                }
            )
        }
    }
}

