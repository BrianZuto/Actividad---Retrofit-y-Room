package com.example.retrofityroom.domain.repository

import androidx.paging.PagingData
import com.example.retrofityroom.domain.model.Pokemon
import com.example.retrofityroom.domain.model.PokemonDetail
import com.example.retrofityroom.domain.model.PokemonType
import kotlinx.coroutines.flow.Flow

interface PokemonRepository {
    fun getPokemonPaginated(): Flow<PagingData<Pokemon>>
    fun getPokemonByType(typeId: Int): Flow<PagingData<Pokemon>>
    fun getPokemonPaginatedOffline(query: String): Flow<PagingData<Pokemon>>
    suspend fun getPokemonDetail(id: Int): PokemonDetail
    suspend fun getPokemonDetailFromRoom(id: Int): PokemonDetail?
    suspend fun getPokemonTypes(): List<PokemonType>
    suspend fun getPokemonTypesFromRoom(): List<PokemonType>
}
