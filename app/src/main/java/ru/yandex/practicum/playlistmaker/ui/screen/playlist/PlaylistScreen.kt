package ru.yandex.practicum.playlistmaker.ui.screen.playlist

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import android.net.Uri
import coil3.compose.AsyncImage
import ru.yandex.practicum.playlistmaker.R
import ru.yandex.practicum.playlistmaker.domain.Track
import ru.yandex.practicum.playlistmaker.ui.view_model.PlaylistViewModel
import ru.yandex.practicum.playlistmaker.ui.widgets.NavigationBar
import ru.yandex.practicum.playlistmaker.ui.widgets.TrackListItem

// In students' work these can be single fun instead of separate components
@Composable
fun PlaylistScreen(
    modifier: Modifier,
    viewModel: PlaylistViewModel,
    navigateToTrack: (Track) -> Unit,
    navigateBack: () -> Unit
) {
    val playlistState = viewModel.playlist.collectAsState(null)
    val playlist = playlistState.value
    if (playlist == null) return

    var showDeletePlaylist by remember { mutableStateOf(false) }
    var trackToDeleteId by remember { mutableStateOf<Int?>(null) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp)
    ) {
        PlaylistHeader(
            onBack = navigateBack,
            onEdit = { /* TODO: edit playlist */ },
            onDelete = { showDeletePlaylist = true }
        )

        PlaylistInfo(
            name = playlist.name,
            description = playlist.description,
            coverImageUri = playlist.coverImageUri
        )

        Spacer(Modifier.size(16.dp))
        Text(text = "Tracks: ${playlist.tracks.size}")

        PlaylistTracksList(
            tracks = playlist.tracks,
            modifier = Modifier.padding(top = 16.dp),
            onTrackClick = navigateToTrack,
            onTrackLongClick = { index -> trackToDeleteId = index }
        )
    }

    if (showDeletePlaylist) {
        DeletePlaylistDialog(
            onDismiss = { showDeletePlaylist = false },
            onConfirm = {
                showDeletePlaylist = false
                viewModel.deletePlaylist()
                navigateBack()
            }
        )
    }

    val index = trackToDeleteId
    if (index != null) {
        DeleteTrackDialog(
            onDismiss = { trackToDeleteId = null },
            onConfirm = {
                trackToDeleteId = null
                viewModel.deleteTrackFromPlaylist(track = playlist.tracks[index])
            }
        )
    }
}

@Composable
private fun PlaylistHeader(
    onBack: () -> Unit,
    onEdit: () -> Unit,
    onDelete: () -> Unit,
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        NavigationBar(modifier = Modifier.weight(1f), titleResId = null, navigateBack = onBack)
        Icon(
            modifier = Modifier
                .size(32.dp)
                .clickable { onDelete() },
            imageVector = Icons.Default.Delete,
            contentDescription = stringResource(R.string.delete_icon)
        )
    }
}

@Composable
private fun PlaylistInfo(
    name: String,
    description: String,
    coverImageUri: String?,
) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(modifier = Modifier.size(205.dp)) {
            if (coverImageUri != null) {
                // Показываем выбранное изображение
                AsyncImage(
                    model = Uri.parse(coverImageUri),
                    contentDescription = stringResource(R.string.playlist_cover),
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Crop
                )
            } else {
                // Показываем плейсхолдер
                Image(
                    painter = painterResource(R.drawable.ic_cover_photo),
                    contentDescription = stringResource(R.string.add_cover),
                    colorFilter = ColorFilter.tint(Color.Gray),
                    modifier = Modifier.fillMaxSize()
                )
            }
        }
        Text(text = name, fontSize = 32.sp)
    }
    Text(text = description)
}

@Composable
private fun PlaylistTracksList(
    tracks: List<Track>,
    modifier: Modifier,
    onTrackClick: (Track) -> Unit,
    onTrackLongClick: (Int) -> Unit,
) {
    LazyColumn(modifier, verticalArrangement = Arrangement.spacedBy(16.dp)) {
        items(tracks.size) { index ->
            TrackListItem(
                track = tracks[index],
                onClick = { onTrackClick(tracks[index]) },
                onLongClick = { onTrackLongClick(index) }
            )
        }
    }
}

@Composable
private fun DeletePlaylistDialog(
    onDismiss: () -> Unit,
    onConfirm: () -> Unit,
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(stringResource(R.string.delete_playlist)) },
        text = { Text("\n" + stringResource(R.string.are_you_sure)) },
        confirmButton = {
            TextButton(onClick = onConfirm) { Text(stringResource(R.string.yes)) }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text(stringResource(R.string.no)) }
        }
    )
}

@Composable
private fun DeleteTrackDialog(
    onDismiss: () -> Unit,
    onConfirm: () -> Unit,
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(stringResource(R.string.remove_track)) },
        text = { Text("\n" + stringResource(R.string.are_you_sure_track)) },
        confirmButton = {
            TextButton(onClick = onConfirm) { Text(stringResource(R.string.yes)) }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text(stringResource(R.string.no)) }
        }
    )
}
