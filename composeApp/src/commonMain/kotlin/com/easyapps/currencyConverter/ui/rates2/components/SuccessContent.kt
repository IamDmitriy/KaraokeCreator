package com.easyapps.currencyConverter.ui.rates2.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.BottomSheetDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.State
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.layout.onPlaced
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.OffsetMapping
import androidx.compose.ui.text.input.TransformedText
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.easyapps.currencyConverter.core.ui.textField.InputUIState
import com.easyapps.currencyConverter.ui.rates2.RatesScreenListener2
import com.easyapps.currencyConverter.ui.rates2.RatesUIState2
import com.easyapps.currencyConverter.ui.theme.SpaceNormal
import currencyconverter.composeapp.generated.resources.Res
import currencyconverter.composeapp.generated.resources.ic_cancel
import currencyconverter.composeapp.generated.resources.ic_repeat
import org.jetbrains.compose.resources.ExperimentalResourceApi
import org.jetbrains.compose.resources.painterResource

@Composable
fun RatesScreen2SuccessContent(
    inputUIStateState: State<InputUIState>,
    listener: RatesScreenListener2,
    uiState: RatesUIState2.Success,
    paddingValues: PaddingValues
) {
    val statusBarTopPadding = WindowInsets.statusBars.asPaddingValues().calculateTopPadding()

    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(
                // Сверху рут занимает всё пространство
                top = 0.dp,
                // Снизу рут учитывает отступ от клавы
                bottom = paddingValues.calculateBottomPadding(),
                start = 0.dp,
                end = 0.dp
            )
    ) {
        var dialogHeight: Dp? by remember {
            mutableStateOf(null)
        }

        RateItemList2(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding(),
            contentPadding = PaddingValues(
                top = paddingValues.calculateTopPadding() - statusBarTopPadding,
                bottom = (dialogHeight ?: 0.dp) + SpaceNormal,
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

        ValueDialog(
            modifier = Modifier
                .align(
                    alignment = Alignment.BottomCenter
                ).fillMaxWidth(),
            uiState = uiState,
            listener = listener,
            inputUIStateState = inputUIStateState,
            onHeightKnown = {
                dialogHeight = it
            }
        )
    }

}

@OptIn(ExperimentalResourceApi::class, ExperimentalMaterial3Api::class)
@Composable
fun ValueDialog(
    modifier: Modifier = Modifier,
    inputUIStateState: State<InputUIState>,
    listener: RatesScreenListener2,
    uiState: RatesUIState2.Success,
    onHeightKnown: (height: Dp) -> Unit
) {
    val density = LocalDensity.current
    Surface(
        modifier = modifier
            .fillMaxWidth()
            .onPlaced {
                with(density) {
                    onHeightKnown(
                        it.size.height.toDp()
                    )
                }
            },
        shape = BottomSheetDefaults.ExpandedShape,
        color = MaterialTheme.colorScheme.surfaceContainerLow,
        shadowElevation = BottomSheetDefaults.Elevation,
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(all = SpaceNormal)
        ) {
            val inputUIState = inputUIStateState.value

            val focusManager = LocalFocusManager.current
            var isFocused by remember {
                mutableStateOf(false)
            }
            val symbol = uiState.baseRateItemUiState.symbol

            val currencyVisualTransformation by remember(symbol) {
                mutableStateOf(
                    symbol?.let {
                        CurrencyVisualTransformation(
                            currencySymbol = it
                        )
                    } ?: VisualTransformation.None
                )
            }

            val visualTransformation = if (inputUIState.value.isNotBlank() || isFocused) {
                currencyVisualTransformation
            } else {
                VisualTransformation.None
            }

            OutlinedTextField(
                modifier = Modifier
                    .fillMaxWidth()
                    .onFocusChanged {
                        isFocused = it.isFocused
                    },
                value = inputUIState.value,
                onValueChange = listener::onCurrencyValueChange,
                supportingText = {
                    Text(
                        text = uiState.lastUpdateTW.unwrap()
                    )
                },
                label = {
                    Text(
                        text = "${uiState.baseRateItemUiState.nameTW.unwrap()} (${uiState.baseRateItemUiState.code})",
                        maxLines = 1
                    )
                },
                visualTransformation = visualTransformation,
                trailingIcon = {
                    AnimatedVisibility(
                        visible = inputUIState.value.isNotEmpty() && isFocused,
                        enter = fadeIn(),
                        exit = fadeOut()
                    ) {
                        IconButton(
                            onClick = {
                                listener.onCurrencyValueChange(value = "")
                            }
                        ) {
                            Icon(
                                painter = painterResource(Res.drawable.ic_cancel),
                                contentDescription = ""
                            )
                        }
                    }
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
                },
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Decimal,
                    imeAction = ImeAction.Done,
                ),
                keyboardActions = KeyboardActions(
                    onDone = {
                        focusManager.clearFocus()
                    }
                )
            )
        }
    }
}

class CurrencyVisualTransformation(private val currencySymbol: String) : VisualTransformation {
    override fun filter(text: AnnotatedString): TransformedText {
        val transformedText = AnnotatedString("${text.text} $currencySymbol")
        val offsetMapping = object : OffsetMapping {
            override fun originalToTransformed(offset: Int): Int {
                return offset
            }

            override fun transformedToOriginal(offset: Int): Int {
                return offset.coerceAtMost(transformedText.length - currencySymbol.length - 1)
            }
        }
        return TransformedText(transformedText, offsetMapping)
    }
}