package ru.yandex.practicum.playlistmaker.ui.activity

import android.app.UiModeManager
import android.content.Context
import android.os.Bundle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AppCompatDelegate
import androidx.appcompat.app.AppCompatDelegate.MODE_NIGHT_NO
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.compose.rememberNavController
import org.koin.androidx.compose.koinViewModel
import ru.yandex.practicum.playlistmaker.ui.navigation.PlaylistHost
import ru.yandex.practicum.playlistmaker.ui.theme.PlaylistMakerTheme
import ru.yandex.practicum.playlistmaker.ui.view_model.ThemeViewModel

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
   //     enableEdgeToEdge()
//        val uiManager = getSystemService(Context.UI_MODE_SERVICE) as UiModeManager
//        uiManager.nightMode = UiModeManager.MODE_NIGHT_NO
        setContent {
            val themeViewModel: ThemeViewModel = koinViewModel()
            val isDarkTheme by themeViewModel.isDarkTheme.collectAsState()

            PlaylistMakerTheme(darkTheme = isDarkTheme) {
                val navController = rememberNavController()
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    PlaylistHost(
                        modifier = Modifier.padding(innerPadding),
                        navController = navController,
                        themeViewModel = themeViewModel,
                    )
                }
            }
        }
    }
}
