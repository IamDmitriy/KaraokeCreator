package com.easyapps.currencyConverter.ui.theme.colors.model

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.AnimationSpec
import androidx.compose.animation.core.tween
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.ui.graphics.Color

@Immutable
data class CustomColorScheme(
    val isDark: Boolean,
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

    private val animationSpec: AnimationSpec<Color> = tween(durationMillis = 500)

    @Composable
    fun animateColor(
        targetValue: Color,
        finishedListener: ((Color) -> Unit)? = null
    ) = animateColorAsState(
        targetValue = targetValue,
        animationSpec = animationSpec,
        label = "Color animation",
        finishedListener = finishedListener
    ).value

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

