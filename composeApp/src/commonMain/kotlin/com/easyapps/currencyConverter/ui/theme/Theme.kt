package com.easyapps.currencyConverter.ui.theme

import androidx.compose.foundation.text.selection.TextSelectionColors
import androidx.compose.runtime.Composable
import com.easyapps.currencyConverter.ui.theme.theme.CustomTheme

val CustomTextSelectionColors: TextSelectionColors
    @Composable
    get() = with(CustomTheme) {
        TextSelectionColors(
            handleColor = colors.secondary,
            backgroundColor = colors.secondary
        )
    }