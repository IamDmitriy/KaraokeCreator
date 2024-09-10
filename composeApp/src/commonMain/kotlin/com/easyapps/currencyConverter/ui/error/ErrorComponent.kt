package com.easyapps.currencyConverter.ui.error

import androidx.compose.foundation.layout.Box
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier

@Composable
fun ErrorComponent(
    modifier: Modifier = Modifier,
    uiState: ErrorUIState
) {
    Box(
        modifier = modifier,
        contentAlignment = Alignment.Center
    ) {

        Text(
            text = uiState.textTW.unwrap()
        )

    }

}