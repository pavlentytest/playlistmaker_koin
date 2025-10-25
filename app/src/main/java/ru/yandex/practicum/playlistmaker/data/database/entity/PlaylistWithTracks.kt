package ru.yandex.practicum.playlistmaker.data.database.entity

import androidx.room.Embedded
import androidx.room.Relation
import ru.yandex.practicum.playlistmaker.domain.Playlist

data class PlaylistWithTracks(
    @Embedded
    val playlist: PlaylistEntity,
    @Relation(
        parentColumn = "id",
        entityColumn = "playlistId"
    )
    val tracks: List<TrackEntity>
)
fun PlaylistWithTracks.mapToPlaylist(): Playlist {
    return Playlist(
        id = this.playlist.id,
        name = this.playlist.name,
        description = this.playlist.description,
        coverImageUri = this.playlist.coverImageUri,
        tracks = this.tracks.map {
            it.toTrack()
        }
    )
}
