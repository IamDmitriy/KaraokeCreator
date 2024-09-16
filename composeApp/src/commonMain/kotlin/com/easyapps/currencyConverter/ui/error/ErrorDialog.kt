package com.easyapps.currencyConverter.ui.error

import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ErrorDialog(
    uiState: ErrorUIState,
    onDismissRequest: () -> Unit
) {
    ModalBottomSheet(
        onDismissRequest = onDismissRequest,
    ) {
        ErrorComponent(
            modifier = Modifier,
            uiState = uiState
        )
    }
}