package com.example.retrofityroom.data.remote

import androidx.paging.PagingSource
import androidx.paging.PagingState
import com.example.retrofityroom.domain.model.Pokemon

class TypePokemonPagingSource(
    private val apiService: PokeApiService,
    private val typeId: Int
) : PagingSource<Int, Pokemon>() {

    // Cacheamos la lista completa del tipo para evitar múltiples llamadas a la API
    private var cachedList: List<Pokemon>? = null

    override suspend fun load(params: LoadParams<Int>): LoadResult<Int, Pokemon> {
        val page = params.key ?: 0
        return try {
            if (cachedList == null) {
                cachedList = apiService.getTypeDetail(typeId)
                    .pokemon
                    .mapNotNull { it.toDomain() }
            }
            val all = cachedList!!
            val pageSize = params.loadSize
            val start = page * pageSize
            val end = minOf(start + pageSize, all.size)
            LoadResult.Page(
                data = if (start < all.size) all.subList(start, end) else emptyList(),
                prevKey = if (page == 0) null else page - 1,
                nextKey = if (end >= all.size) null else page + 1
            )
        } catch (e: Exception) {
            LoadResult.Error(e)
        }
    }

    override fun getRefreshKey(state: PagingState<Int, Pokemon>): Int? = null
}
