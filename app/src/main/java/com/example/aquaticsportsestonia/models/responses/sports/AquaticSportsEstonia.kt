package com.example.aquaticsportsestonia.models.responses.sports

data class AquaticSportsEstonia(
    val estonian: String,
    val id: Int,
    val image_url: String,
    val notes: Notes,
    val sport: String
)