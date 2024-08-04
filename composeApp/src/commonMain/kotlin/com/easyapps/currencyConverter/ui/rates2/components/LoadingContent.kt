package com.easyapps.currencyConverter.ui.rates2.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.easyapps.currencyConverter.ui.theme.theme.CustomTheme

@Composable
fun RatesScreen2ContentLoading() {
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