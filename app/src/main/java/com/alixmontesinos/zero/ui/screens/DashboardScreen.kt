package com.alixmontesinos.zero.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DashboardScreen(
    goToTheme: () -> Unit,
    goToForm: () -> Unit
) {
    Scaffold(
        topBar = {
            // Usa el nuevo componente aquí
            CenterAlignedTopAppBar(
                title = { Text("Dashboard") }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .padding(24.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Button(onClick = goToTheme, modifier = Modifier.fillMaxWidth()) {
                Text("Cambiar tema")
            }
            Spacer(Modifier.height(16.dp))
            Button(onClick = goToForm, modifier = Modifier.fillMaxWidth()) {
                Text("Formulario (ROOM)")
            }
        }
    }
}
