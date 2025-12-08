package com.alixmontesinos.aicatsapp.ui.screens



import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.AsyncImage
import com.alixmontesinos.aicatsapp.data.local.FavoriteCatEntity
import com.alixmontesinos.aicatsapp.viewmodel.FavoritesViewModel
import kotlinx.coroutines.flow.collectLatest
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.ui.graphics.Color


@Composable
fun FavoritesScreen(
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
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(16.dp))

        if (favorites.isEmpty()) {
            Text("No tienes gatitos favoritos todavía.")
        } else {
            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(favorites) { cat ->
                    FavoriteItem(
                        cat = cat,
                        onRemove = { favoritesViewModel.removeFavorite(cat.id) }
                    )
                }
            }
        }
    }
}

@Composable
fun FavoriteItem(
    cat: FavoriteCatEntity,
    onRemove: () -> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Row {
            AsyncImage(
                model = cat.imageUrl,
                contentDescription = cat.name,
                modifier = Modifier.size(80.dp)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Column {
                Text(text = cat.name, style = MaterialTheme.typography.titleMedium)
                Text(text = cat.theme, style = MaterialTheme.typography.bodySmall)
            }
        }

        IconButton(onClick = onRemove) {
            Icon(
                imageVector = Icons.Filled.Delete,
                contentDescription = "Eliminar favorito",
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(32.dp)
            )
        }

    }
}
