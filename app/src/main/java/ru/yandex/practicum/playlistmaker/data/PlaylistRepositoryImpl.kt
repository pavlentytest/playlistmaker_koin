package ru.yandex.practicum.playlistmaker.data

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import ru.yandex.practicum.playlistmaker.data.database.AppDatabase
import ru.yandex.practicum.playlistmaker.data.database.entity.PlaylistEntity
import ru.yandex.practicum.playlistmaker.data.database.entity.mapToPlaylist
import ru.yandex.practicum.playlistmaker.domain.Playlist
import ru.yandex.practicum.playlistmaker.domain.api.PlaylistsRepository

class PlaylistRepositoryImpl(
    database: AppDatabase
) : PlaylistsRepository {
    private val dao = database.playlistDao()

    override fun getPlaylist(playlistId: Long): Flow<Playlist?> {
        return dao.getPlaylistWithTracks(playlistId).map { it?.mapToPlaylist() }
    }

    override fun getAllPlaylists(): Flow<List<Playlist>> {
        return dao.getAllPlaylistsWithTracks()
            .map { playlistWithTracksList ->
                playlistWithTracksList.map { it.mapToPlaylist() }
            }
    }

    override suspend fun addNewPlaylist(name: String, description: String, coverImageUri: String?) {
        dao.insertPlaylist(
            PlaylistEntity(
                name = name,
                description = description,
                coverImageUri = coverImageUri
            )
        )
    }


    override suspend fun deletePlaylistById(id: Long) {
        dao.deletePlaylistById(id)
    }
}
