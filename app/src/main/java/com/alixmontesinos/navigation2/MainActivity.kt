package com.alixmontesinos.navigation2
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

import com.alixmontesinos.navigation2.presentation.NavManager.NavManager
import com.alixmontesinos.navigation2.presentation.components.CustomFloatingActionButton
import com.alixmontesinos.navigation2.presentation.components.CustomIconButton
import com.alixmontesinos.navigation2.presentation.components.CustomOutlinedButton
import com.alixmontesinos.navigation2.presentation.components.NormalButton
import com.alixmontesinos.navigation2.presentation.views.DetailsView
import com.alixmontesinos.navigation2.presentation.views.HomeView
import com.alixmontesinos.navigation2.ui.theme.ClaseActivityTheme


class MainActivity : ComponentActivity() {
    @OptIn(ExperimentalMaterial3Api::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {

            ClaseActivityTheme {
                NavManager()
            }
        }
    }
}
