package com.example.settings

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.AppContainer
import com.example.data.settings.SettingsRepository
import com.example.domain.model.ClockStyle
import com.example.domain.model.DockModeSettings
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class SettingsViewModel(
    private val repository: SettingsRepository,
) : ViewModel() {

    val settings: StateFlow<DockModeSettings> = repository.settings
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000L), DockModeSettings())

    fun setClockStyle(style: ClockStyle) = viewModelScope.launch { repository.setClockStyle(style) }

    fun setShowCalendar(enabled: Boolean) = viewModelScope.launch { repository.setShowCalendar(enabled) }

    fun setNightMode(enabled: Boolean) = viewModelScope.launch { repository.setNightMode(enabled) }

    fun setBurnInGuard(enabled: Boolean) = viewModelScope.launch { repository.setBurnInGuard(enabled) }

    fun setKeepScreenOn(enabled: Boolean) = viewModelScope.launch { repository.setKeepScreenOn(enabled) }

    class Factory(private val container: AppContainer) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            require(modelClass.isAssignableFrom(SettingsViewModel::class.java)) {
                "Unknown ViewModel class: $modelClass"
            }
            return SettingsViewModel(container.settingsRepository) as T
        }
    }
}
