package com.alixmontesinos.aicatsapp.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.AsyncImage
import com.alixmontesinos.aicatsapp.data.model.CatDetails
import com.alixmontesinos.aicatsapp.viewmodel.DetailsViewModel
import com.alixmontesinos.aicatsapp.viewmodel.FavoritesViewModel
import kotlinx.coroutines.flow.collectLatest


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

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.surfaceVariant // Use a background color from the theme
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            contentAlignment = Alignment.Center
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

                    Card(
                        shape = MaterialTheme.shapes.medium,
                        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp),
                        modifier = Modifier.fillMaxWidth(),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                    ) {
                        Column(
                            modifier = Modifier.padding(24.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.Center
                        ) {
                            Text(
                                text = name,
                                style = MaterialTheme.typography.headlineLarge,
                                fontWeight = FontWeight.Bold
                            )

                            Spacer(modifier = Modifier.height(16.dp))

                            Card(
                                shape = MaterialTheme.shapes.medium,
                                elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
                            ) {
                                AsyncImage(
                                    model = d.imageUrl,
                                    contentDescription = name,
                                    modifier = Modifier.size(300.dp)
                                )
                            }

                            Spacer(modifier = Modifier.height(24.dp))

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

                            // A more prominent favorite button inspired by the reference design
                            if (isFavorite) {
                                OutlinedButton(
                                    onClick = { favoritesViewModel.removeFavorite(id) },
                                    shape = RoundedCornerShape(50), // For a pill shape
                                    colors = ButtonDefaults.outlinedButtonColors(contentColor = MaterialTheme.colorScheme.primary)
                                ) {
                                    Icon(Icons.Filled.Favorite, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                                    Spacer(Modifier.size(ButtonDefaults.IconSpacing))
                                    Text("Remove from Favorites")
                                }
                            } else {
                                Button(
                                    onClick = { favoritesViewModel.addFavorite(d, name) },
                                    shape = RoundedCornerShape(50) // For a pill shape
                                ) {
                                    Icon(Icons.Outlined.FavoriteBorder, contentDescription = null)
                                    Spacer(Modifier.size(ButtonDefaults.IconSpacing))
                                    Text("Add to Favorites")
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}