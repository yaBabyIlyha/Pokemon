package com.my.data.models

import com.google.gson.annotations.SerializedName

data class NetworkPokemon(
    @SerializedName("id") val id: Int,
    @SerializedName("forms") val forms: List<Form>,
    @SerializedName("types") val types: List<TypeItem>,
    @SerializedName("stats") val stats: List<StatItem>
)

data class NetworkPokemonColor(
    @SerializedName("color") val color: Color
)

data class Color(
    @SerializedName("name") val name: String
)

data class Form(
    @SerializedName("name") val name: String
)

data class TypeItem(
    @SerializedName("type") val type: Type
)

data class Type(
    @SerializedName("name") val name: String
)

data class StatItem(
    @SerializedName("base_stat") val baseStat: Int,
    @SerializedName("stat") val stat: Stat
)

data class Stat(
    @SerializedName("name") val name: String,
)

data class PokemonsUrls(
    @SerializedName("results") val resultList: List<Result>
)

data class Result(
    @SerializedName("url") val url: String
)
