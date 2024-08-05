package com.easyapps.currencyConverter.ui.rates2.components

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.easyapps.currencyConverter.ui.components.SpacerHorizontalNormal
import com.easyapps.currencyConverter.ui.components.SpacerVerticalSmall
import com.easyapps.currencyConverter.ui.rates.models.HeaderItemUiState
import com.easyapps.currencyConverter.ui.theme.theme.CustomTheme

@Composable
fun HeaderItem2(
    modifier: Modifier = Modifier,
    uiState: HeaderItemUiState
) {
    Column(
        modifier = modifier
    ) {
        SpacerHorizontalNormal()
        Text(
            text = uiState.text,
            style = CustomTheme.typography.header.smallSize.weightRegular,
            color = CustomTheme.colors.onBackground
        )
        SpacerVerticalSmall()
    }
}