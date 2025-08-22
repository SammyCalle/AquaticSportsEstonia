package com.example.aquaticsportsestonia.di

import com.example.aquaticsportsestonia.data.ApiService
import com.example.aquaticsportsestonia.data.Repository
import com.example.aquaticsportsestonia.data.RetrofitConfiguration
import com.example.aquaticsportsestonia.data.SportsRepository
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import javax.inject.Singleton


@Module
@InstallIn(SingletonComponent::class)
object NetworkModule {

    @Provides
    @Singleton
    fun provideRetrofit(): Retrofit {
        return RetrofitConfiguration.retrofit
    }

    @Provides
    @Singleton
    fun provideApiService(retrofit: Retrofit): ApiService {
        return retrofit.create(ApiService::class.java)
    }

}