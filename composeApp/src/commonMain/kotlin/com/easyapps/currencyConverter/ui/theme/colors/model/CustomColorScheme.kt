package com.easyapps.currencyConverter.ui.theme.colors.model

import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.ui.graphics.Color
import com.easyapps.currencyConverter.core.ui.animateColor

@Immutable
data class CustomColorScheme(
    val isDark: Boolean,
    val positive: Color,
    val negative: Color,
    val premium: Color,
    val primary: Color,
    val primaryDark: Color,
    val accentColor: Color,
    val background: Color,
    val surface: Color,
    val ripple: Color,
    val error: Color,
    val onPrimary: Color,
    val onBackground: Color,
    val onSurface: Color,
    val secondary: Color
) {
    @Composable
    fun switch() = copy(
        isDark = isDark,
        secondary = animateColor(targetValue = secondary),
        primary = animateColor(targetValue = primary),
        primaryDark = animateColor(targetValue = primaryDark),
        accentColor = animateColor(targetValue = accentColor),
        background = animateColor(targetValue = background),
        surface = animateColor(targetValue = surface),
        ripple = animateColor(targetValue = ripple),
        error = animateColor(targetValue = error),
        onPrimary = animateColor(targetValue = onPrimary),
        onBackground = animateColor(targetValue = onBackground),
        onSurface = animateColor(targetValue = onSurface)
    )
}

