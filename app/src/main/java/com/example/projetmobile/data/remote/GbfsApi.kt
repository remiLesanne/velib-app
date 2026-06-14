package com.example.projetmobile.data.remote

import com.example.projetmobile.data.remote.dto.GbfsResponse
import com.example.projetmobile.data.remote.dto.StationInformationData
import com.example.projetmobile.data.remote.dto.StationStatusData
import retrofit2.http.GET

interface GbfsApi {

    @GET("station_information.json")
    suspend fun getStationInformation(): GbfsResponse<StationInformationData>

    @GET("station_status.json")
    suspend fun getStationStatus(): GbfsResponse<StationStatusData>
}
