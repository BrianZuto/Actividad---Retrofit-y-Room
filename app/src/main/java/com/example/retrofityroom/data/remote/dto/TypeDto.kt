package com.example.retrofityroom.data.remote.dto

import com.example.retrofityroom.domain.model.Pokemon
import com.example.retrofityroom.domain.model.PokemonType

data class TypeListResponse(
    val count: Int,
    val results: List<NamedResourceDto>
) {
    fun toTypeList(): List<PokemonType> = results.mapNotNull { dto ->
        val id = dto.url.trimEnd('/').split('/').last().toIntOrNull() ?: return@mapNotNull null
        PokemonType(id = id, name = dto.name)
    }
}

data class TypeDetailResponse(
    val id: Int,
    val name: String,
    val pokemon: List<TypePokemonSlotDto>
)

data class TypePokemonSlotDto(
    val pokemon: NamedResourceDto,
    val slot: Int
) {
    fun toDomain(): Pokemon? {
        val id = pokemon.url.trimEnd('/').split('/').last().toIntOrNull() ?: return null
        return Pokemon(
            id = id,
            name = pokemon.name,
            url = pokemon.url,
            spriteUrl = "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/$id.png"
        )
    }
}
