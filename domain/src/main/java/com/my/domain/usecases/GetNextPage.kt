package com.my.domain.usecases

import com.my.domain.models.Pokemon
import com.my.domain.repository.PokemonRepository

class GetNextPage(
    private val pokemonRepository: PokemonRepository
) {
    suspend fun execute(offset: Int, pageSize: Int): List<Pokemon> {
        return pokemonRepository.getNextPage(offset, pageSize)
    }
}