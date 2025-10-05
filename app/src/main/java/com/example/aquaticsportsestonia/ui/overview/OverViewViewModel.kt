package com.example.aquaticsportsestonia.ui.overview

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.aquaticsportsestonia.data.SportsRepository
import com.example.aquaticsportsestonia.di.DefaultDispatcher
import com.example.aquaticsportsestonia.models.responses.cities.AquaticSportSCitiesApiResponse
import com.example.aquaticsportsestonia.models.responses.sports.AquaticSportsApiResponse
import com.example.aquaticsportsestonia.sealed.UiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import javax.inject.Inject

@HiltViewModel
class OverViewViewModel @Inject constructor(
    private val sportsRepository: SportsRepository,
    @DefaultDispatcher private val defaultDispatcher: CoroutineDispatcher
) : ViewModel() {

    private val _sportsState = MutableStateFlow<UiState<AquaticSportsApiResponse>>(UiState.Loading)
    val sportsState: StateFlow<UiState<AquaticSportsApiResponse>> = _sportsState

    private val _citiesState = MutableStateFlow<UiState<AquaticSportSCitiesApiResponse>>(UiState.Loading)
    val citiesState: StateFlow<UiState<AquaticSportSCitiesApiResponse>> = _citiesState

    fun fetchSports() {
        viewModelScope.launch {
            try {
                val response = withContext(defaultDispatcher) {
                    sportsRepository.getAllSports()
                }
                _sportsState.value = UiState.Success(response)
            } catch (e: Exception) {
                _sportsState.value = UiState.Error(e.message ?: "Unknown error")
            }
        }
    }

    fun fetchCities() {
        viewModelScope.launch {
            try {
                val response = withContext(defaultDispatcher) {
                    sportsRepository.getAllCities()
                }
                _citiesState.value = UiState.Success(response)
            } catch (e: Exception) {
                _citiesState.value = UiState.Error(e.message ?: "Unknown error")

            }
        }
    }
}

