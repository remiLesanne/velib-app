package com.example.projetmobile.data.remote.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class StationInformationData(
    @SerialName("stations") val stations: List<StationInformationDto>
)

@Serializable
data class StationInformationDto(
    @SerialName("station_id") val stationId: Long,
    @SerialName("name") val name: String,
    @SerialName("lat") val lat: Double,
    @SerialName("lon") val lon: Double,
    @SerialName("capacity") val capacity: Int
)
