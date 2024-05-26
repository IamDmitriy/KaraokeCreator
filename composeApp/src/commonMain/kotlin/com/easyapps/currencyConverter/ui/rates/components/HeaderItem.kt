package com.easyapps.currencyConverter.ui.rates.components

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.easyapps.currencyConverter.ui.components.SpacerHorizontalNormal
import com.easyapps.currencyConverter.ui.components.SpacerVerticalSmall
import com.easyapps.currencyConverter.ui.rates.models.HeaderItemUiState
import com.easyapps.currencyConverter.ui.theme.theme.MainTheme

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
            style = MainTheme.typography.header.smallSize.weightRegular,
            color = MainTheme.colors.onBackground
        )
        SpacerVerticalSmall()
    }
}