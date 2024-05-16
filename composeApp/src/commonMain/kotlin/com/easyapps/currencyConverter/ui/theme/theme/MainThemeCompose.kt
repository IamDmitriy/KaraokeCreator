package com.easyapps.currencyConverter.ui.theme.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material.ripple.LocalRippleTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import com.easyapps.currencyConverter.ui.theme.colors.LocalMainColorScheme
import com.easyapps.currencyConverter.ui.theme.colors.mainDarkColorScheme
import com.easyapps.currencyConverter.ui.theme.colors.mainLightColorScheme
import com.easyapps.currencyConverter.ui.theme.colors.materialDarkColorScheme
import com.easyapps.currencyConverter.ui.theme.colors.materialLightColorScheme

@Composable
fun MainThemeCompose(
    isDarkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val mainColorScheme = (if (isDarkTheme) mainDarkColorScheme else mainLightColorScheme).switch()
    val materialColorScheme = if (isDarkTheme) materialDarkColorScheme else materialLightColorScheme

    MaterialTheme(colorScheme = materialColorScheme) {
        CompositionLocalProvider(
            LocalRippleTheme provides CustomRippleTheme(color = mainColorScheme.ripple),
            LocalMainColorScheme provides mainColorScheme
        ) {
            content()
        }
    }
}