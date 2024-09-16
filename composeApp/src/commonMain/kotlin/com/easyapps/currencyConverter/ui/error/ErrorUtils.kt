package com.easyapps.currencyConverter.ui.error

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import com.easyapps.currencyConverter.core.common.textWrapper.toTextWrapper
import com.easyapps.currencyConverter.core.ui.BaseViewModel

fun Throwable.toUI(): ErrorUIState {
    return ErrorUIState(
        textTW = (message ?: "").toTextWrapper()// todo
    )
}

@Composable
fun BaseViewModel.CollectErrorEvents() {

    val errorUIState: ErrorUIState? by errorStateFlow.collectAsState()

    errorUIState?.let {
        ErrorDialog(
            onDismissRequest = ::onErrorHidden, uiState = it
        )
    }

}