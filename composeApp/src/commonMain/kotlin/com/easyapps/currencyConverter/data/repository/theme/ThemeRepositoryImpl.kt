package com.easyapps.currencyConverter.data.repository.theme

import com.easyapps.currencyConverter.core.common.getDispatcherAsIO
import com.easyapps.currencyConverter.data.repository.premium.PremiumRepository
import com.easyapps.currencyConverter.data.repository.theme.models.DarkMode
import com.easyapps.currencyConverter.data.repository.theme.models.ThemeColor
import com.easyapps.currencyConverter.ui.theme.theme.isDynamicColorAvailablePlatform
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlin.coroutines.CoroutineContext

class ThemeRepositoryImpl(
    premiumRepository: PremiumRepository
) : ThemeRepository, CoroutineScope {

    override val coroutineContext: CoroutineContext = getDispatcherAsIO() + Job()

    init {
        premiumRepository.isPremiumStateFlow.onEach { isPremium ->
            if (!isPremium) reset()
        }.launchIn(
            scope = this
        )
    }

    private fun reset() {
        darkMode = defaultDarkMode
        themeColor = defaultThemeColor
        isDynamicColorEnabled = defaultIsDynamicColorEnabled
    }

    override val defaultDarkMode: DarkMode = DarkMode.LIGHT
    override val defaultThemeColor: ThemeColor = ThemeColor.GREEN
    override val defaultIsDynamicColorEnabled: Boolean = false
    override val isDynamicColorAvailable: Boolean = isDynamicColorAvailablePlatform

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