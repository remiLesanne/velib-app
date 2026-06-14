package com.example.projetmobile.data.remote.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class StationStatusData(
    @SerialName("stations") val stations: List<StationStatusDto>
)

// L'API retourne [{"ebike": 2, "mechanical": 5}] — un seul objet avec les deux clés
@Serializable
data class BikeTypesDto(
    @SerialName("ebike") val ebike: Int = 0,
    @SerialName("mechanical") val mechanical: Int = 0
)

@Serializable
data class StationStatusDto(
    @SerialName("station_id") val stationId: Long,
    @SerialName("num_bikes_available") val numBikesAvailable: Int = 0,
    @SerialName("num_docks_available") val numDocksAvailable: Int = 0,
    @SerialName("is_installed") val isInstalled: Int = 0,
    @SerialName("is_renting") val isRenting: Int = 0,
    @SerialName("is_returning") val isReturning: Int = 0,
    @SerialName("last_reported") val lastReported: Long = 0L,
    @SerialName("num_bikes_available_types") val numBikesAvailableTypes: List<BikeTypesDto> = emptyList()
) {
    val mechanicalBikes: Int get() = numBikesAvailableTypes.firstOrNull()?.mechanical ?: 0
    val electricBikes: Int get() = numBikesAvailableTypes.firstOrNull()?.ebike ?: 0
}
