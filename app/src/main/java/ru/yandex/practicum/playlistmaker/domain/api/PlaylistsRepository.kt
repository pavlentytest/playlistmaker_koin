package ru.yandex.practicum.playlistmaker.domain.api

import kotlinx.coroutines.flow.Flow
import ru.yandex.practicum.playlistmaker.domain.Playlist

interface PlaylistsRepository {
    fun getPlaylist(playlistId: Long): Flow<Playlist?>
    fun getAllPlaylists(): Flow<List<Playlist>>
    suspend fun addNewPlaylist(name: String, description: String, coverImageUri: String? = null)
    suspend fun deletePlaylistById(id: Long)
}
