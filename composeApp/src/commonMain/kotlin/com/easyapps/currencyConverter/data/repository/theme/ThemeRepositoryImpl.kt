package com.easyapps.currencyConverter.data.repository.theme

import com.easyapps.currencyConverter.core.common.getDispatcherAsIO
import com.easyapps.currencyConverter.data.localDataSource.themeSettings.ThemeSettingsLDS
import com.easyapps.currencyConverter.data.repository.theme.models.DarkMode
import com.easyapps.currencyConverter.data.repository.theme.models.ThemeColor
import com.easyapps.currencyConverter.ui.theme.theme.isDynamicColorAvailablePlatform
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Job
import kotlin.coroutines.CoroutineContext

class ThemeRepositoryImpl(
    private val lds: ThemeSettingsLDS
) : ThemeRepository, CoroutineScope {

    override val coroutineContext: CoroutineContext = getDispatcherAsIO() + Job()

    override var isRealDarkTheme: Boolean? = null

    override val isDynamicColorAvailable: Boolean = isDynamicColorAvailablePlatform

    override val isDynamicColorEnabledStateFlow = lds.isDynamicColorEnabledStateFlow

    override var isDynamicColorEnabled: Boolean
        get() = lds.isDynamicColorEnabled
        set(value) {
            lds.isDynamicColorEnabled = value
        }

    override val darkModeStateFlow = lds.darkModeStateFlow

    override var darkMode: DarkMode
        get() = lds.darkMode
        set(value) {
            lds.darkMode = value
        }

    override val themeColorStateFlow = lds.themeColorStateFlow

    override var themeColor: ThemeColor
        get() = lds.themeColor
        set(value) {
            lds.themeColor = value
        }
}