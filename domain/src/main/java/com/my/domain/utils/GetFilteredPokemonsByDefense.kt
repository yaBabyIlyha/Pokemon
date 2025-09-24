package com.my.domain.utils

import com.my.domain.models.Pokemon

class GetFilteredPokemonsByDefense {
    fun execute(pokemonList: List<Pokemon>): List<Pokemon> {
        return pokemonList.sortedBy { it.defence }
    }
}