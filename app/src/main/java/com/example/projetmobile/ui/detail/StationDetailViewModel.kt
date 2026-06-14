package com.example.projetmobile.ui.detail

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.projetmobile.data.repository.StationRepository
import com.example.projetmobile.domain.model.Station
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class StationDetailViewModel @Inject constructor(
    private val repository: StationRepository,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val stationId: Long = checkNotNull(savedStateHandle["stationId"])

    val station: StateFlow<Station?> = repository.observeStation(stationId)
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), null)

    val isFavorite: StateFlow<Boolean> = repository.isFavorite(stationId)
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), false)

    fun toggleFavorite() {
        viewModelScope.launch {
            if (isFavorite.value) {
                repository.removeFavorite(stationId)
            } else {
                repository.addFavorite(stationId)
            }
        }
    }
}
