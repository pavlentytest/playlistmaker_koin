package ru.yandex.practicum.playlistmaker.di

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.preferencesDataStore
import androidx.room.Room
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module
import ru.yandex.practicum.playlistmaker.data.NetworkClient
import ru.yandex.practicum.playlistmaker.data.PlaylistRepositoryImpl
import ru.yandex.practicum.playlistmaker.data.SearchHistoryRepositoryImpl
import ru.yandex.practicum.playlistmaker.data.TracksRepositoryImpl
import ru.yandex.practicum.playlistmaker.data.database.AppDatabase
import ru.yandex.practicum.playlistmaker.data.network.RetrofitNetworkClient
import ru.yandex.practicum.playlistmaker.data.network.api.ITunesApiClient
import ru.yandex.practicum.playlistmaker.data.network.api.ITunesApiService
import ru.yandex.practicum.playlistmaker.data.preferences.SearchHistoryPreferences
import ru.yandex.practicum.playlistmaker.domain.api.PlaylistsRepository
import ru.yandex.practicum.playlistmaker.domain.api.SearchHistoryRepository
import ru.yandex.practicum.playlistmaker.domain.api.TracksRepository
import ru.yandex.practicum.playlistmaker.ui.view_model.FavoritesViewModel
import ru.yandex.practicum.playlistmaker.ui.view_model.NewPlaylistViewModel
import ru.yandex.practicum.playlistmaker.ui.view_model.PlaylistViewModel
import ru.yandex.practicum.playlistmaker.ui.view_model.PlaylistsViewModel
import ru.yandex.practicum.playlistmaker.ui.view_model.SearchViewModel
import ru.yandex.practicum.playlistmaker.ui.view_model.SettingsViewModel
import ru.yandex.practicum.playlistmaker.ui.view_model.ThemeViewModel
import ru.yandex.practicum.playlistmaker.ui.view_model.TrackViewModel

val Context.userDataStore: DataStore<Preferences> by preferencesDataStore(name = "history_preferences")

val databaseModule = module {
    single {
        Room.databaseBuilder(
            get<Context>(),
            AppDatabase::class.java,
            "playlists_maker"
        ).build()
    }
    single { provideSearchHistoryPreferences(get()) }
}
val viewModelModule = module {
    viewModel {
        SearchViewModel(
            trackRepository = get(),
            searchHistoryRepository = get()
        )
    }
    viewModel { params ->
        PlaylistViewModel(get(), get(), params.get())
    }
    viewModel { params ->
        TrackViewModel(get(), get(), params.get())
    }
    viewModel {
        FavoritesViewModel(
            tracksRepository = get()
        )
    }
    viewModel {
        NewPlaylistViewModel(
            playlistsRepository = get()
        )
    }
    viewModel {
        PlaylistsViewModel(
            playlistsRepository = get()
        )
    }
    viewModel {
        ThemeViewModel()
    }
    viewModel {
        SettingsViewModel()
    }
}
val repositoryModule = module {
    factory<TracksRepository> {
        TracksRepositoryImpl(get(), get())
    }

    factory<PlaylistsRepository> {
        PlaylistRepositoryImpl(get())
    }

    factory<SearchHistoryRepository> {
        SearchHistoryRepositoryImpl(get())
    }
}
val networkModule = module {
    factory<ITunesApiService> { ITunesApiClient.apiService }
    factory<NetworkClient> {
        RetrofitNetworkClient(get())
    }
}

private fun provideSearchHistoryPreferences(context: Context): SearchHistoryPreferences {
    return SearchHistoryPreferences(
        context.userDataStore,
    )
}
