package ru.yandex.practicum.playlistmaker.data

import android.util.Log
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import ru.yandex.practicum.playlistmaker.data.database.AppDatabase
import ru.yandex.practicum.playlistmaker.data.database.entity.toEntity
import ru.yandex.practicum.playlistmaker.data.database.entity.toTrack
import ru.yandex.practicum.playlistmaker.data.dto.TracksSearchRequest
import ru.yandex.practicum.playlistmaker.data.dto.TracksSearchResponse
import ru.yandex.practicum.playlistmaker.domain.Track
import ru.yandex.practicum.playlistmaker.domain.api.TracksRepository

class TracksRepositoryImpl(
    private val networkClient: NetworkClient,
    database: AppDatabase
) : TracksRepository {

    private val dao = database.trackDao()

    override suspend fun searchTracks(expression: String): List<Track> {
        val response = networkClient.doRequest(TracksSearchRequest(expression))
        return when (response) {
            is TracksSearchResponse -> {
                response.results.mapNotNull { trackDto ->
                    try {
                        Track(
                            id = trackDto.id,
                            trackName = trackDto.trackName,
                            artistName = trackDto.artistName,
                            trackTime = trackDto.formattedDuration,
                            image = trackDto.image ?: "",
                            favorite = false,
                            playlistId = 0
                        )
                    } catch (e: Exception) {
                        Log.e("TracksRepository", "Error mapping track: ${e.message}")
                        null
                    }
                }
            }

            else -> {
                Log.e("TracksRepository", "Unexpected response type: ${response.javaClass.simpleName}")
                emptyList()
            }
        }
    }

    override fun getTrackByNameAndArtist(track: Track): Flow<Track?> {
        return dao.getTrackByNameAndArtist(track.trackName, track.artistName).map { it?.toTrack() }
    }

    override suspend fun insertTrackToPlaylist(track: Track, playlistId: Long) {
        dao.insertTrack(track.copy(playlistId = playlistId).toEntity())
    }

    override suspend fun deleteTrackFromPlaylist(track: Track) {
        dao.insertTrack(track.copy(playlistId = 0).toEntity())
    }

    override suspend fun updateTrackFavoriteStatus(track: Track, isFavorite: Boolean) {
        dao.insertTrack(track.copy(favorite = isFavorite).toEntity())
    }

    override fun getFavoriteTracks(): Flow<List<Track>> {
        return dao.getFavoriteTracks()
            .map { trackEntity ->
                trackEntity.map { it.toTrack() }
            }
    }

    override suspend fun deleteTracksByPlaylistId(playlistId: Long) {
        dao.deleteTracksByPlaylistId(playlistId)
    }
}
