package ru.yandex.practicum.playlistmaker.ui.screen.favorites

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import ru.yandex.practicum.playlistmaker.R
import ru.yandex.practicum.playlistmaker.domain.Track
import ru.yandex.practicum.playlistmaker.ui.screen.InformerState
import ru.yandex.practicum.playlistmaker.ui.view_model.FavoritesViewModel
import ru.yandex.practicum.playlistmaker.ui.widgets.NavigationBar
import ru.yandex.practicum.playlistmaker.ui.widgets.TrackListItem

@Composable
fun FavoritesScreen(
    modifier: Modifier,
    viewModel: FavoritesViewModel,
    navigateToTrack: (Track) -> Unit,
    navigateBack: () -> Unit
) {
    val favoriteList by viewModel.favoriteList.collectAsState(emptyList())

    Box(modifier = Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 16.dp)
        ) {
            NavigationBar(titleResId = R.string.favorites, navigateBack = navigateBack)

            if (favoriteList.isEmpty()) {
                InformerState(R.drawable.ic_not_found, R.string.no_favorites)
            } else {
                LazyColumn(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                    items(favoriteList.size) { index ->
                        TrackListItem(
                            track = favoriteList[index],
                            onClick = {
                                navigateToTrack(favoriteList[index])
                            },
                            onLongClick = {
                                viewModel.toggleFavorite(favoriteList[index], false)
                            }
                        )
                    }
                }
            }
        }
    }
}
