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
            route = "${Routes.DETAILS}/{name}/{imageUrl}",
            arguments = listOf(
                navArgument("name") { type = NavType.StringType },
                navArgument("imageUrl") { type = NavType.StringType }
            )
        ) { backStackEntry ->
            val name = backStackEntry.arguments?.getString("name") ?: "Cat"
            val imageUrl = backStackEntry.arguments?.getString("imageUrl") ?: ""

            DetailsScreen(
                name = name,
                imageUrl = imageUrl
            )
        }
    }
}
