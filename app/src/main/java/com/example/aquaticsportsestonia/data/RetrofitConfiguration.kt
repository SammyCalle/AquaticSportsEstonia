package com.example.aquaticsportsestonia.data

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitConfiguration {

    val retrofit = Retrofit.Builder()
        .baseUrl("https://github.com/SammyCalle/AquaticSportsEstoniaJsons/blob/main/")
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    val service = retrofit.create(ApiService::class.java)

}