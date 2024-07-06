package com.easyapps.currencyConverter.ui.theme.theme

import androidx.compose.material.ripple.LocalRippleTheme
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import com.easyapps.currencyConverter.core.ui.switch
import com.easyapps.currencyConverter.data.repository.theme.models.DarkMode
import com.easyapps.currencyConverter.data.repository.theme.models.ThemeColor
import com.easyapps.currencyConverter.ui.theme.colors.LocalMainColorScheme
import com.easyapps.currencyConverter.ui.theme.colors.LocalSystemUIController
import com.easyapps.currencyConverter.ui.theme.colors.SystemUIController
import com.easyapps.currencyConverter.ui.theme.colors.colorSchemes.customDarkColorScheme
import com.easyapps.currencyConverter.ui.theme.colors.colorSchemes.customLightColorScheme
import greenDarkScheme
import greenLightScheme

expect val isDynamicColorAvailable: Boolean

@Composable
expect fun MainThemeCompose(
    darkMode: DarkMode = DarkMode.LIGHT,
    themeColor: ThemeColor = ThemeColor.GREEN,
    isDynamicColorEnabled: Boolean = false,
    content: @Composable () -> Unit
)

@Composable
fun CommonMainThemeCompose(
    isDarkTheme: Boolean,
    themeColor: ThemeColor,
    dynamicColorScheme: ColorScheme?,
    onSchemeSelected: (colorScheme: ColorScheme) -> Unit = {},
    systemUIController: SystemUIController,
    content: @Composable () -> Unit
) {
    val lightColorScheme = dynamicColorScheme
        ?: when (themeColor) {
            ThemeColor.RED -> greenLightScheme
            ThemeColor.ORANGE -> greenLightScheme
            ThemeColor.YELLOW -> greenLightScheme
            ThemeColor.GREEN -> greenLightScheme
            ThemeColor.LIGHT_BLUE -> greenLightScheme
            ThemeColor.BLUE -> greenLightScheme
            ThemeColor.PURPLE -> greenLightScheme
        }

    val darkColorScheme = dynamicColorScheme ?: when (themeColor) {
        ThemeColor.RED -> greenDarkScheme
        ThemeColor.ORANGE -> greenDarkScheme
        ThemeColor.YELLOW -> greenDarkScheme
        ThemeColor.GREEN -> greenDarkScheme
        ThemeColor.LIGHT_BLUE -> greenDarkScheme
        ThemeColor.BLUE -> greenDarkScheme
        ThemeColor.PURPLE -> greenDarkScheme
    }

    val customColorScheme =
        (if (isDarkTheme) customDarkColorScheme else customLightColorScheme).switch()
    val materialColorScheme = (if (isDarkTheme) lightColorScheme else darkColorScheme).switch()

    LaunchedEffect(materialColorScheme) {
        onSchemeSelected(materialColorScheme)
    }

    MaterialTheme(colorScheme = materialColorScheme) {
        CompositionLocalProvider(
            LocalRippleTheme provides CustomRippleTheme(color = customColorScheme.ripple),
            LocalMainColorScheme provides customColorScheme,
            LocalSystemUIController provides systemUIController
        ) {
            content()
        }
    }
}