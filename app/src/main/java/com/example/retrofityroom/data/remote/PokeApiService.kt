package com.example.retrofityroom.data.remote

import com.example.retrofityroom.data.remote.dto.PokemonDetailDto
import com.example.retrofityroom.data.remote.dto.PokemonListResponse
import com.example.retrofityroom.data.remote.dto.TypeDetailResponse
import com.example.retrofityroom.data.remote.dto.TypeListResponse
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface PokeApiService {

    @GET("pokemon")
    suspend fun getPokemonList(
        @Query("limit") limit: Int = 20,
        @Query("offset") offset: Int = 0
    ): PokemonListResponse

    @GET("pokemon/{id}")
    suspend fun getPokemonDetail(@Path("id") id: Int): PokemonDetailDto

    @GET("type")
    suspend fun getTypeList(@Query("limit") limit: Int = 50): TypeListResponse

    @GET("type/{id}")
    suspend fun getTypeDetail(@Path("id") id: Int): TypeDetailResponse
}
