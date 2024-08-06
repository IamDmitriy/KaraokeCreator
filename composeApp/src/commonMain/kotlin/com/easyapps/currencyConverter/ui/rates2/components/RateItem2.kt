package com.easyapps.currencyConverter.ui.rates2.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CornerSize
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.SwipeToDismissBox
import androidx.compose.material3.SwipeToDismissBoxValue
import androidx.compose.material3.SwipeToDismissBoxValue.EndToStart
import androidx.compose.material3.SwipeToDismissBoxValue.Settled
import androidx.compose.material3.SwipeToDismissBoxValue.StartToEnd
import androidx.compose.material3.Text
import androidx.compose.material3.rememberSwipeToDismissBoxState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.State
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.easyapps.currencyConverter.core.common.utils.log
import com.easyapps.currencyConverter.ui.components.SpacerVertical
import com.easyapps.currencyConverter.ui.rates2.models.RateItemUIState
import com.easyapps.currencyConverter.ui.test.reorder.reorderable.ReorderableLazyListState
import com.easyapps.currencyConverter.ui.test.reorder.reorderable.detectReorder
import com.easyapps.currencyConverter.ui.theme.ElevationSizeMedium
import com.easyapps.currencyConverter.ui.theme.ElevationSizeNormal
import com.easyapps.currencyConverter.ui.theme.IconSizeNormal
import com.easyapps.currencyConverter.ui.theme.SpaceLarge
import com.easyapps.currencyConverter.ui.theme.SpaceNormal
import com.easyapps.currencyConverter.ui.theme.theme.CustomTheme
import currencyconverter.composeapp.generated.resources.Res
import currencyconverter.composeapp.generated.resources.ic_pin
import currencyconverter.composeapp.generated.resources.ic_pin_filled
import currencyconverter.composeapp.generated.resources.ic_reorder
import org.jetbrains.compose.resources.ExperimentalResourceApi
import org.jetbrains.compose.resources.painterResource

private const val SWIPE_DEBUG_TAG = "SWIPE_DEBUG_TAG"

@OptIn(
    ExperimentalMaterial3Api::class, ExperimentalResourceApi::class
)
@Composable
fun RateItem2(
    modifier: Modifier = Modifier,
    uiState: RateItemUIState = RateItemUIState.default,
    onClicked: (rateItemUiState: RateItemUIState) -> Unit = { },
    onSwiped: (rateItemUiState: RateItemUIState) -> Unit = { },
    reorderableLazyListState: ReorderableLazyListState,
    isDragging: Boolean
) {
    val dismissState = rememberSwipeToDismissBoxState(
        positionalThreshold = { totalDistance ->
            totalDistance / 3
        },
        confirmValueChange = {
            log("confirmValueChange = $it", tag = SWIPE_DEBUG_TAG)
            when (it) {
                StartToEnd -> false
                EndToStart -> {
                    onSwiped(uiState)
                    false
                }

                Settled -> true
            }
        }
    )

    log("progress = ${dismissState.progress}", SWIPE_DEBUG_TAG)

    val elevation = animateDpAsState(
        if (isDragging) ElevationSizeMedium else ElevationSizeNormal
    )

    SwipeToDismissBox(
        state = dismissState,
        modifier = modifier,
        enableDismissFromEndToStart = true,
        enableDismissFromStartToEnd = false,
        backgroundContent = {
            BackgroundContent(
                isPinned = isDragging,
                targetValue = dismissState.targetValue
            )
        },
    ) {
        RatesItemCard(
            modifier = modifier,
            uiState = uiState,
            elevation = elevation,
            onClicked = onClicked,
            reorderableLazyListState = reorderableLazyListState
        )
    }
}

