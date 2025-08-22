package com.example.aquaticsportsestonia.ui.overview

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.aquaticsportsestonia.models.responses.sports.AquaticSportsApiResponse
import com.example.aquaticsportsestonia.models.responses.sports.AquaticSportsEstonia
import com.example.aquaticsportsestonia.ui.components.SportsElement
import com.example.aquaticsportsestonia.ui.theme.AquaticSportsEstoniaTheme

@Composable
fun OverViewScreen(
    modifier: Modifier = Modifier,
    viewModel: OverViewViewModel = viewModel()
){
    LaunchedEffect(key1 = Unit) {
        viewModel.fetchSports()
    }

    val uiState by viewModel.sportsState.collectAsState()

    Scaffold(modifier = Modifier){ innerPadding ->
        Box(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
        ){
            when(val currentState = uiState){
                is UiState.Loading -> {
                    CircularProgressIndicator()
                }
                is UiState.Success<AquaticSportsApiResponse> -> {
                    val sportsList = currentState.data.aquatic_sports_estonia
                    if (sportsList.isEmpty()) {
                        Text("No sports available.")
                    } else {
                        SportsList(sports = sportsList)
                    }
                }
                is UiState.Error -> {
                    Text("Error: ${currentState.message}")
                }
            }
        }
    }
}


@Composable
fun SportsList(
    sports : List<AquaticSportsEstonia>,
    modifier: Modifier = Modifier
){
    LazyRow(modifier = modifier) {
        items(sports){
            SportsElement(text = it.sport)
        }
    }
}
