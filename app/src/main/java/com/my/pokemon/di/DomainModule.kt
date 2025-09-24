package com.my.pokemon.di

import com.my.domain.usecases.GetNextPage
import com.my.domain.utils.GetFilteredPokemonsByAttack
import com.my.domain.utils.GetFilteredPokemonsByDefense
import com.my.domain.utils.GetFilteredPokemonsByHp
import com.my.domain.utils.GetFilteredPokemonsByName
import com.my.domain.utils.GetFilteredPokemonsByType
import org.koin.dsl.module

val domainModule = module {

    factory<GetNextPage> {
        GetNextPage(pokemonRepository = get())
    }

    factory<GetFilteredPokemonsByHp> {
        GetFilteredPokemonsByHp()
    }

    factory<GetFilteredPokemonsByName> {
        GetFilteredPokemonsByName()
    }

    factory<GetFilteredPokemonsByType> {
        GetFilteredPokemonsByType()
    }

    factory<GetFilteredPokemonsByAttack> {
        GetFilteredPokemonsByAttack()
    }

    factory<GetFilteredPokemonsByDefense> {
        GetFilteredPokemonsByDefense()
    }
}