package com.example.aquaticsportsestonia.data

import com.example.aquaticsportsestonia.models.responses.cities.AquaticSportSCitiesApiResponse
import com.example.aquaticsportsestonia.models.responses.sports.AquaticSportsApiResponse
import javax.inject.Inject
import javax.inject.Singleton


interface SportsRepository {
    suspend fun getAllSports(): AquaticSportsApiResponse
    suspend fun getAllCities(): AquaticSportSCitiesApiResponse
}


@Singleton
class Repository @Inject constructor(
    private val apiService: ApiService
) : SportsRepository {
    override suspend fun getAllSports(): AquaticSportsApiResponse {
        return apiService.getSports()
    }

    override suspend fun getAllCities(): AquaticSportSCitiesApiResponse {
        return apiService.getCities()
    }


}