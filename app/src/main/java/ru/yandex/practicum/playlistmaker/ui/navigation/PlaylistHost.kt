package ru.yandex.practicum.playlistmaker.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import androidx.navigation.toRoute
import org.koin.androidx.compose.koinViewModel
import org.koin.core.parameter.parametersOf
import ru.yandex.practicum.playlistmaker.domain.Track
import ru.yandex.practicum.playlistmaker.ui.screen.MainScreen
import ru.yandex.practicum.playlistmaker.ui.screen.favorites.FavoritesScreen
import ru.yandex.practicum.playlistmaker.ui.screen.playlist.NewPlaylistScreen
import ru.yandex.practicum.playlistmaker.ui.screen.playlist.PlaylistScreen
import ru.yandex.practicum.playlistmaker.ui.screen.playlist.PlaylistsScreen
import ru.yandex.practicum.playlistmaker.ui.screen.settings.SettingsScreen
import ru.yandex.practicum.playlistmaker.ui.screen.track.SearchScreen
import ru.yandex.practicum.playlistmaker.ui.screen.track.TrackScreen
import ru.yandex.practicum.playlistmaker.ui.view_model.ThemeViewModel

@Composable
fun PlaylistHost(
    modifier: Modifier,
    navController: NavHostController,
    themeViewModel: ThemeViewModel,
) {
    fun navigateToSearch() {
        navController.navigate(Destination.SEARCH_SCREEN.name)
    }

    fun navigateToPlaylists() {
        navController.navigate(Destination.ALL_PLAYLISTS_SCREEN.name)
    }

    fun navigateToFavorites() {
        navController.navigate(Destination.FAVORITES_SCREEN.name)
    }

    fun navigateToSetting() {
        navController.navigate(Destination.SETTING_SCREEN.name)
    }

    fun navigateToNewPlaylist() {
        navController.navigate(Destination.NEW_PLAYLIST.name)
    }
    NavHost(
        navController = navController,
        startDestination = Destination.MAIN_SCREEN.name,
        modifier = modifier
    ) {
        composable(Destination.MAIN_SCREEN.name) {
            MainScreen(
                modifier = modifier,
                navigateToSearch = ::navigateToSearch,
                navigateToPlaylists = ::navigateToPlaylists,
                navigateToFavorites = ::navigateToFavorites,
                navigateToSettings = ::navigateToSetting
            )
        }
        composable(Destination.SEARCH_SCREEN.name) {
            SearchScreen(
                modifier = modifier,
                searchViewModel = koinViewModel(),
                navigateToTrack = { navController.navigate(it) },
                navigateBack = { navController.popBackStack() }
            )
        }
        composable<Track> { backStackEntry ->
            val track = backStackEntry.toRoute<Track>()
            TrackScreen(
                modifier = modifier,
                viewModel = koinViewModel { parametersOf(track) },
            ) {
                navController.popBackStack()
            }
        }
        composable(Destination.ALL_PLAYLISTS_SCREEN.name) {
            PlaylistsScreen(
                modifier = modifier,
                playlistsViewModel = koinViewModel(),
                addNewPlaylist = ::navigateToNewPlaylist,
                navigateToPlaylist = { index -> navController.navigate("${Destination.PLAYLIST_SCREEN.name}/$index") },
                navigateBack = { navController.popBackStack() }
            )
        }
        composable(
            route = "${Destination.PLAYLIST_SCREEN.name}/{index}",
            arguments = listOf(
                navArgument("index") {
                    type = NavType.IntType
                }
            )
        ) { backStackEntry ->
            val index = backStackEntry.arguments?.getInt("index") ?: 0
            PlaylistScreen(
                modifier = modifier,
                viewModel = koinViewModel { parametersOf(index.toLong()) },
                navigateToTrack = { navController.navigate(it) },
                navigateBack = { navController.popBackStack() }
            )
        }
        composable(Destination.NEW_PLAYLIST.name) {
            NewPlaylistScreen(
                modifier = modifier,
                viewModel = koinViewModel(),
            ) {
                navController.popBackStack()
            }
        }

        composable(Destination.FAVORITES_SCREEN.name) {
            FavoritesScreen(
                modifier = modifier,
                viewModel = koinViewModel(),
                navigateToTrack = { navController.navigate(it) },
                navigateBack = { navController.popBackStack() }
            )
        }

        composable(Destination.SETTING_SCREEN.name) {
            SettingsScreen(
                modifier = modifier,
                themeViewModel = themeViewModel
            ) {
                navController.popBackStack()
            }
        }
    }
}
