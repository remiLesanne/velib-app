package com.example.projetmobile.data.remote.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class GbfsResponse<T>(
    @SerialName("lastUpdatedOther") val lastUpdated: Long,
    @SerialName("ttl") val ttl: Int,
    @SerialName("data") val data: T
)
