package com.example.aquaticsportsestonia.ui.singlecity

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.aquaticsportsestonia.data.SportsRepository
import com.example.aquaticsportsestonia.di.DefaultDispatcher
import com.example.aquaticsportsestonia.models.responses.sports.AquaticSportsEstonia
import com.example.aquaticsportsestonia.sealed.UiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import javax.inject.Inject

@HiltViewModel
class SingleCityViewModel @Inject constructor(
    private val sportsRepository: SportsRepository,
    @DefaultDispatcher private val defaultDispatcher: CoroutineDispatcher
) : ViewModel(){

    private val _sportsByIdState = MutableStateFlow<UiState<List<AquaticSportsEstonia>>>(UiState.Loading)
    val sportsByIdState: StateFlow<UiState<List<AquaticSportsEstonia>>> = _sportsByIdState

    fun fetchSportsById(ids : List<Int>) {
        viewModelScope.launch {
            try {
                val response = withContext(defaultDispatcher) {
                    sportsRepository.getSportById(ids)
                }
                _sportsByIdState.value = UiState.Success(response)
            }catch (e: Exception) {
                _sportsByIdState.value = UiState.Error(e.message ?: "Unknown error")
            }
        }
    }
}