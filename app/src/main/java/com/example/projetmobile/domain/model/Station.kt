package com.example.projetmobile.domain.model

data class Station(
    val stationId: Long,
    val name: String,
    val lat: Double,
    val lon: Double,
    val capacity: Int,
    val numBikesAvailable: Int,
    val numDocksAvailable: Int,
    val mechanicalBikes: Int,
    val electricBikes: Int,
    val isInstalled: Boolean,
    val isRenting: Boolean,
    val isReturning: Boolean,
    val lastReported: Long,
    val lastUpdated: Long
)
