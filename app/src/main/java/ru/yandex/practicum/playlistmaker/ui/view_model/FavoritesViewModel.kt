package ru.yandex.practicum.playlistmaker.ui.view_model

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import ru.yandex.practicum.playlistmaker.domain.Track
import ru.yandex.practicum.playlistmaker.domain.api.TracksRepository

class FavoritesViewModel(
    private val tracksRepository: TracksRepository,
) : ViewModel() {
    val favoriteList = tracksRepository.getFavoriteTracks()

    fun toggleFavorite(track: Track, isFavorite: Boolean) {
        viewModelScope.launch(Dispatchers.IO) {
            tracksRepository.updateTrackFavoriteStatus(
                track = track,
                isFavorite = isFavorite
            )
        }
    }
}
