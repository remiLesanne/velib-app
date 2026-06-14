package com.example.projetmobile.data.mapper

import com.example.projetmobile.data.local.StationEntity
import com.example.projetmobile.data.remote.dto.StationInformationDto
import com.example.projetmobile.data.remote.dto.StationStatusDto
import com.example.projetmobile.domain.model.Station

fun StationInformationDto.toEntity(
    status: StationStatusDto?,
    updatedAt: Long
): StationEntity = StationEntity(
    stationId = stationId,
    name = name,
    lat = lat,
    lon = lon,
    capacity = capacity,
    numBikesAvailable = status?.numBikesAvailable ?: 0,
    numDocksAvailable = status?.numDocksAvailable ?: 0,
    mechanicalBikes = status?.mechanicalBikes ?: 0,
    electricBikes = status?.electricBikes ?: 0,
    isInstalled = status?.isInstalled == 1,
    isRenting = status?.isRenting == 1,
    isReturning = status?.isReturning == 1,
    lastReported = status?.lastReported ?: 0L,
    lastUpdated = updatedAt
)

fun StationEntity.toDomain(): Station = Station(
    stationId = stationId,
    name = name,
    lat = lat,
    lon = lon,
    capacity = capacity,
    numBikesAvailable = numBikesAvailable,
    numDocksAvailable = numDocksAvailable,
    mechanicalBikes = mechanicalBikes,
    electricBikes = electricBikes,
    isInstalled = isInstalled,
    isRenting = isRenting,
    isReturning = isReturning,
    lastReported = lastReported,
    lastUpdated = lastUpdated
)
