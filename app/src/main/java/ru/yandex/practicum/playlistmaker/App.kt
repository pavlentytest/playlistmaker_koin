package ru.yandex.practicum.playlistmaker

import android.app.Application
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.GlobalContext.startKoin
import ru.yandex.practicum.playlistmaker.di.databaseModule
import ru.yandex.practicum.playlistmaker.di.networkModule
import ru.yandex.practicum.playlistmaker.di.repositoryModule
import ru.yandex.practicum.playlistmaker.di.viewModelModule

class App : Application() {

    override fun onCreate() {
        super.onCreate()
        startKoin {
            androidContext(this@App)
            modules(
                databaseModule,
                networkModule,
                repositoryModule,
                viewModelModule
            )
        }
    }
}
