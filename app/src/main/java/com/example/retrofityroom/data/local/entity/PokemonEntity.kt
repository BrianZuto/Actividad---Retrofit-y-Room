package com.example.retrofityroom.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.retrofityroom.domain.model.Pokemon
import com.example.retrofityroom.domain.model.PokemonDetail

@Entity(tableName = "pokemon")
data class PokemonEntity(
    @PrimaryKey val id: Int,
    val name: String,
    val url: String,
    val spriteUrl: String?,
    val height: Int?,
    val weight: Int?,
    val baseExperience: Int?,
    val types: List<String>,
    val abilities: List<String>,
    val stats: Map<String, Int>,
    val savedAt: Long = System.currentTimeMillis()
)

fun Pokemon.toEntity() = PokemonEntity(
    id = id,
    name = name,
    url = url,
    spriteUrl = spriteUrl,
    height = null,
    weight = null,
    baseExperience = null,
    types = emptyList(),
    abilities = emptyList(),
    stats = emptyMap()
)

fun PokemonDetail.toEntity() = PokemonEntity(
    id = id,
    name = name,
    url = "https://pokeapi.co/api/v2/pokemon/$id/",
    spriteUrl = spriteUrl,
    height = height,
    weight = weight,
    baseExperience = baseExperience,
    types = types,
    abilities = abilities,
    stats = stats
)

fun PokemonEntity.toDomain() = Pokemon(
    id = id,
    name = name,
    url = url,
    spriteUrl = spriteUrl
)

fun PokemonEntity.toDetailDomain(): PokemonDetail? {
    if (height == null || weight == null) return null
    return PokemonDetail(
        id = id,
        name = name,
        height = height,
        weight = weight,
        baseExperience = baseExperience,
        spriteUrl = spriteUrl,
        types = types,
        abilities = abilities,
        stats = stats
    )
}
