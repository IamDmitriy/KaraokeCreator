package com.easyapps.currencyConverter.ui.rates.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.MaterialTheme
import androidx.compose.material.OutlinedTextField
import androidx.compose.material.Surface
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import com.easyapps.currencyConverter.core.common.utils.log
import com.easyapps.currencyConverter.model.STORAGE_DEBUG_TAG
import com.easyapps.currencyConverter.ui.components.SpacerHorizontalNormal
import com.easyapps.currencyConverter.ui.components.SpacerHorizontalThin
import com.easyapps.currencyConverter.ui.rates.models.RateItemUiState
import com.easyapps.currencyConverter.ui.theme.SpaceLarge
import com.easyapps.currencyConverter.ui.theme.SpaceNormal
import com.easyapps.currencyConverter.ui.theme.SpaceSmall

@Composable
fun BaseRateDialog(
    modifier: Modifier = Modifier,
    infoText: String = "",
    baseRateItemUiState: RateItemUiState,
    onNewBaseCurrencyValue: (value: String) -> Unit = {},
    baseCurrencyValueInputState: String
) {
    Surface(
        modifier = modifier,
        shape = MaterialTheme.shapes.medium,
        elevation = SpaceLarge,
    ) {
        Column(
            modifier = Modifier
                .padding(horizontal = SpaceNormal)
                .padding(top = SpaceSmall)
                .padding(bottom = SpaceLarge)
        ) {
            Text(
                modifier = Modifier.fillMaxWidth(),
                text = baseRateItemUiState.name,
                style = MaterialTheme.typography.h6
            )
            SpacerHorizontalThin()
            Text(
                text = baseRateItemUiState.code,
                style = MaterialTheme.typography.subtitle1,
                textAlign = TextAlign.Start
            )
            SpacerHorizontalThin()

            LaunchedEffect(Unit) {
                log("BaseRateDialog init", STORAGE_DEBUG_TAG)
            }
            OutlinedTextField(
                modifier = Modifier.fillMaxWidth(),
                value = baseCurrencyValueInputState,
                onValueChange = {
                    log("BaseRateDialog onValueChange value = $it", STORAGE_DEBUG_TAG)
                    onNewBaseCurrencyValue(it)
                },
                singleLine = true,
                textStyle = MaterialTheme.typography.body1,
                keyboardOptions = KeyboardOptions(
                    capitalization = KeyboardCapitalization.None,
                    autoCorrect = false,
                    keyboardType = KeyboardType.Decimal,
                    imeAction = ImeAction.Done
                )
            )
            SpacerHorizontalNormal()
            Text(
                text = infoText,
                style = MaterialTheme.typography.caption
            )
        }
    }
}