package ru.yandex.practicum.playlistmaker.ui.view_model

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.launch
import ru.yandex.practicum.playlistmaker.domain.Track
import ru.yandex.practicum.playlistmaker.domain.api.PlaylistsRepository
import ru.yandex.practicum.playlistmaker.domain.api.TracksRepository

class TrackViewModel(
    playlistsRepository: PlaylistsRepository,
    private val tracksRepository: TracksRepository,
    foundTrack: Track
) : ViewModel() {
    val playlists = playlistsRepository.getAllPlaylists()
    val track = tracksRepository.getTrackByNameAndArtist(track = foundTrack)
                .map { databaseTrack -> databaseTrack ?: foundTrack }

    fun insertTrackToPlaylist(track: Track, playlistId: Long) {
        viewModelScope.launch(Dispatchers.IO) {
            tracksRepository.insertTrackToPlaylist(
                track = track,
                playlistId = playlistId
            )
        }
    }

    fun toggleFavorite(track: Track, isFavorite: Boolean) {
        viewModelScope.launch(Dispatchers.IO) {
            tracksRepository.updateTrackFavoriteStatus(
                track = track,
                isFavorite = isFavorite
            )
        }
    }
}
