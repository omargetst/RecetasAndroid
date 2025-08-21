@file:OptIn(kotlinx.serialization.InternalSerializationApi::class)
package com.example.recetasapp.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.example.recetasapp.ui.screens.DetailScreen
import com.example.recetasapp.ui.screens.MainScreen
import kotlinx.serialization.Serializable

@Serializable
object Home

@Serializable
data class Detail(val recetaId: Long)


@Composable
fun AppNavHost(
    modifier: Modifier = Modifier,
    navController: NavHostController = rememberNavController()
) {
    NavHost(
        navController = navController,
        startDestination = Home,
        modifier = modifier
    ) {
        composable<Home> {
            MainScreen(
                onRecetaClick = { id ->
                    navController.navigate(Detail(recetaId = id))
                }
            )
        }
        composable<Detail> { backStackEntry ->
            val detail = backStackEntry.toRoute<Detail>()
            DetailScreen(
                recetaId = detail.recetaId,
                onBackClick = { navController.popBackStack() }
            )
        }
    }
}