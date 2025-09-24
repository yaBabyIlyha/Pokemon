package com.my.pokemon.viemodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.my.domain.models.Pokemon
import com.my.domain.usecases.GetNextPage
import kotlinx.coroutines.launch

class MainViewModel(
    private val getNextPage: GetNextPage
): ViewModel() {

    private val _pokemonList = MutableLiveData<List<Pokemon>>(emptyList())
    val pokemonList: LiveData<List<Pokemon>> = _pokemonList

    private var currentOffset = 0
    private var pageSize = 20
    private var isLoading = false
    init {
        loadNextPage()
    }

    fun loadNextPage() {
        if (isLoading) return

        viewModelScope.launch {
            try {
                isLoading = true
                val newPokemons = getNextPage.execute(currentOffset, pageSize)
                _pokemonList.value = newPokemons
                currentOffset+=pageSize
            } catch (e: Exception) {
                println("ERROR: ${e.printStackTrace()}")
            } finally {
                isLoading = false
            }
        }

    }
}