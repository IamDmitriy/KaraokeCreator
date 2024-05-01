package com.script.autoupdating.core.ui.components

import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material.Divider
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.easyapps.currencyConverter.ui.theme.DividerPadding
import com.easyapps.currencyConverter.ui.theme.DividerSize

@Composable
fun DividerVertical() = Divider(
    modifier = Modifier
        .fillMaxHeight()
        .padding(vertical = DividerPadding)
        .width(width = DividerSize)
)