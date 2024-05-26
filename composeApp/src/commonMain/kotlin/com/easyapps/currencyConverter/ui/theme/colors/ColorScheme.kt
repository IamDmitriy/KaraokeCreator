package com.easyapps.currencyConverter.ui.theme.colors

import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import com.easyapps.currencyConverter.ui.theme.colors.model.MainColorScheme

val mainDarkColorScheme: MainColorScheme = MainColorScheme(
    isDark = true,
    primary = Blue,
    secondary = BlueDark,
    primaryDark = BlueDark,
    accentColor = Yellow,
    background = Gray,
    surface = GrayLight,
    ripple = GrayLight,
    error = Red,
    onPrimary = White,
    onBackground = White,
    onSurface = White
)

val mainLightColorScheme: MainColorScheme = MainColorScheme(
    isDark = false,
    primary = Blue,
    primaryDark = BlueDark,
    secondary = BlueDark,
    accentColor = Yellow,
    background = GrayLight2,
    surface = White,
    ripple = GrayLight,
    error = Red,
    onPrimary = White,
    onBackground = Black,
    onSurface = Black
)

val materialLightColorScheme = lightColorScheme(
    primary = mainDarkColorScheme.accentColor,

    )
val materialDarkColorScheme = darkColorScheme(
    primary = mainLightColorScheme.accentColor
)