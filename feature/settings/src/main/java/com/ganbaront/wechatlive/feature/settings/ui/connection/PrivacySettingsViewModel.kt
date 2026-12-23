package com.ganbaront.wechatlive.feature.settings.ui.connection

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import jakarta.inject.Inject
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import com.ganbaront.wechatlive.core.data.model.ConnectionMode
import com.ganbaront.wechatlive.core.data.repository.ConnectionSettingsRepository

@HiltViewModel
class ConnectionSettingsViewModel @Inject constructor(
    private val repository: ConnectionSettingsRepository
) : ViewModel() {

    val connectionMode = repository.connectionMode
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), ConnectionMode.WiFiLan)

    fun setConnectionMode(mode: ConnectionMode) {
        viewModelScope.launch { repository.setConnectionMode(mode) }
    }
}