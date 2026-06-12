package com.example.apis_movil.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.apis_movil.ui.components.DogCard
import com.example.apis_movil.ui.viewmodel.DogViewModel
import com.example.apis_movil.ui.viewmodel.UiState

@Composable
fun DogScreen(
    viewModel: DogViewModel = viewModel()
) {
    val uiState by viewModel.dogImage.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "🐶 Random Dogs",
            style = MaterialTheme.typography.headlineMedium,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        when (val state = uiState) {
            is UiState.Loading -> {
                Box(modifier = Modifier.weight(1f), contentAlignment = Alignment.Center) {
                    CircularProgressIndicator()
                }
            }
            is UiState.Success -> {
                Box(modifier = Modifier.weight(1f), contentAlignment = Alignment.Center) {
                    DogCard(dogResponse = state.data)
                }
            }
            is UiState.Error -> {
                Box(modifier = Modifier.weight(1f), contentAlignment = Alignment.Center) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(text = "😵 Error: ${state.message}", color = Color.Red)
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = { viewModel.fetchRandomDog() },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("¡Otro perrito!")
        }
    }
}
