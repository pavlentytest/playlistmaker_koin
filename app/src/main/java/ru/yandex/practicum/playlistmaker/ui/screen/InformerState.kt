package ru.yandex.practicum.playlistmaker.ui.screen

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun InformerState(
    @DrawableRes iconResId: Int,
    @StringRes messageResId: Int,
    @StringRes explanationResId: Int? = null
) {
    Box(
        modifier = Modifier.Companion.fillMaxSize(),
        contentAlignment = Alignment.Companion.Center
    ) {
        Column(
            horizontalAlignment = Alignment.Companion.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Image(
                painter = painterResource(iconResId),
                contentDescription = stringResource(messageResId)
            )
            Text(
                stringResource(messageResId),
                fontSize = 19.sp
            )
            explanationResId?.let {
                Text(
                    stringResource(explanationResId),
                    fontSize = 19.sp,
                    textAlign = TextAlign.Companion.Center
                )
            }
        }
    }
}