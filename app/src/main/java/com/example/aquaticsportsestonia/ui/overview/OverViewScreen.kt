package com.example.aquaticsportsestonia.ui.overview

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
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
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.example.aquaticsportsestonia.models.responses.cities.AquaticSportSCitiesApiResponse
import com.example.aquaticsportsestonia.models.responses.cities.EstoniaCitiesAquaticSport
import com.example.aquaticsportsestonia.models.responses.sports.AquaticSportsApiResponse
import com.example.aquaticsportsestonia.models.responses.sports.AquaticSportsEstonia
import com.example.aquaticsportsestonia.sealed.UiState
import com.example.aquaticsportsestonia.ui.components.CityElement
import com.example.aquaticsportsestonia.ui.components.SportsElement

@Composable
fun OverViewScreen(
    modifier: Modifier = Modifier,
    onCityClick: (EstoniaCitiesAquaticSport) -> Unit = {},
    viewModel: OverViewViewModel = hiltViewModel()
){
    LaunchedEffect(key1 = Unit) {
        viewModel.fetchSports()
        viewModel.fetchCities()
    }

    val sportsUiState by viewModel.sportsState.collectAsState()
    val citiesUiState by viewModel.citiesState.collectAsState()

    Scaffold(modifier = modifier){ innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ){
            when(val currentState = sportsUiState){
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
            Spacer(Modifier.height(AquaticSportsDefaultPadding))
            when(val currentState = citiesUiState){
                is UiState.Loading -> {
                    CircularProgressIndicator()
                }
                is UiState.Success<AquaticSportSCitiesApiResponse> -> {
                    val citiesList = currentState.data.estonia_cities_aquatic_sports
                    if (citiesList.isEmpty()) {
                        Text("No Cities available.")
                    } else {
                        CitiesList(cities = citiesList,
                            onCityClick = { city ->
                                onCityClick(city)
                            })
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
        items(sports){ sport ->
            SportsElement(
                text = sport.sport,
                url = sport.image_url
            )
        }
    }
}

@Composable
fun CitiesList(
    cities : List<EstoniaCitiesAquaticSport>,
    modifier: Modifier = Modifier,
    onCityClick: (EstoniaCitiesAquaticSport) -> Unit = {}
) {
    LazyColumn(modifier = modifier) {
        items(cities){ city ->
            CityElement(
                modifier = modifier.clickable{
                    onCityClick(city)
                },
                text = city.city,
                url = city.image_url
            )
        }
    }
}

private val AquaticSportsDefaultPadding = 12.dp

