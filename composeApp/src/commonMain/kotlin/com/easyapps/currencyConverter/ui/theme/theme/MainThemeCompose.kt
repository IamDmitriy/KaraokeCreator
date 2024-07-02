package com.easyapps.currencyConverter.ui.theme.theme

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.AnimationSpec
import androidx.compose.animation.core.tween
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material.ripple.LocalRippleTheme
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.graphics.Color
import com.easyapps.currencyConverter.data.repository.theme.models.DarkMode
import com.easyapps.currencyConverter.data.repository.theme.models.ThemeColor
import com.easyapps.currencyConverter.ui.theme.colors.LocalMainColorScheme
import com.easyapps.currencyConverter.ui.theme.colors.mainDarkColorScheme
import com.easyapps.currencyConverter.ui.theme.colors.mainLightColorScheme
import greenDarkScheme
import greenLightScheme

expect val isDynamicColorAvailable: Boolean

@Composable
expect fun MainThemeCompose(
    darkMode: DarkMode,
    themeColor: ThemeColor,
    isDynamicColorEnabled: Boolean,
    content: @Composable () -> Unit
)

@Composable
fun CommonMainThemeCompose(
    isDarkTheme: Boolean,
    themeColor: ThemeColor,
    dynamicColorScheme: ColorScheme?,
    onSchemeSelected: (colorScheme: ColorScheme) -> Unit = {},
    content: @Composable () -> Unit
) {

    val lightColorScheme = dynamicColorScheme
        ?: when (themeColor) {
            ThemeColor.RED -> TODO()
            ThemeColor.ORANGE -> TODO()
            ThemeColor.YELLOW -> TODO()
            ThemeColor.GREEN -> greenLightScheme
            ThemeColor.LIGHT_BLUE -> TODO()
            ThemeColor.BLUE -> TODO()
            ThemeColor.PURPLE -> TODO()
        }

    val darkColorScheme = dynamicColorScheme ?: when (themeColor) {
        ThemeColor.RED -> TODO()
        ThemeColor.ORANGE -> TODO()
        ThemeColor.YELLOW -> TODO()
        ThemeColor.GREEN -> greenDarkScheme
        ThemeColor.LIGHT_BLUE -> TODO()
        ThemeColor.BLUE -> TODO()
        ThemeColor.PURPLE -> TODO()
    }

    val mainColorScheme = (if (isDarkTheme) mainDarkColorScheme else mainLightColorScheme).switch()
    val materialColorScheme = (if (isDarkTheme) lightColorScheme else darkColorScheme).switch()

    LaunchedEffect(materialColorScheme) {
        onSchemeSelected(materialColorScheme)
    }

    MaterialTheme(colorScheme = materialColorScheme) {
        CompositionLocalProvider(
            LocalRippleTheme provides CustomRippleTheme(color = mainColorScheme.ripple),
            LocalMainColorScheme provides mainColorScheme
        ) {
            content()
        }
    }
}

@Composable
fun DarkMode.isDarkTheme(): Boolean {
    return when (this) {
        DarkMode.LIGHT -> false
        DarkMode.DARK -> true
        DarkMode.SYSTEM -> isSystemInDarkTheme()
    }
}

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
fun ColorScheme.switch() = copy(
    primary = animateColor(targetValue = primary),
    onPrimary = animateColor(targetValue = onPrimary),
    primaryContainer = animateColor(targetValue = primaryContainer),
    onPrimaryContainer = animateColor(targetValue = onPrimaryContainer),
    inversePrimary = animateColor(targetValue = inversePrimary),
    secondary = animateColor(targetValue = secondary),
    onSecondary = animateColor(targetValue = onSecondary),
    secondaryContainer = animateColor(targetValue = secondaryContainer),
    onSecondaryContainer = animateColor(targetValue = onSecondaryContainer),
    tertiary = animateColor(targetValue = tertiary),
    onTertiary = animateColor(targetValue = onTertiary),
    tertiaryContainer = animateColor(targetValue = tertiaryContainer),
    onTertiaryContainer = animateColor(targetValue = onTertiaryContainer),
    background = animateColor(targetValue = background),
    onBackground = animateColor(targetValue = onBackground),
    surface = animateColor(targetValue = surface),
    onSurface = animateColor(targetValue = onSurface),
    surfaceVariant = animateColor(targetValue = surfaceVariant),
    onSurfaceVariant = animateColor(targetValue = onSurfaceVariant),
    surfaceTint = animateColor(targetValue = surfaceTint),
    inverseSurface = animateColor(targetValue = inverseSurface),
    inverseOnSurface = animateColor(targetValue = inverseOnSurface),
    error = animateColor(targetValue = error),
    onError = animateColor(targetValue = onError),
    errorContainer = animateColor(targetValue = errorContainer),
    onErrorContainer = animateColor(targetValue = onErrorContainer),
    outline = animateColor(targetValue = outline),
    outlineVariant = animateColor(targetValue = outlineVariant),
    scrim = animateColor(targetValue = scrim),
    surfaceBright = animateColor(targetValue = surfaceBright),
    surfaceDim = animateColor(targetValue = surfaceDim),
    surfaceContainer = animateColor(targetValue = surfaceContainer),
    surfaceContainerHigh = animateColor(targetValue = surfaceContainerHigh),
    surfaceContainerHighest = animateColor(targetValue = surfaceContainerHighest),
    surfaceContainerLow = animateColor(targetValue = surfaceContainerLow),
    surfaceContainerLowest = animateColor(targetValue = surfaceContainerLowest),
)