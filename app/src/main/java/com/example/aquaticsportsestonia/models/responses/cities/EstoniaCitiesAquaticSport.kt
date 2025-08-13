package com.example.aquaticsportsestonia.models.responses.cities

data class EstoniaCitiesAquaticSport(
    val city: String,
    val id: Int,
    val image_url: String,
    val sport_ids: List<Int>
)