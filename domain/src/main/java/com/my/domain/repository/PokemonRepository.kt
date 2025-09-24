package com.my.domain.repository

import com.my.domain.models.Pokemon

interface PokemonRepository {

    suspend fun getNextPage(offset: Int, pageSize: Int): List<Pokemon>
}