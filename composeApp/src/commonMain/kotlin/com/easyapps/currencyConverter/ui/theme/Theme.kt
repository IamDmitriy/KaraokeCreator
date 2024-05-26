package com.easyapps.currencyConverter.ui.theme

import androidx.compose.foundation.text.selection.TextSelectionColors
import androidx.compose.runtime.Composable
import com.easyapps.currencyConverter.ui.theme.theme.MainTheme

val CustomTextSelectionColors: TextSelectionColors
    @Composable
    get() = with(MainTheme) {
        TextSelectionColors(
            handleColor = colors.secondary,
            backgroundColor = colors.secondary
        )
    }