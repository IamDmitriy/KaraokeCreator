package com.easyapps.currencyConverter.data.localDataSource.themeSettings

import com.easyapps.currencyConverter.data.repository.theme.models.DarkMode
import com.easyapps.currencyConverter.data.repository.theme.models.ThemeColor
import com.russhwolf.settings.Settings
import com.russhwolf.settings.set
import kotlinx.coroutines.flow.MutableStateFlow

class ThemeSettingsLDSImpl(
    private val settings: Settings
) : ThemeSettingsLDS {

    companion object {
        private const val DARK_MODE_KEY = "tsldsi_dark_mode"
        private const val THEME_COLOR_KEY = "tsldsi_theme_color"
        private const val IS_DYNAMIC_COLOR_ENABLED_KEY = "tsldsi_is_dynamic_color_enabled"

        private val defaultDarkMode: DarkMode = DarkMode.LIGHT
        private val defaultThemeColor: ThemeColor = ThemeColor.GREEN
        private const val DEFAULT_IS_DYNAMIC_COLOR_ENABLED: Boolean = false
    }

    override val isDynamicColorEnabledStateFlow: MutableStateFlow<Boolean> = MutableStateFlow(
        value = settings.getBoolean(
            key = IS_DYNAMIC_COLOR_ENABLED_KEY,
            defaultValue = DEFAULT_IS_DYNAMIC_COLOR_ENABLED
        )
    )

    override var isDynamicColorEnabled: Boolean
        get() = isDynamicColorEnabledStateFlow.value
        set(value) {
            if (value == isDynamicColorEnabled) return
            isDynamicColorEnabledStateFlow.value = value
            settings.set(
                key = IS_DYNAMIC_COLOR_ENABLED_KEY,
                value = value
            )
        }

    override val darkModeStateFlow: MutableStateFlow<DarkMode> = MutableStateFlow(
        value = settings.getStringOrNull(
            key = DARK_MODE_KEY
        )?.let {
            DarkMode.valueOf(it)
        } ?: defaultDarkMode
    )

    override var darkMode: DarkMode
        get() = darkModeStateFlow.value
        set(value) {
            if (value == darkMode) return
            darkModeStateFlow.value = value
            settings.set(
                key = DARK_MODE_KEY,
                value = value.name
            )
        }

    override val themeColorStateFlow: MutableStateFlow<ThemeColor> = MutableStateFlow(
        value = settings.getStringOrNull(
            key = THEME_COLOR_KEY
        )?.let {
            ThemeColor.valueOf(it)
        } ?: defaultThemeColor
    )
    override var themeColor: ThemeColor
        get() = themeColorStateFlow.value
        set(value) {
            if (value == themeColor) return
            themeColorStateFlow.value = value
            settings.set(
                key = THEME_COLOR_KEY,
                value = value.name
            )
        }

    override fun reset() {
        darkMode = defaultDarkMode
        themeColor = defaultThemeColor
        isDynamicColorEnabled = DEFAULT_IS_DYNAMIC_COLOR_ENABLED
    }

}