package com.my.pokemon

import android.app.Application
import com.my.pokemon.di.appModule
import com.my.pokemon.di.dataModule
import com.my.pokemon.di.domainModule
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin

class App : Application() {
    override fun onCreate() {
        super.onCreate()

        startKoin {
            androidContext(this@App)
            modules(listOf(dataModule, domainModule, appModule))
        }
    }
}