package com.example.retrofityroom.data.remote.dto

import com.example.retrofityroom.domain.model.Pokemon

data class PokemonListResponse(
    val count: Int,
    val next: String?,
    val previous: String?,
    val results: List<PokemonBasicDto>
)

data class PokemonBasicDto(
    val name: String,
    val url: String
) {
    val id: Int get() = url.trimEnd('/').split('/').last().toIntOrNull() ?: 0

    fun toDomain() = Pokemon(
        id = id,
        name = name,
        url = url,
        spriteUrl = "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/$id.png"
    )
}
