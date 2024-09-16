package com.easyapps.currencyConverter.ui.premium.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.easyapps.currencyConverter.ui.premium.PurchaseItemUIState
import com.easyapps.currencyConverter.ui.theme.SpaceSmall
import com.easyapps.currencyConverter.ui.theme.theme.CustomTheme

@Composable
fun PremiumPurchaseItem(
    modifier: Modifier,
    uiState: PurchaseItemUIState,
    onClick: (uiState: PurchaseItemUIState) -> Unit
) {
    Card(
        modifier = modifier,
        onClick = { onClick(uiState) },
        border = uiState.isSelected.let {
            if (it) {
                BorderStroke(
                    width = 1.dp,
                    color = CustomTheme.colors.positive
                )
            } else null
        }
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(all = SpaceSmall)
        ) {
            Column {
                Text(
                    text = uiState.type.unwrap(),
                    style = MaterialTheme.typography.titleSmall
                )

                Text(
                    text = uiState.comment.unwrap(),
                    style = MaterialTheme.typography.bodySmall
                )
            }

            Column {
                Text(
                    text = uiState.price.unwrap(),
                    style = MaterialTheme.typography.titleSmall
                )

                uiState.pricePerMonth?.let {
                    Text(
                        text = it.unwrap(),
                        style = MaterialTheme.typography.bodySmall
                    )
                }
            }

        }
    }
}