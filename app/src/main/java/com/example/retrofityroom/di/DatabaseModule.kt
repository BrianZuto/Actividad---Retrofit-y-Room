package com.example.retrofityroom.di

import android.content.Context
import androidx.room.Room
import com.example.retrofityroom.data.local.AppDatabase
import com.example.retrofityroom.data.local.dao.PokemonDao
import com.example.retrofityroom.data.local.dao.PokemonTypeDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): AppDatabase =
        Room.databaseBuilder(context, AppDatabase::class.java, "pokemon_db")
            .build()

    @Provides
    @Singleton
    fun providePokemonDao(db: AppDatabase): PokemonDao = db.pokemonDao()

    @Provides
    @Singleton
    fun providePokemonTypeDao(db: AppDatabase): PokemonTypeDao = db.pokemonTypeDao()
}
