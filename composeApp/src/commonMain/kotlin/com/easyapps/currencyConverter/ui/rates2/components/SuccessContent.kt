package com.easyapps.currencyConverter.ui.rates2.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBars
import androidx.compose.material3.BottomSheetScaffold
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.SheetValue
import androidx.compose.material3.Text
import androidx.compose.material3.rememberBottomSheetScaffoldState
import androidx.compose.material3.rememberStandardBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.State
import androidx.compose.ui.Modifier
import com.easyapps.currencyConverter.core.ui.textField.InputUIState
import com.easyapps.currencyConverter.ui.rates2.RatesScreenListener2
import com.easyapps.currencyConverter.ui.rates2.RatesUIState2
import com.easyapps.currencyConverter.ui.theme.SpaceNormal
import com.easyapps.currencyConverter.ui.theme.SpaceSmall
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
    val scaffoldState = rememberBottomSheetScaffoldState(
        bottomSheetState = rememberStandardBottomSheetState(
            initialValue = SheetValue.Expanded,
            confirmValueChange = {
                false
            }
        )
    )

    BottomSheetScaffold(
        scaffoldState = scaffoldState,
        sheetContent = {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(all = SpaceNormal)
            ) {
                val inputUIState = inputUIStateState.value

                OutlinedTextField(
                    modifier = Modifier
                        .fillMaxWidth(),
                    value = inputUIState.value,
                    onValueChange = listener::newBaseCurrencyValue,
                    supportingText = {
                        Text(
                            text = uiState.lastUpdateTW.unwrap()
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
            }
        },
        sheetDragHandle = null
    ) { innerPadding ->
        // Сделал так, чтобы карточке не заезжали за статус бар,
        // но при этом заезжали
        val statusBarTopPadding = WindowInsets.statusBars.asPaddingValues().calculateTopPadding()

        RateItemList2(
            contentPadding = PaddingValues(
                start = SpaceNormal,
                end = SpaceNormal,
                top = paddingValues.calculateTopPadding() - statusBarTopPadding + SpaceSmall,
                bottom = paddingValues.calculateBottomPadding()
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