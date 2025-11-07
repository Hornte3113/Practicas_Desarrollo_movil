package com.alixmontesinos.zero.ui.screens

import androidx.compose.foundation.layout.*import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.alixmontesinos.zero.viewmodel.ThemeViewModel

import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ThemeScreen(vm: ThemeViewModel) {
    val isDark by vm.isDark.collectAsStateWithLifecycle()

    Scaffold(
        topBar = {

            CenterAlignedTopAppBar(title = { Text("Tema") })
        }
    ) { padding ->
        Row(
            modifier = Modifier
                .padding(padding)
                .padding(24.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text("Modo oscuro")
            Switch(
                checked = isDark,
                onCheckedChange = { vm.setDark(it) }
            )
        }
    }
}
