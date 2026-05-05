package com.example.retrofityroom.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.retrofityroom.domain.model.PokemonType

@Entity(tableName = "pokemon_type")
data class PokemonTypeEntity(
    @PrimaryKey val id: Int,
    val name: String
)

fun PokemonType.toEntity() = PokemonTypeEntity(id = id, name = name)

fun PokemonTypeEntity.toDomain() = PokemonType(id = id, name = name)
