package com.example.aquaticsportsestonia.di

import com.example.aquaticsportsestonia.data.Repository
import com.example.aquaticsportsestonia.data.SportsRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton


@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    @Singleton
    abstract fun bindSportsRepository(
        sportsRepositoryImpl: Repository
    ): SportsRepository
}