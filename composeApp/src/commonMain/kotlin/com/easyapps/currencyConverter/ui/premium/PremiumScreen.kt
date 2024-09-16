package com.easyapps.currencyConverter.ui.premium

import androidx.compose.animation.AnimatedContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.easyapps.currencyConverter.core.di.koinViewModel
import com.easyapps.currencyConverter.core.ui.button.BaseTextButton
import com.easyapps.currencyConverter.core.ui.list.BaseLazyColumn
import com.easyapps.currencyConverter.ui.error.ErrorComponent
import com.easyapps.currencyConverter.ui.premium.components.PremiumPurchaseItem
import com.easyapps.currencyConverter.ui.theme.SpaceNormal

@Composable
fun PremiumScreen(modifier: Modifier = Modifier) {
    val viewModel: PremiumScreenViewModel = koinViewModel()

    val uiState by viewModel.uiStateFlow.collectAsState()

    AnimatedContent(
        targetState = uiState.type
    ) {
        when (val us = uiState) {
            is PremiumUIState.Error -> PremiumScreenErrorContent(uiState = us)
            PremiumUIState.Loading -> PremiumScreenLoadingContent()
            is PremiumUIState.Success ->
                PremiumScreenSuccessContent(
                    modifier = modifier,
                    uiState = us,
                    listener = viewModel
                )
        }
    }

}

@Composable
fun PremiumScreenErrorContent(uiState: PremiumUIState.Error) {
    Box(
        modifier = Modifier
            .fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        ErrorComponent(uiState = uiState.errorUIState)
    }
}

@Composable
fun PremiumScreenLoadingContent() {
    Box(
        modifier = Modifier
            .fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        CircularProgressIndicator()
    }
}


@Composable
fun PremiumScreenSuccessContent(
    modifier: Modifier = Modifier,
    uiState: PremiumUIState.Success,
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

