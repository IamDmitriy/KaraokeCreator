package com.easyapps.currencyConverter.ui.testBilling

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import com.easyapps.currencyConverter.core.common.utils.log
import com.easyapps.currencyConverter.core.di.koinViewModel
import com.easyapps.currencyConverter.model.BILLING_DEBUG_TAG

@Composable
fun TestBillingScreen(
    modifier: Modifier = Modifier
) {

    LaunchedEffect(Unit) {
        log("TestBillingScreen compose", BILLING_DEBUG_TAG)
    }

    val viewModel: TestBillingViewModel = koinViewModel()

    TestBillingScreenContent(
        modifier = modifier,
        uiState = viewModel.uiStateFlow.collectAsState().value,
        listener = viewModel
    )

}

@Composable
fun TestBillingScreenContent(
    modifier: Modifier,
    uiState: TestBillingUIState,
    listener: TestBillingListener
) {
    Column(
        modifier = modifier
            .fillMaxSize()
    ) {

        Text(
            modifier = Modifier.fillMaxWidth(),
            text = uiState.text
        )

    }
}