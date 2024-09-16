package com.easyapps.currencyConverter.ui.theme.colors.colorSchemes

import com.easyapps.currencyConverter.ui.theme.colors.model.CustomColorScheme
import com.easyapps.currencyConverter.ui.theme.colors.palette.Black
import com.easyapps.currencyConverter.ui.theme.colors.palette.Blue
import com.easyapps.currencyConverter.ui.theme.colors.palette.BlueDark
import com.easyapps.currencyConverter.ui.theme.colors.palette.Gray
import com.easyapps.currencyConverter.ui.theme.colors.palette.GrayLight
import com.easyapps.currencyConverter.ui.theme.colors.palette.GrayLight2
import com.easyapps.currencyConverter.ui.theme.colors.palette.Green
import com.easyapps.currencyConverter.ui.theme.colors.palette.Red
import com.easyapps.currencyConverter.ui.theme.colors.palette.White
import com.easyapps.currencyConverter.ui.theme.colors.palette.Yellow

val customDarkColorScheme: CustomColorScheme = CustomColorScheme(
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
    onSurface = White,
    positive = Green,
    negative = Red,
    premium = Yellow
)

val customLightColorScheme: CustomColorScheme = CustomColorScheme(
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
    onSurface = Black,
    positive = Green,
    negative = Red,
    premium = Yellow
)