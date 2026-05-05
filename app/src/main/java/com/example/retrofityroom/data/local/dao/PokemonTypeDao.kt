package com.example.retrofityroom.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.retrofityroom.data.local.entity.PokemonTypeEntity

@Dao
interface PokemonTypeDao {

    @Query("SELECT * FROM pokemon_type ORDER BY id ASC")
    suspend fun getAll(): List<PokemonTypeEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(types: List<PokemonTypeEntity>)
}
