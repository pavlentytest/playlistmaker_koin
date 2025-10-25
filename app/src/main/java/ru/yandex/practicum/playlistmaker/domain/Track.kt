package ru.yandex.practicum.playlistmaker.domain

import kotlinx.serialization.Serializable

@Serializable
data class Track(
    val id: Long,
    val trackName: String,
    val artistName: String,
    val trackTime: String,
    val image: String,
    var favorite: Boolean,
    val playlistId: Long
)