package com.my.pokemon.activity.main

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import com.my.pokemon.databinding.ActivityMainBinding
import com.my.pokemon.viemodel.MainViewModel
import org.koin.androidx.viewmodel.ext.android.viewModel

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private val vm by viewModel<MainViewModel>()
    private lateinit var adapter: PokemonAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        adapter = PokemonAdapter(mutableListOf()) {
            callNextPage()
        }
        binding.rcView.layoutManager = GridLayoutManager(this, 2)
        binding.rcView.adapter = adapter

        setUpObservers()
    }

    private fun setUpObservers() {
        vm.pokemonList.observe(this) { newPokemonsList ->
            if (newPokemonsList.isNotEmpty()) {
                adapter.addItems(newPokemonsList)
            }
        }
    }

    private fun callNextPage(){
        vm.loadNextPage()
    }
}