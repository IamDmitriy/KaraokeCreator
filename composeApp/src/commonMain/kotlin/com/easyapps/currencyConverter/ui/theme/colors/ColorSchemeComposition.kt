package com.easyapps.currencyConverter.ui.theme.colors

import androidx.compose.runtime.Composable
import androidx.compose.runtime.ProvidableCompositionLocal
import androidx.compose.runtime.staticCompositionLocalOf
import com.easyapps.currencyConverter.ui.splash.SystemUIConfig
import com.easyapps.currencyConverter.ui.theme.colors.colorSchemes.customLightColorScheme


val LocalMainColorScheme = staticCompositionLocalOf {
    customLightColorScheme
}

val LocalSystemUIController: ProvidableCompositionLocal<SystemUIController> =
    staticCompositionLocalOf {
        SystemUIControllerMock
    }

// TODO move it somewhere
interface SystemUIController {
    @Composable
    fun setSystemUIConfig(
        systemUIConfig: SystemUIConfig
    )
}

object SystemUIControllerMock : SystemUIController {
    @Composable
    override fun setSystemUIConfig(systemUIConfig: SystemUIConfig) = Unit
}

