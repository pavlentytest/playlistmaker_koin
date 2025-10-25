package ru.yandex.practicum.playlistmaker.ui.screen.settings

import android.widget.Toast
import androidx.annotation.StringRes
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForwardIos
import androidx.compose.material.icons.filled.HeadsetMic
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.Icon
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.koin.androidx.compose.koinViewModel
import ru.yandex.practicum.playlistmaker.R
import ru.yandex.practicum.playlistmaker.ui.view_model.SettingsViewModel
import ru.yandex.practicum.playlistmaker.ui.view_model.ThemeViewModel
import ru.yandex.practicum.playlistmaker.ui.widgets.NavigationBar

@Composable
fun SettingsScreen(
    modifier: Modifier,
    themeViewModel: ThemeViewModel,
    navigateBack: () -> Unit
) {
    val settingsViewModel: SettingsViewModel = koinViewModel()
    val isDarkTheme by themeViewModel.isDarkTheme.collectAsState()
    val showNotUsableToast by settingsViewModel.showNotUsableToast.collectAsState()
    val context = LocalContext.current

    LaunchedEffect(showNotUsableToast) {
        if (showNotUsableToast) {
            Toast.makeText(
                context,
                context.getString(R.string.menu_that_is_not_used), Toast.LENGTH_SHORT
            ).show()
            settingsViewModel.onNotUsableToastShown()
        }
    }
    Box(modifier = Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
        ) {
            NavigationBar(titleResId = R.string.settings, navigateBack = navigateBack)

            Column(
                modifier = Modifier
                    .fillMaxWidth(),
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(8.dp)
                        .height(48.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(stringResource(R.string.dark_theme), fontSize = 16.sp)
                    Switch(
                        checked = isDarkTheme,
                        onCheckedChange = { it ->
                            themeViewModel.toggleTheme()
                        }
                    )
                }

                SettingsItem(R.string.share_app, Icons.Default.Share) {
                    settingsViewModel.shareApp(context)
                }
                SettingsItem(R.string.contact_support, Icons.Default.HeadsetMic) {
                    settingsViewModel.openEmailClient(context)
                }
                SettingsItem(R.string.privacy_policy, Icons.AutoMirrored.Filled.ArrowForwardIos) {
                    settingsViewModel.openPrivacyPolicy(context)
                }
            }
        }
    }
}

@Composable
private fun SettingsItem(
    @StringRes textResId: Int,
    icon: ImageVector,
    onClick: () -> Unit,
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable {
                onClick()
            }
            .padding(8.dp)
            .height(48.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(stringResource(textResId), fontSize = 16.sp)
        Icon(
            modifier = Modifier.size(24.dp).padding(4.dp),
            imageVector = icon,
            contentDescription = stringResource(textResId),
        )
    }
}
