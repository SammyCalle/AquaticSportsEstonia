package com.example.aquaticsportsestonia.data

import com.example.aquaticsportsestonia.models.responses.cities.AquaticSportSCitiesApiResponse
import com.example.aquaticsportsestonia.models.responses.sports.AquaticSportsApiResponse
import retrofit2.http.GET

interface ApiService {

    @GET("aquatic_sports.json")
    suspend fun getSports(): AquaticSportsApiResponse

    @GET("estonia_cities_aquatic_sports.json")
    suspend fun getCities() : AquaticSportSCitiesApiResponse
}