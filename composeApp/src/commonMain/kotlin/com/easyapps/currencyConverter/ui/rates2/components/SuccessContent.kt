package com.easyapps.currencyConverter.ui.rates2.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.shape.CornerSize
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.State
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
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
    val statusBarTopPadding = WindowInsets.statusBars.asPaddingValues().calculateTopPadding()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(
                top = 0.dp, // Сверху рут занимает всё пространство
                bottom = paddingValues.calculateBottomPadding(), // Снизу рут учитывает отступ от клавы
                start = 0.dp,
                end = 0.dp
            )
    ) {
        RateItemList2(
            modifier = Modifier
                .weight(1f)
                .fillMaxSize()
                .statusBarsPadding(),
            contentPadding = PaddingValues(
                top = paddingValues.calculateTopPadding() - statusBarTopPadding,
                bottom = SpaceSmall,
                start = SpaceNormal,
                end = SpaceNormal
            ),
            items = uiState.listItems,
            onItemClicked = { listener.selectNewBaseCurrency(it) },
            onItemSwiped = { listener.onItemSwiped(it) },
            onItemReordered = { startIndex, endIndex ->
                listener.onItemReordered(startIndex, endIndex)
            }
        )

        LikeDialog(
            inputUIStateState, listener, uiState
        )
    }

}

@OptIn(ExperimentalResourceApi::class)
@Composable
fun LikeDialog(
    inputUIStateState: State<InputUIState>,
    listener: RatesScreenListener2,
    uiState: RatesUIState2.Success
) {

    ModalBottomSheet(

    )
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                color = MaterialTheme.colorScheme.surfaceContainerLow,
                shape = MaterialTheme.shapes.medium.copy(
                    bottomEnd = CornerSize(size = 0.dp),
                    bottomStart = CornerSize(size = 0.dp)
                )
            )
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
}