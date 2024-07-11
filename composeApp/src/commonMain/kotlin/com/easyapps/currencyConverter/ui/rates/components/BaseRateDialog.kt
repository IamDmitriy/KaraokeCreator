package com.easyapps.currencyConverter.ui.rates.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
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
import com.easyapps.currencyConverter.ui.theme.theme.CustomTheme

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
        shape = CustomTheme.shapes.medium,
        // TODO elevation = SpaceLarge,
    ) {
        Column(
            modifier = Modifier
                .padding(horizontal = SpaceNormal)
                .padding(top = SpaceSmall)
                .padding(bottom = SpaceLarge)
        ) {
            Text(
                modifier = Modifier.fillMaxWidth(),
                text = baseRateItemUiState.nameTW.unwrap(),
                style = CustomTheme.typography.body.mediumSize.weightMedium
            )
            SpacerHorizontalThin()
            Text(
                text = baseRateItemUiState.code,
                style = CustomTheme.typography.body.mediumSize.weightMedium,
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
                textStyle = CustomTheme.typography.body.mediumSize.weightRegular,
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
                style = CustomTheme.typography.body.mediumSize.weightRegular
            )
        }
    }
}