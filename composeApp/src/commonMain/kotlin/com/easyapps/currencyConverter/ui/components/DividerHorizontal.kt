package com.easyapps.currencyConverter.ui.components

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.HorizontalDivider
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.easyapps.currencyConverter.ui.theme.DividerPadding
import com.easyapps.currencyConverter.ui.theme.DividerSize

@Composable
fun DividerHorizontal() = HorizontalDivider(
    modifier = Modifier
        .fillMaxWidth()
        .padding(horizontal = DividerPadding)
        .height(height = DividerSize)
)