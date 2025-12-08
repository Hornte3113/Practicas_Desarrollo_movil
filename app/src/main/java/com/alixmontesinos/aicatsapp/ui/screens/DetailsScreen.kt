package com.alixmontesinos.aicatsapp.ui.screens



import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage

@Composable
fun DetailsScreen(
    name: String,
    imageUrl: String
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text(
            text = name,
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(24.dp))

        AsyncImage(
            model = imageUrl,
            contentDescription = name,
            modifier = Modifier
                .size(300.dp)
        )

        Spacer(modifier = Modifier.height(24.dp))

        // Aquí luego pondremos el botón de ❤️ / basura con Room
        Button(onClick = { /* TODO: guardar en favoritos */ }) {
            Text("Agregar a favoritos")
        }
    }
}
