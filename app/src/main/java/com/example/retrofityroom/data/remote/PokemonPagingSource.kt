package com.example.retrofityroom.data.remote

import androidx.paging.PagingSource
import androidx.paging.PagingState
import com.example.retrofityroom.data.local.dao.PokemonDao
import com.example.retrofityroom.data.local.entity.toEntity
import com.example.retrofityroom.domain.model.Pokemon

class PokemonPagingSource(
    private val apiService: PokeApiService,
    private val dao: PokemonDao
) : PagingSource<Int, Pokemon>() {

    override suspend fun load(params: LoadParams<Int>): LoadResult<Int, Pokemon> {
        val offset = params.key ?: 0
        return try {
            val response = apiService.getPokemonList(limit = params.loadSize, offset = offset)
            val pokemonList = response.results.map { it.toDomain() }
            dao.insertAll(pokemonList.map { it.toEntity() })
            LoadResult.Page(
                data = pokemonList,
                prevKey = if (offset == 0) null else offset - params.loadSize,
                nextKey = if (response.next == null) null else offset + params.loadSize
            )
        } catch (e: Exception) {
            LoadResult.Error(e)
        }
    }

    override fun getRefreshKey(state: PagingState<Int, Pokemon>): Int? =
        state.anchorPosition?.let { anchor ->
            state.closestPageToPosition(anchor)?.prevKey?.plus(state.config.pageSize)
                ?: state.closestPageToPosition(anchor)?.nextKey?.minus(state.config.pageSize)
        }
}
