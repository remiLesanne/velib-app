package com.example.projetmobile.ui.settings

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.projetmobile.data.preferences.SettingsRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SettingsViewModel @Inject constructor(
    private val settingsRepository: SettingsRepository
) : ViewModel() {

    val radiusMeters: StateFlow<Int> = settingsRepository.observeRadius()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 500)

    fun setRadius(meters: Int) {
        viewModelScope.launch {
            settingsRepository.setRadius(meters)
        }
    }
}
