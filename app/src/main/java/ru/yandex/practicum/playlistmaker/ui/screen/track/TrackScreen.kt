package ru.yandex.practicum.playlistmaker.ui.screen.track

import android.annotation.SuppressLint
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AddToPhotos
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material3.BottomSheetDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.compose.AsyncImage
import kotlinx.coroutines.launch
import ru.yandex.practicum.playlistmaker.R
import ru.yandex.practicum.playlistmaker.R.string.back_icon
import ru.yandex.practicum.playlistmaker.domain.Track
import ru.yandex.practicum.playlistmaker.ui.screen.playlist.PlaylistListItem
import ru.yandex.practicum.playlistmaker.ui.view_model.TrackViewModel
import ru.yandex.practicum.playlistmaker.ui.widgets.NavigationBar

// In students' work these can be single fun instead of separate components
@OptIn(ExperimentalMaterial3Api::class)
@SuppressLint("StateFlowValueCalledInComposition")
@Composable
fun TrackScreen(
    modifier: Modifier,
    viewModel: TrackViewModel,
    navigateBack: () -> Unit
) {
    val trackState = viewModel.track.collectAsState(null)
    val track = trackState.value
    if (track == null) return

    var showBottomSheet by remember { mutableStateOf(false) }

    TrackScreenContent(
        track = track,
        navigateBack = navigateBack,
        onToggleFavorite = {
            viewModel.toggleFavorite(
                track = track,
                isFavorite = !track.favorite
            )
        },
        onAdd = { showBottomSheet = true }
    )

    if (showBottomSheet) {
        val playlists by viewModel.playlists.collectAsState(emptyList())
        AddToPlaylistBottomSheet(
            playlists = playlists,
            onDismiss = { showBottomSheet = false },
            onPick = { playlistId ->
                viewModel.insertTrackToPlaylist(track = track, playlistId = playlistId)
                showBottomSheet = false
            }
        )
    }
}

@Composable
private fun TrackScreenContent(
    track: Track,
    navigateBack: () -> Unit,
    onToggleFavorite: () -> Unit,
    onAdd: () -> Unit,
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        NavigationBar(titleResId = null, navigateBack = navigateBack)

        AsyncImage(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f),
            model = track.image,
            alignment = Alignment.TopCenter,
            contentScale = ContentScale.FillWidth,
            contentDescription = track.trackName,
        )

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f),
            verticalArrangement = Arrangement.spacedBy(32.dp)
        ) {
            TrackInfo(
                title = track.trackName,
                artist = track.artistName,
            )

            FavoriteAndAddButtons(
                isFavorite = track.favorite,
                onToggleFavorite = onToggleFavorite,
                onAdd = onAdd
            )

            TrackDuration(track)
        }
    }
}

@Composable
private fun TrackDuration(track: Track) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(text = stringResource(R.string.track_time), fontSize = 14.sp, color = Color.Gray)
        Text(text = track.trackTime, fontSize = 14.sp)
    }
}

@Composable
private fun TrackInfo(
    title: String,
    artist: String,
) {
    Column(modifier = Modifier.fillMaxWidth()) {
        Text(
            text = title,
            fontSize = 22.sp,
            maxLines = 2,
            overflow = TextOverflow.Ellipsis,
        )
        Spacer(Modifier.size(8.dp))
        Text(text = artist, fontSize = 14.sp)
    }
}

@Composable
private fun FavoriteAndAddButtons(
    isFavorite: Boolean,
    onToggleFavorite: () -> Unit,
    onAdd: () -> Unit,
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Icon(
            modifier = Modifier
                .background(shape = CircleShape, color = Color.Gray)
                .padding(8.dp)
                .size(24.dp)
                .clickable { onAdd() },
            tint = Color.White,
            imageVector = Icons.Filled.AddToPhotos,
            contentDescription = stringResource(back_icon)
        )
        Icon(
            modifier = Modifier
                .background(shape = CircleShape, color = Color.Gray)
                .padding(8.dp)
                .size(24.dp)
                .clickable { onToggleFavorite() },
            tint = Color.White,
            imageVector = if (isFavorite) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
            contentDescription = stringResource(back_icon)
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun AddToPlaylistBottomSheet(
    playlists: List<ru.yandex.practicum.playlistmaker.domain.Playlist>,
    onDismiss: () -> Unit,
    onPick: (Long) -> Unit,
) {
    val scope = rememberCoroutineScope()
    val sheetState = rememberModalBottomSheetState()

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        dragHandle = { BottomSheetDefaults.DragHandle(color = Color.LightGray) },
        sheetState = sheetState
    ) {
        Column(modifier = Modifier.padding(16.dp), horizontalAlignment = Alignment.CenterHorizontally) {
            Text(stringResource(R.string.add_to_playlist), fontSize = 19.sp)
            Spacer(Modifier.size(16.dp))
            LazyColumn(
                modifier = Modifier.fillMaxSize(), verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                items(playlists.size) { index ->
                    PlaylistListItem(playlist = playlists[index]) {
                        onPick(playlists[index].id)
                        scope.launch { sheetState.hide() }.invokeOnCompletion {
                            if (!sheetState.isVisible) onDismiss()
                        }
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun TrackScreenPreview() {
    TrackScreenContent(
        Track(
            id = 0,
            image = "",
            trackName = "Yesterday (Remastered 2009)",
            artistName = "The Beatles",
            trackTime = "2:55",
            favorite = false,
            playlistId = 0
        ),
        {}, {}, {}
    )
}
