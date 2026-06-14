package com.example.projetmobile.ui.nearby

import android.annotation.SuppressLint
import android.content.Context
import android.location.Location
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.projetmobile.data.preferences.SettingsRepository
import com.example.projetmobile.data.repository.StationRepository
import com.example.projetmobile.domain.model.Station
import com.google.android.gms.location.LocationServices
import com.google.android.gms.location.Priority
import com.google.android.gms.tasks.CancellationTokenSource
import dagger.hilt.android.lifecycle.HiltViewModel
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject
import kotlin.math.atan2
import kotlin.math.cos
import kotlin.math.sin
import kotlin.math.sqrt

@HiltViewModel
class NearbyViewModel @Inject constructor(
    private val stationRepository: StationRepository,
    private val settingsRepository: SettingsRepository,
    @ApplicationContext context: Context
) : ViewModel() {

    data class NearbyStation(
        val station: Station,
        val distanceMeters: Float
    )

    private val fusedLocationClient = LocationServices.getFusedLocationProviderClient(context)

    private val _userLocation = MutableStateFlow<Location?>(null)
    val userLocation: StateFlow<Location?> = _userLocation.asStateFlow()

    private val _isLocating = MutableStateFlow(false)
    val isLocating: StateFlow<Boolean> = _isLocating.asStateFlow()

    val radiusMeters: StateFlow<Int> = settingsRepository.observeRadius()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 500)

    val nearbyStations: StateFlow<List<NearbyStation>> = combine(
        stationRepository.observeStations(),
        _userLocation,
        radiusMeters
    ) { stations, location, radius ->
        location ?: return@combine emptyList()
        stations
            .map { NearbyStation(it, haversineMeters(location.latitude, location.longitude, it.lat, it.lon)) }
            .filter { it.distanceMeters <= radius }
            .sortedBy { it.distanceMeters }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    private var locationCts = CancellationTokenSource()

    @SuppressLint("MissingPermission")
    fun fetchLocation() {
        locationCts.cancel()
        locationCts = CancellationTokenSource()
        _isLocating.value = true
        fusedLocationClient.getCurrentLocation(Priority.PRIORITY_HIGH_ACCURACY, locationCts.token)
            .addOnSuccessListener { location ->
                _userLocation.value = location
                _isLocating.value = false
            }
            .addOnFailureListener {
                _isLocating.value = false
            }
    }

    override fun onCleared() {
        super.onCleared()
        locationCts.cancel()
    }

    private fun haversineMeters(lat1: Double, lon1: Double, lat2: Double, lon2: Double): Float {
        val R = 6_371_000.0
        val φ1 = Math.toRadians(lat1)
        val φ2 = Math.toRadians(lat2)
        val Δφ = Math.toRadians(lat2 - lat1)
        val Δλ = Math.toRadians(lon2 - lon1)
        val a = sin(Δφ / 2) * sin(Δφ / 2) + cos(φ1) * cos(φ2) * sin(Δλ / 2) * sin(Δλ / 2)
        val c = 2 * atan2(sqrt(a), sqrt(1 - a))
        return (R * c).toFloat()
    }
}