@Composable
@OptIn(ExperimentalResourceApi::class)
private fun RatesItemCard(
    elevation: State<Dp>,
    modifier: Modifier,
    onClicked: (rateItemUIState: RateItemUIState) -> Unit,
    uiState: RateItemUIState,
    reorderableLazyListState: ReorderableLazyListState
) {
    Card(
        modifier = modifier
            .fillMaxWidth(),
        onClick = { onClicked(uiState) },
        enabled = true
    ) {

        var parentHeightPx: Int? by remember {
            mutableStateOf(null)
        }
        val density = LocalDensity.current
        val parentHeightDp = derivedStateOf {
            with(density) {
                parentHeightPx?.toDp()
            }
        }.value

        Row(
            modifier = Modifier
                .onGloballyPositioned {
                    parentHeightPx = it.size.height
                }
        ) {
            Column(
                modifier = Modifier
                    .width(80.dp)
                    .let {
                        if (parentHeightDp != null) {
                            it.height(height = parentHeightDp)
                        } else {
                            it
                        }
                    }.background(
                        color = MaterialTheme.colorScheme.outlineVariant,
                        shape = RoundedCornerShape(
                            topStart = MaterialTheme.shapes.medium.topStart,
                            bottomStart = MaterialTheme.shapes.medium.bottomStart,
                            topEnd = CornerSize(size = 0.dp),
                            bottomEnd = CornerSize(size = 0.dp)
                        )
                    ),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = uiState.rate,
                    style = MaterialTheme.typography.titleMedium
                )

                Text(
                    text = uiState.code,
                    style = MaterialTheme.typography.bodyMedium
                )
            }

            Column(
                modifier = Modifier
                    .padding(
                        vertical = SpaceNormal,
                        horizontal = SpaceNormal
                    )
                    .weight(weight = 1.0f),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    modifier = Modifier
                        .fillMaxWidth(),
                    text = uiState.value,
                    style = MaterialTheme.typography.titleMedium,
                    textAlign = TextAlign.Start,
                    maxLines = 1
                )

                Text(
                    modifier = Modifier
                        .fillMaxWidth(),
                    text = uiState.nameTW.unwrap(),
                    style = MaterialTheme.typography.bodyMedium,
                    textAlign = TextAlign.Start,
                    maxLines = 1
                )
            }

            AnimatedVisibility(
                visible = uiState.isPinned
            ) {
                Box(
                    modifier = Modifier
                        .padding(
                            horizontal = SpaceNormal
                        ).let {
                            if (parentHeightDp != null) {
                                it.height(height = parentHeightDp)
                            } else {
                                it
                            }
                        },
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        painter = painterResource(resource = Res.drawable.ic_reorder),
                        contentDescription = null,
                        modifier = Modifier
                            .size(size = IconSizeNormal)
                            .detectReorder(state = reorderableLazyListState)
                    )
                }
            }
        }


        /*    Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(all = SpaceSmall)
            ) {
                Column(
                    modifier = Modifier.weight(1.0f)
                ) {
                    Text(
                        text = uiState.nameTW.unwrap(),
                        style = CustomTheme.typography.header.smallSize.weightRegular,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    SpacerHorizontalThin()
                    Text(
                        text = uiState.code + " (курс: ${uiState.rate})", // TODO Перевод
                        style = CustomTheme.typography.body.mediumSize.weightRegular,
                    )
                    SpacerHorizontalThin()
                    Text(
                        text = uiState.value,
                        style = CustomTheme.typography.body.mediumSize.weightRegular,
                        maxLines = 2
                    )
                }
                if (uiState.isPinned) {
                    SpacerVerticalSmall()
                    Icon(
                        painter = painterResource(resource = Res.drawable.ic_reorder),
                        contentDescription = null,
                        modifier = Modifier
                            .size(size = IconSizeNormal)
                            .detectReorder(state = reorderableLazyListState)
                    )
                }
            }*/
    }


}


@Composable
@OptIn(ExperimentalMaterial3Api::class, ExperimentalResourceApi::class)
private fun BackgroundContent(
    isPinned: Boolean,
    targetValue: SwipeToDismissBoxValue
) {

    val color by animateColorAsState(
        if (isPinned) {
            Color.Red.copy(alpha = 0.3f)
        } else {
            Color.Green.copy(alpha = 0.3f)
        }
    )

    val scale by animateFloatAsState(
        if (targetValue == Settled) 0.75f else 1f
    )

    Row(
        modifier = Modifier
            .fillMaxSize()
    ) {
        SpacerVertical(size = SpaceLarge)
        Surface(
            color = color,
            shape = CustomTheme.shapes.medium,
            modifier = Modifier
                .weight(weight = 1.0f)
                .fillMaxHeight()
        ) {
            Box(
                modifier = Modifier
                    .padding(end = SpaceNormal)
            ) {
                Icon(
                    modifier = Modifier.align(
                        alignment = Alignment.CenterEnd
                    ).size(size = IconSizeNormal)
                        .scale(scale),
                    painter = painterResource(
                        resource = if (isPinned) Res.drawable.ic_pin else Res.drawable.ic_pin_filled
                    ),
                    contentDescription = null
                )
            }
        }
    }
}


