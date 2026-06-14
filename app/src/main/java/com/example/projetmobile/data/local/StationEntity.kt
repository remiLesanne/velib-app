package com.example.projetmobile.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "stations")
data class StationEntity(
    @PrimaryKey val stationId: Long,
    // Données statiques (station_information)
    val name: String,
    val lat: Double,
    val lon: Double,
    val capacity: Int,
    // Dernier statut connu (station_status) — mis à jour à chaque refresh réseau
    val numBikesAvailable: Int = 0,
    val numDocksAvailable: Int = 0,
    val mechanicalBikes: Int = 0,
    val electricBikes: Int = 0,
    val isInstalled: Boolean = false,
    val isRenting: Boolean = false,
    val isReturning: Boolean = false,
    val lastReported: Long = 0L,
    val lastUpdated: Long = 0L
)
