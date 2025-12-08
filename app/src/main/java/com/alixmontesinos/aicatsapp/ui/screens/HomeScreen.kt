package com.alixmontesinos.aicatsapp.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.alixmontesinos.aicatsapp.ui.components.CatCard
import com.alixmontesinos.aicatsapp.viewmodel.HomeViewModel

import androidx.navigation.NavController
import android.net.Uri
import com.alixmontesinos.aicatsapp.util.Routes


@Composable
fun HomeScreen(
    navController: NavController,
    viewModel: HomeViewModel = viewModel()
) {
    var searchText by remember { mutableStateOf("") }

    val cats by viewModel.cats.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()
    val error by viewModel.error.collectAsState()

    // Cargar algo inicial al entrar (por ejemplo "cat")
    LaunchedEffect(Unit) {
        viewModel.searchCats("cat")
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        Text(
            text = "Buscar gatitos",
            style = MaterialTheme.typography.titleLarge
        )
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.End
        ) {
            Button(onClick = { navController.navigate(Routes.FAVORITES) }) {
                Text("Favoritos")
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        Spacer(modifier = Modifier.height(8.dp))

        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            OutlinedTextField(
                value = searchText,
                onValueChange = { searchText = it },
                modifier = Modifier.weight(1f),
                placeholder = { Text("Buscar...") }
            )

            Spacer(modifier = Modifier.width(8.dp))

            Button(
                onClick = {
                    val query = if (searchText.isBlank()) "cat" else searchText
                    viewModel.searchCats(query)
                }
            ) {
                Text("Buscar")
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        when {
            isLoading -> {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator()
                }
            }

            error != null -> {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Text(text = "Error: $error")
                }
            }

            cats.isEmpty() -> {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Text("No se encontraron gatitos :(")
                }
            }

            else -> {
                LazyVerticalGrid(
                    columns = GridCells.Fixed(2),
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    modifier = Modifier.fillMaxSize()
                ) {
                    items(cats) { cat ->
                        CatCard(
                            name = cat.name,
                            imageUrl = cat.imageUrl,
                            modifier = Modifier.height(170.dp),
                            onClick = {
                                val encodedId = Uri.encode(cat.id)
                                val encodedName = Uri.encode(cat.name)

                                navController.navigate(
                                    "${Routes.DETAILS}/$encodedId/$encodedName"
                                )
                            }
                        )
                    }

                }
            }
        }
    }
}
