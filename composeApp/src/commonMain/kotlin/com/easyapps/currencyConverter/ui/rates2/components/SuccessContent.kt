package com.easyapps.currencyConverter.ui.rates2.components

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBars
import androidx.compose.material3.BottomSheetScaffold
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.rememberBottomSheetScaffoldState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.State
import androidx.compose.ui.Modifier
import com.easyapps.currencyConverter.core.ui.textField.InputUIState
import com.easyapps.currencyConverter.ui.rates.components.RateItemList
import com.easyapps.currencyConverter.ui.rates2.RatesScreenListener2
import com.easyapps.currencyConverter.ui.rates2.RatesUIState2
import com.easyapps.currencyConverter.ui.theme.SpaceNormal
import currencyconverter.composeapp.generated.resources.Res
import currencyconverter.composeapp.generated.resources.ic_repeat
import org.jetbrains.compose.resources.ExperimentalResourceApi
import org.jetbrains.compose.resources.painterResource

@OptIn(ExperimentalMaterial3Api::class, ExperimentalResourceApi::class)
@Composable
fun RatesScreen2SuccessContent(
    inputUIStateState: State<InputUIState>,
    listener: RatesScreenListener2,
    uiState: RatesUIState2.Success,
    paddingValues: PaddingValues
) {
    val scaffoldState = rememberBottomSheetScaffoldState()
    BottomSheetScaffold(
        scaffoldState = scaffoldState,
        sheetContent = {
            val inputUIState = inputUIStateState.value

            OutlinedTextField(
                value = inputUIState.value,
                onValueChange = listener::newBaseCurrencyValue,
                supportingText = {
                    Text(
                        text = uiState.infoText
                    )
                },
                leadingIcon = {
                    IconButton(
                        onClick = listener::onPreviousClicked
                    ) {
                        Icon(
                            painter = painterResource(Res.drawable.ic_repeat),
                            contentDescription = null
                        )
                    }
                }
            )
        },
        sheetDragHandle = null
    ) { innerPadding ->
        val statusBarTopPadding = WindowInsets.statusBars.asPaddingValues().calculateTopPadding()
        RateItemList(
            contentPadding = PaddingValues(
                start = SpaceNormal,
                end = SpaceNormal,
                top = paddingValues.calculateTopPadding() - statusBarTopPadding,
                bottom = innerPadding.calculateBottomPadding()
            ),
            modifier = Modifier
                .fillMaxSize()
                .padding(top = statusBarTopPadding),
            items = uiState.listItems,
            onItemClicked = { listener.selectNewBaseCurrency(it) },
            onItemSwiped = { listener.onItemSwiped(it) },
            onItemReordered2 = { startIndex, endIndex ->
                listener.onItemReordered(startIndex, endIndex)
            }
        )
    }
}