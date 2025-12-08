package com.alixmontesinos.aicatsapp.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.AsyncImage
import com.alixmontesinos.aicatsapp.data.model.CatDetails
import com.alixmontesinos.aicatsapp.viewmodel.DetailsViewModel
import com.alixmontesinos.aicatsapp.viewmodel.FavoritesViewModel
import kotlinx.coroutines.flow.collectLatest
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.ui.graphics.Color


@Composable
fun DetailsScreen(
    id: String,
    name: String,
    detailsViewModel: DetailsViewModel = viewModel(),
    favoritesViewModel: FavoritesViewModel = viewModel()
) {
    val details by detailsViewModel.details.collectAsState()
    val isLoading by detailsViewModel.isLoading.collectAsState()
    val error by detailsViewModel.error.collectAsState()

    // estado local para saber si es favorito
    var isFavorite by remember { mutableStateOf(false) }

    // cargar detalles desde la API
    LaunchedEffect(id) {
        detailsViewModel.loadCatDetails(id)
    }

    // observar si es favorito en Room
    LaunchedEffect(id) {
        favoritesViewModel.isFavorite(id).collectLatest { fav ->
            isFavorite = fav
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        contentAlignment = Alignment.TopCenter
    ) {
        when {
            isLoading -> {
                CircularProgressIndicator()
            }

            error != null -> {
                Text(text = "Error: $error")
            }

            details != null -> {
                val d: CatDetails = details!!

                Column(
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = name,
                        style = MaterialTheme.typography.headlineMedium,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    AsyncImage(
                        model = d.imageUrl,
                        contentDescription = name,
                        modifier = Modifier.size(300.dp)
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    Text(
                        text = "Theme: ${d.theme}",
                        style = MaterialTheme.typography.titleMedium
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = d.description,
                        style = MaterialTheme.typography.bodyMedium
                    )

                    Spacer(modifier = Modifier.height(24.dp))

                    IconButton(
                        onClick = {
                            if (isFavorite) {
                                favoritesViewModel.removeFavorite(id)
                            } else {
                                favoritesViewModel.addFavorite(d, name)
                            }
                        }
                    ) {
                        Icon(
                            imageVector = if (isFavorite)
                                Icons.Filled.Favorite
                            else
                                Icons.Outlined.FavoriteBorder,
                            contentDescription = "Favorito",
                            tint = if (isFavorite) Color.Red else Color.Gray,
                            modifier = Modifier.size(48.dp)
                        )
                    }

                }
            }
        }
    }
}
