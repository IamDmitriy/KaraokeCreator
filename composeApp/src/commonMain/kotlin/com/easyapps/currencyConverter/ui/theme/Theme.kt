package com.easyapps.currencyConverter.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.text.selection.TextSelectionColors
import androidx.compose.material.ContentAlpha
import androidx.compose.material.MaterialTheme
import androidx.compose.material.TextFieldColors
import androidx.compose.material.TextFieldDefaults
import androidx.compose.material.darkColors
import androidx.compose.material.lightColors
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

@Composable
fun MainTheme(
    isDarkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colors = if (isDarkTheme) darkColors() else lightColors()
    ) {
        content()
    }
}

@Composable
fun TextFieldDefaults.textFieldColorsOnPrimary(): TextFieldColors = with(MaterialTheme) {
    return textFieldColors(
        backgroundColor = Color.Transparent,
        leadingIconColor = colors.onPrimary,
        trailingIconColor = colors.onPrimary,
        focusedIndicatorColor = Color.Transparent,
        textColor = colors.onPrimary,
        cursorColor = colors.secondary,
        placeholderColor = colors.onPrimary,
        errorCursorColor = Color.Green
    )
}

val CustomTextSelectionColors: TextSelectionColors
    @Composable
    get() = with(MaterialTheme) {
        TextSelectionColors(
            handleColor = colors.secondary,
            backgroundColor = colors.secondary.copy(alpha = ContentAlpha.disabled)
        )
    }