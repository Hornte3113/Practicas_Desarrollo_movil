package com.alixmontesinos.zero


import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.compose.rememberNavController
import com.alixmontesinos.zero.ui.navigation.AppNavHost
import com.alixmontesinos.zero.ui.theme.AppTheme
import com.alixmontesinos.zero.viewmodel.ThemeViewModel
import dagger.hilt.android.AndroidEntryPoint
import androidx.lifecycle.compose.collectAsStateWithLifecycle

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            val themeVm: ThemeViewModel = hiltViewModel()
            val isDark = themeVm.isDark.collectAsStateWithLifecycle().value

            AppTheme(darkTheme = isDark) {
                val nav = rememberNavController()
                AppNavHost(nav)
            }
        }
    }
}
