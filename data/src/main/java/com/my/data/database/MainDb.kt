package com.my.data.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.my.data.mappers.Converters

@Database(entities = [LocalPokemon::class], version = 1)
@TypeConverters(Converters::class)
abstract class MainDb : RoomDatabase() {

    abstract fun getDao(): PokemonDao

    companion object {
        fun getDb(context: Context): MainDb {
            return Room.databaseBuilder(
                context.applicationContext, MainDb::class.java, "pokemon.db"
            ).build()
        }
    }
}