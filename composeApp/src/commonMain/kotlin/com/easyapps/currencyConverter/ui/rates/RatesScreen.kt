package com.easyapps.currencyConverter.ui.rates

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.easyapps.currencyConverter.ui.rates.components.BaseRateDialog
import com.easyapps.currencyConverter.ui.rates.components.RateItemList
import com.easyapps.currencyConverter.ui.rates.components.RatesScreenToolbar
import com.easyapps.currencyConverter.ui.rates.models.RatesScreenUiState
import com.easyapps.currencyConverter.ui.rates.models.defaultRatesScreenUiState
import com.easyapps.currencyConverter.ui.theme.SpaceSmall
import com.easyapps.currencyConverter.ui.theme.theme.CustomTheme
import org.koin.compose.getKoin


@Composable
fun RatesScreen() {
    val viewModel: RatesViewModel = getKoin().get()
    val uiState by viewModel.uiStateFlow.collectAsState()
    RatesScreenContent(
        uiState = uiState,
        listener = viewModel,
        baseCurrencyValueInputState = viewModel.baseCurrencyInputValue ?: "",
        searchQueryInputValue = viewModel.searchQueryInputValue
    )
}

@Composable
fun RatesScreenContent(
    listener: RatesScreenListener = defaultRatesScreenListener,
    uiState: RatesScreenUiState = defaultRatesScreenUiState,
    baseCurrencyValueInputState: String = "",
    searchQueryInputValue: String = ""
) {
    when (uiState) {
        RatesScreenUiState.Loading -> RatesScreenContentLoading()
        is RatesScreenUiState.Success -> RatesScreenContentSuccess(
            uiState = uiState,
            listener = listener,
            baseCurrencyInputValue = baseCurrencyValueInputState,
            searchQueryInputValue = searchQueryInputValue
        )

        is RatesScreenUiState.Error -> RatesScreenContentError(
            uiState = uiState
        )
    }
}

@Composable
fun RatesScreenContentError(uiState: RatesScreenUiState.Error) {
    Box {
        Text(
            text = uiState.errorText
        )
    }
}

@Composable
fun RatesScreenContentLoading() {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(color = CustomTheme.colors.background)
    ) {
        CircularProgressIndicator(
            modifier = Modifier.align(alignment = Alignment.Center),
            color = CustomTheme.colors.primary
        )
    }
}

@Composable
fun RatesScreenContentSuccess(
    listener: RatesScreenListener = defaultRatesScreenListener,
    uiState: RatesScreenUiState.Success,
    baseCurrencyInputValue: String,
    searchQueryInputValue: String
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(color = CustomTheme.colors.background)
    ) {
        RatesScreenToolbar(
            searchQuery = searchQueryInputValue,
            onNewSearchQuery = { listener.onNewSearchQuery(it) }
        )
        RateItemList(
            contentPadding = PaddingValues(all = SpaceSmall),
            modifier = Modifier.weight(weight = 1.0f),
            items = uiState.listItems,
            onItemClicked = { listener.selectNewBaseCurrency(it) },
            onItemSwiped = { listener.onItemSwiped(it) },
            onItemReordered2 = { startIndex, endIndex ->
                listener.onItemReordered(startIndex, endIndex)
            }
        )
        BaseRateDialog(
            modifier = Modifier.wrapContentHeight(),
            infoText = uiState.infoText,
            baseRateItemUiState = uiState.baseRateItemUiState,
            baseCurrencyValueInputState = baseCurrencyInputValue,
            onNewBaseCurrencyValue = { listener.newBaseCurrencyValue(it) }
        )
    }
}

