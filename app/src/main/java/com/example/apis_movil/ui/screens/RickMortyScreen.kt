package com.example.apis_movil.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.apis_movil.ui.components.CharacterCard
import com.example.apis_movil.ui.viewmodel.RickMortyViewModel
import com.example.apis_movil.ui.viewmodel.UiState

@Composable
fun RickMortyScreen(
    viewModel: RickMortyViewModel = viewModel()
) {
    val uiState by viewModel.characters.collectAsState()

    Column(modifier = Modifier.fillMaxSize()) {
        Text(
            text = "🛸 Rick & Morty Characters",
            style = MaterialTheme.typography.headlineMedium,
            modifier = Modifier.padding(16.dp)
        )

        when (val state = uiState) {
            is UiState.Loading -> {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    CircularProgressIndicator()
                }
            }
            is UiState.Success -> {
                LazyVerticalGrid(
                    columns = GridCells.Fixed(2),
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(8.dp)
                ) {
                    items(state.data) { character ->
                        CharacterCard(character = character)
                    }
                }
            }
            is UiState.Error -> {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(text = "😵 Error: ${state.message}", color = Color.Red)
                        Button(onClick = { viewModel.fetchCharacters() }) {
                            Text("Reintentar")
                        }
                    }
                }
            }
        }
    }
}
