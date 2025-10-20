package com.alixmontesinos.probando

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.alixmontesinos.probando.ViewModel.Counter

class MainActivity : ComponentActivity() {
    private val counterViewModel: Counter by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            CounterScreen(counterViewModel)
        }
    }
}

@Composable
fun CounterScreen(counterViewModel: Counter) {
    val count by counterViewModel.counter

    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(32.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(text = "Contador: $count")
            Spacer(modifier = Modifier.height(16.dp))


            Text(
                text = "Sumar (aplasta aqui)",
                modifier = Modifier.clickable(
                    indication = null,
                    interactionSource = remember { MutableInteractionSource() }
                ) {
                    counterViewModel.add()
                }
            )
        }
    }
}