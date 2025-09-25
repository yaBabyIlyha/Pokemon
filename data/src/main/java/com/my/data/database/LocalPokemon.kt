package com.my.data.database

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "pokemons")
data class LocalPokemon(
    @PrimaryKey val id: Int,
    @ColumnInfo("name") val name: String,
    @ColumnInfo("color") val color: String,
    @ColumnInfo("hp") val hp: Int,
    @ColumnInfo("attack") val attack: Int,
    @ColumnInfo("defence") val defence: Int,
    @ColumnInfo("typeList") val typeList: List<String>
)