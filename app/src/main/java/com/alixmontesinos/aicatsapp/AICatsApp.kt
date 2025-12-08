package com.alixmontesinos.aicatsapp

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.alixmontesinos.aicatsapp.ui.screens.DetailsScreen
import com.alixmontesinos.aicatsapp.ui.screens.HomeScreen
import com.alixmontesinos.aicatsapp.ui.screens.SplashScreen
import com.alixmontesinos.aicatsapp.util.Routes
import com.alixmontesinos.aicatsapp.ui.screens.FavoritesScreen
import androidx.navigation.compose.composable
import androidx.navigation.navArgument

@Composable
fun AICatsApp() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Routes.SPLASH
    ) {
        composable(Routes.SPLASH) {
            SplashScreen(
                onTimeout = {
                    navController.navigate(Routes.HOME) {
                        popUpTo(Routes.SPLASH) { inclusive = true }
                    }
                }
            )
        }

        composable(Routes.HOME) {
            HomeScreen(navController = navController)
        }

        // details/{name}/{imageUrl}
        composable(
            route = "${Routes.DETAILS}/{id}/{name}",
            arguments = listOf(
                navArgument("id") { type = NavType.StringType },
                navArgument("name") { type = NavType.StringType }
            )
        ) { backStackEntry ->
            val id = backStackEntry.arguments?.getString("id") ?: ""
            val name = backStackEntry.arguments?.getString("name") ?: "Cat"

            DetailsScreen(
                id = id,
                name = name
            )
        }
        composable(Routes.FAVORITES) {
            FavoritesScreen(navController = navController)
        }

    }
}
