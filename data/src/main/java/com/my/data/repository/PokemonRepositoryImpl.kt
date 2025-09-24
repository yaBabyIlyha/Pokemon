package com.my.data.repository

import com.my.data.api.PokemonApi
import com.my.data.mappers.PokemonMapper
import com.my.data.retrofit.RetrofitApi
import com.my.domain.models.Pokemon
import com.my.domain.repository.PokemonRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.async
import kotlinx.coroutines.awaitAll
import kotlinx.coroutines.withContext

class PokemonRepositoryImpl : PokemonRepository {

    private val pokemonApi: PokemonApi by lazy {
        RetrofitApi().retrofit.create(PokemonApi::class.java)
    }

    private val mapper = PokemonMapper()

    override suspend fun getNextPage(offset: Int, pageSize: Int): List<Pokemon> {
        return withContext(Dispatchers.IO) {
            val pokemonsUrlList = mapper.mapUrls(pokemonApi.getPokemonsPaginated(offset, pageSize))
            val deferredList = pokemonsUrlList.map { url ->
                async {
                    val networkPokemon = pokemonApi.getPokemonByUrl(url)
                    val pokemonColor = pokemonApi.getPokemonColor(networkPokemon.id)
                    mapper.map(networkPokemon, pokemonColor)
                }
            }
            deferredList.awaitAll()
        }
    }
}