package com.example.venduni.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.venduni.ui.screens.PantallaDetalle
import com.example.venduni.ui.screens.PantallaFormulario
import com.example.venduni.ui.screens.PantallaInicio
import com.example.venduni.viewmodel.ProductoViewModel

/**
 * Nombres de las rutas (pantallas) de la app.
 */
object Rutas {
    const val INICIO = "inicio"
    const val FORMULARIO = "formulario?productoId={productoId}"
    const val DETALLE = "detalle/{productoId}"

    // productoId = 0 -> nuevo producto
    fun formulario(productoId: Int = 0) = "formulario?productoId=$productoId"
    fun detalle(productoId: Int) = "detalle/$productoId"
}

/**
 * Mapa de navegación: aquí se decide qué pantalla se muestra en cada ruta.
 */
@Composable
fun NavegacionVendUni() {
    val navController = rememberNavController()
    // Un solo ViewModel compartido por todas las pantallas
    val productoViewModel: ProductoViewModel = viewModel()

    NavHost(navController = navController, startDestination = Rutas.INICIO) {

        composable(Rutas.INICIO) {
            val productos by productoViewModel.productos.collectAsState()
            PantallaInicio(
                productos = productos,
                onAgregarClick = { navController.navigate(Rutas.formulario()) },
                onProductoClick = { productoId -> navController.navigate(Rutas.detalle(productoId)) }
            )
        }

        composable(
            route = Rutas.FORMULARIO,
            arguments = listOf(
                navArgument("productoId") {
                    type = NavType.IntType
                    defaultValue = 0
                }
            )
        ) { entrada ->
            val productoId = entrada.arguments?.getInt("productoId") ?: 0
            PantallaFormulario(
                productoId = productoId,
                productoViewModel = productoViewModel,
                onRegresar = { navController.popBackStack() }
            )
        }

        composable(
            route = Rutas.DETALLE,
            arguments = listOf(navArgument("productoId") { type = NavType.IntType })
        ) { entrada ->
            val productoId = entrada.arguments?.getInt("productoId") ?: 0
            PantallaDetalle(
                productoId = productoId,
                productoViewModel = productoViewModel,
                onRegresar = { navController.popBackStack() },
                onEditar = { id -> navController.navigate(Rutas.formulario(id)) }
            )
        }
    }
}
