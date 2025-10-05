package com.example.aquaticsportsestonia.data

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitConfiguration {

    val retrofit: Retrofit = Retrofit.Builder()
        .baseUrl("https://raw.githubusercontent.com/SammyCalle/AquaticSportsEstoniaJsons/refs/heads/main/")
        .addConverterFactory(GsonConverterFactory.create())
        .build()
}