package com.my.data.api

import com.my.data.models.NetworkPokemon
import com.my.data.models.NetworkPokemonColor
import com.my.data.models.PokemonsUrls
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query
import retrofit2.http.Url

interface PokemonApi {

    @GET("pokemon")
    suspend fun getPokemonsPaginated(
        @Query("offset") offset: Int,
        @Query("limit") limit: Int = 20
    ): PokemonsUrls

    @GET
    suspend fun getPokemonByUrl(@Url pokemonUrl: String): NetworkPokemon

    @GET("pokemon-species/{id}")
    suspend fun getPokemonColor(@Path("id") pokemonId: Int): NetworkPokemonColor
}