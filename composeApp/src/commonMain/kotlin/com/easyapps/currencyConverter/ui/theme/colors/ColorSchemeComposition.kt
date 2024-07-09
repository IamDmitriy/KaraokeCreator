package com.easyapps.currencyConverter.ui.theme.colors

import androidx.compose.runtime.Composable
import androidx.compose.runtime.ProvidableCompositionLocal
import androidx.compose.runtime.staticCompositionLocalOf
import com.easyapps.currencyConverter.ui.splash.SystemUIConfig
import com.easyapps.currencyConverter.ui.theme.colors.colorSchemes.customLightColorScheme

val LocalMainColorScheme = staticCompositionLocalOf {
    customLightColorScheme
}

val LocalSystemUI: ProvidableCompositionLocal<SystemUI> =
    staticCompositionLocalOf {
        SystemUIMock
    }

// TODO move it somewhere
interface SystemUI {
    @Composable
    fun setSystemUIConfig(
        systemUIConfig: SystemUIConfig
    )
}

object SystemUIMock : SystemUI {
    @Composable
    override fun setSystemUIConfig(systemUIConfig: SystemUIConfig) = Unit
}

