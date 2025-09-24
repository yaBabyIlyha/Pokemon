package com.my.domain.utils

import com.my.domain.models.Pokemon

class GetFilteredPokemonsByType {

    fun execute(pokemonsList: List<Pokemon>, typesList: List<String>): List<Pokemon> {
        return pokemonsList.filter { it.typeList.containsAll(typesList) }
    }
}