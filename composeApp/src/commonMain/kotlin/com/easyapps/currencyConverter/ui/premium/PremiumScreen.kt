package com.easyapps.currencyConverter.ui.premium

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.easyapps.currencyConverter.core.di.koinViewModel
import com.easyapps.currencyConverter.core.ui.button.BaseTextButton
import com.easyapps.currencyConverter.core.ui.list.BaseLazyColumn
import com.easyapps.currencyConverter.ui.premium.components.PremiumPurchaseItem
import com.easyapps.currencyConverter.ui.theme.SpaceNormal

@Composable
fun PremiumScreen(modifier: Modifier = Modifier) {

    // TODO di
    val viewModel: PremiumScreenViewModel = koinViewModel()

    PremiumScreenContent(
        modifier = modifier,
        uiState = viewModel.uiStateFlow.collectAsState(),
        listener = viewModel
    )
}

@Composable
fun PremiumScreenContent(
    modifier: Modifier = Modifier,
    uiState: PremiumUIState,
    listener: PremiumListener
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = SpaceNormal)
    ) {
        BaseLazyColumn(
            modifier = Modifier
                .weight(1f),
            items = uiState.items
        )
        // TODO тень

        Column(
            modifier = Modifier
                .fillMaxWidth(),
            verticalArrangement = Arrangement.Bottom,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            uiState.monthly?.let {
                PremiumPurchaseItem(
                    modifier = Modifier
                        .fillMaxWidth(
                        ),
                    uiState = it,
                    onClick = listener::onPurchaseItemClicked
                )
            }

            uiState.yearly?.let {
                PremiumPurchaseItem(
                    modifier = Modifier
                        .fillMaxWidth(
                        ),
                    uiState = it,
                    onClick = listener::onPurchaseItemClicked
                )
            }

            uiState.always?.let {
                PremiumPurchaseItem(
                    modifier = Modifier
                        .fillMaxWidth(
                        ),
                    uiState = it,
                    onClick = listener::onPurchaseItemClicked
                )
            }

            BaseTextButton(
                modifier = Modifier
                    .fillMaxWidth(),
                uiState = uiState.bottomButtonUIState,
                onClick = listener::onBottomButtonClicked
            )
        }
    }
}

