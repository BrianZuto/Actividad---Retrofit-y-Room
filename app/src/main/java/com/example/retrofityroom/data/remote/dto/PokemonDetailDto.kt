package com.example.retrofityroom.data.remote.dto

import com.google.gson.annotations.SerializedName
import com.example.retrofityroom.domain.model.PokemonDetail

data class PokemonDetailDto(
    val id: Int,
    val name: String,
    val height: Int,
    val weight: Int,
    @SerializedName("base_experience") val baseExperience: Int?,
    val sprites: SpritesDto,
    val types: List<PokemonTypeSlotDto>,
    val abilities: List<PokemonAbilitySlotDto>,
    val stats: List<PokemonStatSlotDto>
) {
    fun toDomain() = PokemonDetail(
        id = id,
        name = name,
        height = height,
        weight = weight,
        baseExperience = baseExperience,
        spriteUrl = sprites.frontDefault,
        types = types.sortedBy { it.slot }.map { it.type.name },
        abilities = abilities.map { it.ability.name },
        stats = stats.associate { it.stat.name to it.baseStat }
    )
}

data class SpritesDto(
    @SerializedName("front_default") val frontDefault: String?
)

data class PokemonTypeSlotDto(
    val slot: Int,
    val type: NamedResourceDto
)

data class PokemonAbilitySlotDto(
    val ability: NamedResourceDto,
    @SerializedName("is_hidden") val isHidden: Boolean
)

data class PokemonStatSlotDto(
    @SerializedName("base_stat") val baseStat: Int,
    val stat: NamedResourceDto
)
