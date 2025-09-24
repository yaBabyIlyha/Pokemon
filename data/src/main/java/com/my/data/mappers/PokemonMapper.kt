package com.my.data.mappers

import com.my.data.models.NetworkPokemon
import com.my.data.models.NetworkPokemonColor
import com.my.data.models.PokemonsUrls
import com.my.data.models.StatItem
import com.my.data.models.TypeItem
import com.my.domain.models.Pokemon

class PokemonMapper {

    fun map(
        networkPokemon: NetworkPokemon,
        networkPokemonColor: NetworkPokemonColor
    ): Pokemon {
        return Pokemon(
            name = networkPokemon.forms.firstOrNull()?.name ?: "",
            color = networkPokemonColor.color.name,
            attack = getStat(networkPokemon.stats, "attack"),
            defence = getStat(networkPokemon.stats, "defense"),
            hp = getStat(networkPokemon.stats, "hp"),
            typeList = getTypes(networkPokemon.types),
            id = networkPokemon.id
        )
    }

    fun mapUrls(
        pokemonsUrls: PokemonsUrls
    ) : List<String> {
        return pokemonsUrls.resultList.map { it.url }
    }

    private fun getStat(stats: List<StatItem>, statName: String): Int {
        return stats.find { it.stat.name == statName }?.baseStat ?: 0
    }

    private fun getTypes(type: List<TypeItem>): List<String> {
        return type.map { it.type.name }
    }
}