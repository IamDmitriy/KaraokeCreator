package com.easyapps.currencyConverter.ui.rates2.components

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.easyapps.currencyConverter.ui.components.SpacerHorizontalSmall
import com.easyapps.currencyConverter.ui.rates2.models.HeaderItemUIState
import com.easyapps.currencyConverter.ui.theme.IconSizeSmall
import com.easyapps.currencyConverter.ui.theme.SpaceSmall
import org.jetbrains.compose.resources.ExperimentalResourceApi
import org.jetbrains.compose.resources.painterResource

@OptIn(ExperimentalResourceApi::class)
@Composable
fun HeaderItem2(
    modifier: Modifier = Modifier,
    uiState: HeaderItemUIState
) {
    Row(
        modifier = modifier
            .padding(top = SpaceSmall),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            modifier = Modifier
                .size(size = IconSizeSmall),
            painter = painterResource(uiState.iconRes),
            contentDescription = null
        )

        SpacerHorizontalSmall()

        Text(
            text = uiState.textTW.unwrap(),
            style = MaterialTheme.typography.titleSmall
        )
    }
}