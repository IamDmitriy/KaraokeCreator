package com.easyapps.currencyConverter.ui.rates2.components

import androidx.compose.foundation.layout.Box
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import com.easyapps.currencyConverter.ui.rates2.RatesUIState2

@Composable
fun RatesScreen2ErrorContent(
    uiState: RatesUIState2.Error
) {
    Box {
        Text(
            text = uiState.errorText
        )
    }
}