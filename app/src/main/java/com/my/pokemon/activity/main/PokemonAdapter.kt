package com.my.pokemon.activity.main

import android.graphics.Bitmap
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.bumptech.glide.load.engine.DiskCacheStrategy
import com.bumptech.glide.request.RequestOptions
import com.my.domain.models.Pokemon
import com.my.pokemon.R
import com.my.pokemon.databinding.ItemPokemonBinding

class PokemonAdapter(
    private val list: MutableList<Pokemon>, private val onLoadMore: () -> Unit
) : RecyclerView.Adapter<PokemonAdapter.PokemonViewHolder>() {

    class PokemonViewHolder(item: View) : RecyclerView.ViewHolder(item) {
        val binding = ItemPokemonBinding.bind(item)
        fun bind(pokemon: Pokemon) {
            binding.tvPokemonName.text = pokemon.name.replaceFirstChar { it.uppercase() }
            binding.cardView.setCardBackgroundColor(
                itemView.context.getColor(pokemon.getItemBackgroundColor())
            )

            Glide.with(itemView.context)
                .load("https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/${pokemon.id}.png")
                .apply(
                    RequestOptions().error(R.drawable.ic_launcher_foreground)
                        .placeholder(R.drawable.ic_launcher_background)
                        .diskCacheStrategy(DiskCacheStrategy.AUTOMATIC).skipMemoryCache(false)
                        .fitCenter().encodeFormat(Bitmap.CompressFormat.PNG).encodeQuality(100)
                ).into(binding.image)
        }

        private fun Pokemon.getItemBackgroundColor(): Int {
            return when (this.color) {
                "black" -> R.color.black
                "blue" -> R.color.blue
                "brown" -> R.color.brown
                "gray" -> R.color.gray
                "green" -> R.color.green
                "pink" -> R.color.pink
                "purple" -> R.color.purple
                "red" -> R.color.red
                "white" -> R.color.white
                "yellow" -> R.color.yellow
                else -> R.color.aquamarin
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PokemonViewHolder {
        val item = LayoutInflater.from(parent.context).inflate(R.layout.item_pokemon, parent, false)
        return PokemonViewHolder(item)
    }

    override fun getItemCount(): Int {
        return list.size
    }

    override fun onBindViewHolder(holder: PokemonViewHolder, position: Int) {
        holder.bind(list[position])
        if (position == list.size - 1) {
            println("Вызов функции onLoadMore")
            onLoadMore()
        }
    }

    fun addItems(newItems: List<Pokemon>) {
        val startPosition = list.size
        list.addAll(newItems)
        notifyItemRangeInserted(startPosition, newItems.size)
    }

}