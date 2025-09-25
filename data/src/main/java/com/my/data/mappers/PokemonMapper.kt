package com.my.data.mappers

import com.my.data.database.LocalPokemon
import com.my.data.models.NetworkPokemon
import com.my.data.models.NetworkPokemonColor
import com.my.data.models.PokemonsUrls
import com.my.data.models.StatItem
import com.my.data.models.TypeItem
import com.my.domain.models.Pokemon

class PokemonMapper {

    fun mapFromNetworkToDomainModel(
        networkPokemon: NetworkPokemon, networkPokemonColor: NetworkPokemonColor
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

    fun mapFromNetworkToLocalModel(
        networkPokemon: NetworkPokemon, networkPokemonColor: NetworkPokemonColor
    ): LocalPokemon {
        return LocalPokemon(
            id = networkPokemon.id,
            name = networkPokemon.forms.firstOrNull()!!.name,
            color = networkPokemonColor.color.name,
            hp = getStat(networkPokemon.stats, "hp"),
            attack = getStat(networkPokemon.stats, "attack"),
            defence = getStat(networkPokemon.stats, "defense"),
            typeList = getTypes(networkPokemon.types)
        )
    }

    fun mapFromLocalToDomain(
        localPokemon: LocalPokemon?
    ): Pokemon {
        return Pokemon(
            id = localPokemon!!.id,
            name = localPokemon.name,
            color = localPokemon.color,
            attack = localPokemon.attack,
            defence = localPokemon.defence,
            hp = localPokemon.hp,
            typeList = localPokemon.typeList
        )
    }

    fun mapUrls(
        pokemonsUrls: PokemonsUrls
    ): List<String> {
        return pokemonsUrls.resultList.map { it.url }
    }

    private fun getStat(stats: List<StatItem>, statName: String): Int {
        return stats.find { it.stat.name == statName }?.baseStat ?: 0
    }

    private fun getTypes(type: List<TypeItem>): List<String> {
        return type.map { it.type.name }
    }
}