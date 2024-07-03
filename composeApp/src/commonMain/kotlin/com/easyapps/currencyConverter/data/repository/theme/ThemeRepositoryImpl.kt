package com.easyapps.currencyConverter.data.repository.theme

import com.easyapps.currencyConverter.data.repository.theme.models.DarkMode
import com.easyapps.currencyConverter.data.repository.theme.models.ThemeColor
import kotlinx.coroutines.flow.MutableStateFlow

class ThemeRepositoryImpl : ThemeRepository {

    override val isDynamicColorEnabledStateFlow: MutableStateFlow<Boolean> = MutableStateFlow(false)
    override var isDynamicColorEnabled: Boolean
        get() = isDynamicColorEnabledStateFlow.value
        set(value) {
            isDynamicColorEnabledStateFlow.value = value
        }

    override val darkModeStateFlow: MutableStateFlow<DarkMode> =
        MutableStateFlow(value = DarkMode.LIGHT)


    override var darkMode: DarkMode
        get() = darkModeStateFlow.value
        set(value) {
            darkModeStateFlow.value = value
        }

    override val themeColorStateFlow: MutableStateFlow<ThemeColor> =
        MutableStateFlow(value = ThemeColor.GREEN)
    override var themeColor: ThemeColor
        get() = themeColorStateFlow.value
        set(value) {
            themeColorStateFlow.value = value
        }
}