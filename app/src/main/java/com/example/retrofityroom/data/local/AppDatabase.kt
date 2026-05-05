package com.example.retrofityroom.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.example.retrofityroom.data.local.dao.PokemonDao
import com.example.retrofityroom.data.local.dao.PokemonTypeDao
import com.example.retrofityroom.data.local.entity.Converters
import com.example.retrofityroom.data.local.entity.PokemonEntity
import com.example.retrofityroom.data.local.entity.PokemonTypeEntity

@Database(
    entities = [PokemonEntity::class, PokemonTypeEntity::class],
    version = 1,
    exportSchema = false
)
@TypeConverters(Converters::class)
abstract class AppDatabase : RoomDatabase() {
    abstract fun pokemonDao(): PokemonDao
    abstract fun pokemonTypeDao(): PokemonTypeDao
}
