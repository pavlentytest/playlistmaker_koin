package ru.yandex.practicum.playlistmaker.data.network

import ru.yandex.practicum.playlistmaker.data.NetworkClient
import ru.yandex.practicum.playlistmaker.data.dto.BaseResponse
import ru.yandex.practicum.playlistmaker.data.dto.TracksSearchRequest
import ru.yandex.practicum.playlistmaker.data.dto.TracksSearchResponse
import ru.yandex.practicum.playlistmaker.data.network.api.ITunesApiService
import java.io.IOException
import kotlin.apply

class RetrofitNetworkClient(private val api: ITunesApiService) : NetworkClient {

    override suspend fun doRequest(dto: Any): BaseResponse {
        return when (dto) {
            is TracksSearchRequest -> api.searchTracks(
                query = dto.expression,
                media = "music",
                entity = "song",
                limit = 20
            )

            else -> BaseResponse().apply {
                resultCode = 400
                errorMessage = "Invalid request type: expected TracksSearchRequest or String"
            }
        }
    }
}