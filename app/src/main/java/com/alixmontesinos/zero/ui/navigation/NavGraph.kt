package com.alixmontesinos.zero.ui.navigation

import androidx.compose.runtime.Composable
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.alixmontesinos.zero.ui.screens.DashboardScreen
import com.alixmontesinos.zero.ui.screens.FormScreen
import com.alixmontesinos.zero.ui.screens.ThemeScreen

object Routes {
    const val Dashboard = "dashboard"
    const val Theme = "theme"
    const val Form = "form"
}

@Composable
fun AppNavHost(nav: NavHostController) {
    NavHost(navController = nav, startDestination = Routes.Dashboard) {
        composable(Routes.Dashboard) {
            DashboardScreen(
                goToTheme = { nav.navigate(Routes.Theme) },
                goToForm  = { nav.navigate(Routes.Form) }
            )
        }
        composable(Routes.Theme) {
            ThemeScreen(vm = hiltViewModel(), navController = nav)
        }
        composable(Routes.Form) {
            FormScreen(vm = hiltViewModel(), navController = nav)
        }
    }
}
