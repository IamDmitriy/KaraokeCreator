package com.easyapps.currencyConverter.ui.rates.components

import androidx.compose.foundation.layout.Column
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.easyapps.currencyConverter.ui.components.SpacerHorizontalNormal
import com.easyapps.currencyConverter.ui.components.SpacerVerticalSmall
import com.easyapps.currencyConverter.ui.rates.models.HeaderItemUiState

@Composable
fun HeaderItem(
    modifier: Modifier = Modifier,
    uiState: HeaderItemUiState
) {
    Column(
        modifier = modifier
    ) {
        SpacerHorizontalNormal()
        Text(
            text = uiState.text,
            style = MaterialTheme.typography.subtitle1,
            color = MaterialTheme.colors.onBackground
        )
        SpacerVerticalSmall()
    }
}