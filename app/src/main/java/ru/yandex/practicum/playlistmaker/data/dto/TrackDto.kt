package ru.yandex.practicum.playlistmaker.data.dto

import com.google.gson.annotations.SerializedName
import java.util.Locale

data class TrackDto(
    @SerializedName("trackId") val id: Long,
    @SerializedName("trackName") val trackName: String,
    @SerializedName("artistName") val artistName: String,
    @SerializedName("trackTimeMillis") val trackTimeMillis: Long,
    @SerializedName("previewUrl") val previewUrl: String?,
    @SerializedName("artworkUrl100") val image: String?
) {
    // Форматируем длительность трека в минуты:секунды
    val formattedDuration: String
        get() {
            val seconds = (trackTimeMillis / 1000) % 60
            val minutes = (trackTimeMillis / (1000 * 60)) % 60
            return String.format(Locale.getDefault(), "%d:%02d", minutes, seconds)
        }
}
