package com.example

import android.app.Application
import com.example.data.battery.BatteryStateRepository
import com.example.data.calendar.CalendarRepository
import com.example.data.settings.SettingsRepository

class DockModeApplication : Application() {
    val container: AppContainer by lazy { DefaultAppContainer(this) }
}

interface AppContainer {
    val batteryStateRepository: BatteryStateRepository
    val calendarRepository: CalendarRepository
    val settingsRepository: SettingsRepository
}

private class DefaultAppContainer(application: Application) : AppContainer {
    override val batteryStateRepository: BatteryStateRepository =
        BatteryStateRepository(application.applicationContext)
    override val calendarRepository: CalendarRepository =
        CalendarRepository(application.applicationContext)
    override val settingsRepository: SettingsRepository =
        SettingsRepository(application.applicationContext)
}
