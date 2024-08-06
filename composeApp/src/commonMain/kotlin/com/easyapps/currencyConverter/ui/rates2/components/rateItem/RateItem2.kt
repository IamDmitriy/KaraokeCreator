package com.easyapps.currencyConverter.ui.rates2.components.rateItem

import androidx.compose.animation.core.animateDpAsState
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.SwipeToDismissBox
import androidx.compose.material3.SwipeToDismissBoxValue.EndToStart
import androidx.compose.material3.SwipeToDismissBoxValue.Settled
import androidx.compose.material3.SwipeToDismissBoxValue.StartToEnd
import androidx.compose.material3.rememberSwipeToDismissBoxState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.easyapps.currencyConverter.core.common.utils.log
import com.easyapps.currencyConverter.ui.rates2.models.RateItemUIState
import com.easyapps.currencyConverter.ui.test.reorder.reorderable.ReorderableLazyListState
import com.easyapps.currencyConverter.ui.theme.ElevationSizeMedium
import com.easyapps.currencyConverter.ui.theme.ElevationSizeNormal

private const val SWIPE_DEBUG_TAG = "SWIPE_DEBUG_TAG"

@OptIn(
    ExperimentalMaterial3Api::class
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
            RateItemBackground(
                isPinned = uiState.isPinned,
                targetValue = dismissState.targetValue
            )
        },
    ) {
        RatesItemCard(
            modifier = modifier,
            uiState = uiState,
            onClicked = onClicked,
            isDragging = isDragging,
            reorderableLazyListState = reorderableLazyListState
        )
    }
}


