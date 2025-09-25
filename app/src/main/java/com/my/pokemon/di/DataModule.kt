package com.my.pokemon.di

import com.my.data.repository.PokemonRepositoryImpl
import com.my.domain.repository.PokemonRepository
import org.koin.dsl.module

val dataModule = module {

    single<PokemonRepository> {
        PokemonRepositoryImpl(context = get())
    }
}