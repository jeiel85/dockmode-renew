package com.example.standby

import com.example.domain.model.CalendarEventSummary
import com.example.domain.model.CalendarPermissionState
import com.example.domain.model.ChargingState
import com.example.domain.model.ClockStyle

data class StandbyUiState(
    val nowMillis: Long = System.currentTimeMillis(),
    val chargingState: ChargingState = ChargingState.Unknown,
    val clockStyle: ClockStyle = ClockStyle.Minimal,
    val showCalendar: Boolean = true,
    val burnInGuard: Boolean = true,
    val calendarPermissionState: CalendarPermissionState = CalendarPermissionState.Unknown,
    val nextEvent: CalendarEventSummary? = null,
    val todayEvents: List<CalendarEventSummary> = emptyList(),
    val calendarLoadFailed: Boolean = false,
    val isLoadingEvents: Boolean = false,
)

enum class StandbyLaunchMode {
    Activity,
    Dream,
}
