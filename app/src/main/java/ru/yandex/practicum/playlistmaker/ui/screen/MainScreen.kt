package ru.yandex.practicum.playlistmaker.ui.screen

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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForwardIos
import androidx.compose.material.icons.automirrored.filled.QueueMusic
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import ru.yandex.practicum.playlistmaker.R

@Composable
fun MainScreen(
    modifier: Modifier,
    navigateToSearch: () -> Unit,
    navigateToPlaylists: () -> Unit,
    navigateToFavorites: () -> Unit,
    navigateToSettings: () -> Unit,
) {
    Column(
        modifier = Modifier
            .background(Color(0x37, 0x72, 0xE7))
            .fillMaxSize(),
    ) {
        Text(
            modifier = Modifier.padding(16.dp),
            text = stringResource(R.string.playlists_maker),
            color = Color.White,
            fontSize = 22.sp
        )
        Spacer(modifier = Modifier.size(16.dp))
        Column(
            modifier = Modifier
                .background(MaterialTheme.colorScheme.background, shape = RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp))
                .padding(16.dp)
                .fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            MenuItem(
                title = stringResource(R.string.search),
                imageVector = Icons.Default.Search,
                navigate = navigateToSearch
            )
            MenuItem(
                title = stringResource(R.string.playlists),
                imageVector = Icons.AutoMirrored.Filled.QueueMusic,
                navigate = navigateToPlaylists
            )
            MenuItem(
                title = stringResource(R.string.favorites),
                imageVector = Icons.Default.FavoriteBorder,
                navigate = navigateToFavorites
            )
            MenuItem(
                title = stringResource(R.string.settings),
                imageVector = Icons.Default.Settings,
                navigate = navigateToSettings
            )
        }
    }
}

@Composable
fun MenuItem(
    title: String, imageVector: ImageVector, navigate: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { navigate() }, verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = imageVector, contentDescription = title, modifier = Modifier.size(24.dp)
        )
        Text(
            text = title, fontSize = 22.sp, modifier = Modifier.padding(start = 8.dp)
        )

        Spacer(
            modifier = Modifier.weight(1f)
        )
        Icon(
            modifier = Modifier
                .size(24.dp)
                .padding(4.dp),
            imageVector = Icons.AutoMirrored.Filled.ArrowForwardIos,
            contentDescription = stringResource(R.string.arrow_forward),
            tint = Color.Gray,
        )
    }
}

@Preview(showBackground = true, locale = "ru")
@Composable
fun MainScreenPreview() {
    MainScreen(Modifier, {}, {}, {}, {})
}