package com.easyapps.currencyConverter.ui.theme.colors

import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import com.easyapps.currencyConverter.ui.theme.colors.model.MainColorScheme

val mainDarkColorScheme: MainColorScheme = TODO()

val mainLightColorScheme: MainColorScheme = TODO()

val materialLightColorScheme = lightColorScheme(
    primary = mainDarkColorScheme.primary
)
val materialDarkColorScheme = darkColorScheme(
    primary = mainLightColorScheme.primary
)