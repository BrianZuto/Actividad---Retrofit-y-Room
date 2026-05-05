package com.example.retrofityroom.data.repository

import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import androidx.paging.map
import com.example.retrofityroom.data.local.dao.PokemonDao
import com.example.retrofityroom.data.local.dao.PokemonTypeDao
import com.example.retrofityroom.data.local.entity.toDetailDomain
import com.example.retrofityroom.data.local.entity.toDomain
import com.example.retrofityroom.data.local.entity.toEntity
import com.example.retrofityroom.data.remote.PokeApiService
import com.example.retrofityroom.data.remote.PokemonPagingSource
import com.example.retrofityroom.data.remote.TypePokemonPagingSource
import com.example.retrofityroom.domain.model.Pokemon
import com.example.retrofityroom.domain.model.PokemonDetail
import com.example.retrofityroom.domain.model.PokemonType
import com.example.retrofityroom.domain.repository.PokemonRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class PokemonRepositoryImpl @Inject constructor(
    private val apiService: PokeApiService,
    private val pokemonDao: PokemonDao,
    private val typeDao: PokemonTypeDao
) : PokemonRepository {

    override fun getPokemonPaginated(): Flow<PagingData<Pokemon>> =
        Pager(
            config = PagingConfig(pageSize = 20, enablePlaceholders = false),
            pagingSourceFactory = { PokemonPagingSource(apiService, pokemonDao) }
        ).flow

    override fun getPokemonByType(typeId: Int): Flow<PagingData<Pokemon>> =
        Pager(
            config = PagingConfig(pageSize = 20, enablePlaceholders = false),
            pagingSourceFactory = { TypePokemonPagingSource(apiService, typeId) }
        ).flow

    override fun getPokemonPaginatedOffline(query: String): Flow<PagingData<Pokemon>> =
        Pager(
            config = PagingConfig(pageSize = 20, enablePlaceholders = false),
            pagingSourceFactory = {
                if (query.isBlank()) pokemonDao.getAllPaginated()
                else pokemonDao.searchPaginated(query)
            }
        ).flow.map { pagingData -> pagingData.map { it.toDomain() } }

    override suspend fun getPokemonDetail(id: Int): PokemonDetail {
        val detail = apiService.getPokemonDetail(id).toDomain()
        pokemonDao.insertOrUpdate(detail.toEntity())
        return detail
    }

    override suspend fun getPokemonDetailFromRoom(id: Int): PokemonDetail? =
        pokemonDao.getById(id)?.toDetailDomain()

    override suspend fun getPokemonTypes(): List<PokemonType> {
        val types = apiService.getTypeList().toTypeList().filter { it.id <= 18 }
        typeDao.insertAll(types.map { it.toEntity() })
        return types
    }

    override suspend fun getPokemonTypesFromRoom(): List<PokemonType> =
        typeDao.getAll().map { it.toDomain() }
}
