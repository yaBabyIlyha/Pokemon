package com.my.pokemon.di

import com.my.pokemon.viemodel.MainViewModel
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.dsl.module

val appModule = module {
    viewModel<MainViewModel>{
        MainViewModel(
            getNextPage = get()
        )
    }
}