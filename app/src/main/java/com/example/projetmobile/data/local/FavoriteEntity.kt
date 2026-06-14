package com.example.projetmobile.data.local

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.PrimaryKey

@Entity(
    tableName = "favorites",
    foreignKeys = [
        ForeignKey(
            entity = StationEntity::class,
            parentColumns = ["stationId"],
            childColumns = ["stationId"],
            onDelete = ForeignKey.CASCADE  // supprime le favori si la station disparaît
        )
    ]
)
data class FavoriteEntity(
    @PrimaryKey val stationId: Long
)
