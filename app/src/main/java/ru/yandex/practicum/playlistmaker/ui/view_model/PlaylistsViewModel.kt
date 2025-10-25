package ru.yandex.practicum.playlistmaker.ui.view_model

import androidx.lifecycle.ViewModel
import ru.yandex.practicum.playlistmaker.domain.api.PlaylistsRepository

class PlaylistsViewModel(
    playlistsRepository: PlaylistsRepository,
) : ViewModel() {
    val playlists = playlistsRepository.getAllPlaylists()
}
