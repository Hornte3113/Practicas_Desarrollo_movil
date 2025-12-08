package com.alixmontesinos.aicatsapp.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.alixmontesinos.aicatsapp.data.local.FavoriteCatEntity
import com.alixmontesinos.aicatsapp.util.Routes
import com.alixmontesinos.aicatsapp.viewmodel.FavoritesViewModel
import kotlinx.coroutines.flow.collectLatest

@Composable
fun FavoritesScreen(
    navController: NavController, // Added NavController
    favoritesViewModel: FavoritesViewModel = viewModel()
) {
    var favorites by remember { mutableStateOf<List<FavoriteCatEntity>>(emptyList()) }

    LaunchedEffect(Unit) {
        favoritesViewModel.getFavorites().collectLatest { list ->
            favorites = list
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            text = "Favoritos",
            style = MaterialTheme.typography.headlineMedium,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        if (favorites.isEmpty()) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Text("No tienes gatitos favoritos todavía.")
            }
        } else {
            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(favorites) { cat ->
                    FavoriteItem(
                        cat = cat,
                        onRemove = { favoritesViewModel.removeFavorite(cat.id) },
                        // Navigate to details screen on click
                        onClick = {
                            navController.navigate("${Routes.DETAILS}/${cat.id}/${cat.name}")
                        }
                    )
                }
            }
        }
    }
}

@Composable
fun FavoriteItem(
    cat: FavoriteCatEntity,
    onRemove: () -> Unit,
    onClick: () -> Unit // Added onClick lambda
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick), // Make the whole card clickable
        shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                AsyncImage(
                    model = cat.imageUrl,
                    contentDescription = cat.name,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .size(80.dp)
                        .clip(RoundedCornerShape(8.dp))
                )
                Spacer(modifier = Modifier.width(16.dp))
                Column {
                    Text(text = cat.name, style = MaterialTheme.typography.titleMedium)
                    Text(text = cat.theme, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
            }

            IconButton(onClick = onRemove) {
                Icon(
                    imageVector = Icons.Filled.Delete,
                    contentDescription = "Eliminar favorito",
                    tint = MaterialTheme.colorScheme.error
                )
            }
        }
    }
}
