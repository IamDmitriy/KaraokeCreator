package com.easyapps.currencyConverter.ui.theme.theme

import androidx.compose.material.ripple.LocalRippleTheme
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import blueDarkScheme
import blueLightScheme
import com.easyapps.currencyConverter.core.ui.switch
import com.easyapps.currencyConverter.core.ui.systemUI.SystemUIState
import com.easyapps.currencyConverter.data.repository.theme.models.DarkMode
import com.easyapps.currencyConverter.data.repository.theme.models.ThemeColor
import com.easyapps.currencyConverter.ui.theme.colors.LocalCustomColorScheme
import com.easyapps.currencyConverter.ui.theme.colors.colorSchemes.customDarkColorScheme
import com.easyapps.currencyConverter.ui.theme.colors.colorSchemes.customLightColorScheme
import greenDarkScheme
import greenLightScheme
import lightBlueDarkScheme
import lightBlueLightScheme
import orangeDarkScheme
import orangeLightScheme
import purpleDarkScheme
import purpleLightScheme
import redDarkScheme
import redLightScheme
import yellowDarkScheme
import yellowLightScheme

expect val isDynamicColorAvailablePlatform: Boolean

@Composable
expect fun PlatformMainThemeCompose(
    darkMode: DarkMode = DarkMode.LIGHT,
    themeColor: ThemeColor = ThemeColor.GREEN,
    isDynamicColorEnabled: Boolean = false,
    content: @Composable (
        onSystemUIStateChanged: (systemUIState: SystemUIState) -> Unit
    ) -> Unit
)

@Composable
fun CommonMainThemeCompose(
    isDarkTheme: Boolean,
    themeColor: ThemeColor,
    dynamicColorScheme: ColorScheme?,
    onSystemUIConfigChanged: (systemUIState: SystemUIState) -> Unit,
    content: @Composable (
        onSystemUIConfigChanged: (systemUIState: SystemUIState) -> Unit
    ) -> Unit
) {
    val lightColorScheme = dynamicColorScheme
        ?: when (themeColor) {
            ThemeColor.RED -> redLightScheme
            ThemeColor.ORANGE -> orangeLightScheme
            ThemeColor.YELLOW -> yellowLightScheme
            ThemeColor.GREEN -> greenLightScheme
            ThemeColor.LIGHT_BLUE -> lightBlueLightScheme
            ThemeColor.BLUE -> blueLightScheme
            ThemeColor.PURPLE -> purpleLightScheme
        }

    val darkColorScheme = dynamicColorScheme ?: when (themeColor) {
        ThemeColor.RED -> redDarkScheme
        ThemeColor.ORANGE -> orangeDarkScheme
        ThemeColor.YELLOW -> yellowDarkScheme
        ThemeColor.GREEN -> greenDarkScheme
        ThemeColor.LIGHT_BLUE -> lightBlueDarkScheme
        ThemeColor.BLUE -> blueDarkScheme
        ThemeColor.PURPLE -> purpleDarkScheme
    }

    val customColorScheme =
        (if (isDarkTheme) customDarkColorScheme else customLightColorScheme).switch()
    val materialColorScheme = (if (isDarkTheme) lightColorScheme else darkColorScheme).switch()

    MaterialTheme(colorScheme = materialColorScheme) {
        CompositionLocalProvider(
            LocalRippleTheme provides CustomRippleTheme(color = customColorScheme.ripple),
            LocalCustomColorScheme provides customColorScheme
        ) {
            content(
                onSystemUIConfigChanged
            )
        }
    }
}