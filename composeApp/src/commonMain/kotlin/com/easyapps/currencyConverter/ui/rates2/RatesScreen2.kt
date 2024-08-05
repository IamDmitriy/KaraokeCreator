package com.easyapps.currencyConverter.ui.rates2

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import com.easyapps.currencyConverter.core.di.koinViewModel
import com.easyapps.currencyConverter.ui.rates2.components.RatesScreen2ContentLoading
import com.easyapps.currencyConverter.ui.rates2.components.RatesScreen2ErrorContent
import com.easyapps.currencyConverter.ui.rates2.components.RatesScreen2SuccessContent

@Composable
fun RatesScreen2(
    paddingValues: PaddingValues
) {
    val viewModel: RatesViewModel2 = koinViewModel()

    when (val uiState = viewModel.uiStateFlow.collectAsState().value) {
        is RatesUIState2.Error -> RatesScreen2ErrorContent(
            uiState = uiState
        )

        RatesUIState2.Loading -> RatesScreen2ContentLoading()
        is RatesUIState2.Success -> RatesScreen2SuccessContent(
            paddingValues = paddingValues,
            inputUIStateState = viewModel.inputViewModel.uiState,
            listener = viewModel,
            uiState = uiState
        )
    }
}

