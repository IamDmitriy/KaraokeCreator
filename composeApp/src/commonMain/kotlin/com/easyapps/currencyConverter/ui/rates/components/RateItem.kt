package com.easyapps.currencyConverter.ui.rates.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.SwipeToDismissBox
import androidx.compose.material3.SwipeToDismissBoxDefaults
import androidx.compose.material3.SwipeToDismissBoxValue
import androidx.compose.material3.Text
import androidx.compose.material3.rememberSwipeToDismissBoxState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextOverflow
import com.easyapps.currencyConverter.ui.components.SpacerHorizontalThin
import com.easyapps.currencyConverter.ui.components.SpacerVertical
import com.easyapps.currencyConverter.ui.components.SpacerVerticalSmall
import com.easyapps.currencyConverter.ui.rates.models.RateItemUiState
import com.easyapps.currencyConverter.ui.rates.models.defaultRateItemUiState
import com.easyapps.currencyConverter.ui.test.reorder.reorderable.ReorderableLazyListState
import com.easyapps.currencyConverter.ui.test.reorder.reorderable.detectReorder
import com.easyapps.currencyConverter.ui.theme.ElevationSizeMedium
import com.easyapps.currencyConverter.ui.theme.ElevationSizeNormal
import com.easyapps.currencyConverter.ui.theme.IconSizeNormal
import com.easyapps.currencyConverter.ui.theme.SpaceLarge
import com.easyapps.currencyConverter.ui.theme.SpaceNormal
import com.easyapps.currencyConverter.ui.theme.SpaceSmall
import com.easyapps.currencyConverter.ui.theme.theme.MainTheme
import currencyconverter.composeapp.generated.resources.Res
import currencyconverter.composeapp.generated.resources.ic_pin
import currencyconverter.composeapp.generated.resources.ic_pin_filled
import currencyconverter.composeapp.generated.resources.ic_reorder
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import org.jetbrains.compose.resources.ExperimentalResourceApi
import org.jetbrains.compose.resources.painterResource

@OptIn(
    ExperimentalMaterial3Api::class, ExperimentalResourceApi::class
)
@Composable
fun RateItem4(
    modifier: Modifier = Modifier,
    uiState: RateItemUiState = defaultRateItemUiState,
    onClicked: (rateItemUiState: RateItemUiState) -> Unit = { },
    onSwiped: (rateItemUiState: RateItemUiState) -> Unit = { },
    reorderableLazyListState: ReorderableLazyListState,
    isDragging: Boolean,
) {
    val cs = rememberCoroutineScope()
    // dismissState будет для каждого элемента в списке свой
    // Не надо держать мапу по идее

    val dismissState = rememberSwipeToDismissBoxState(
        initialValue = SwipeToDismissBoxValue.Settled,
        confirmValueChange = { dismissValue ->
            // Если новое состояние - свайпнуто к началу
            // Говорим, что элемент свайпнут
            // Но не подтверждаем данное состояние
            // И тогда оно автоматически скипается
            if (dismissValue == SwipeToDismissBoxValue.EndToStart) {
                cs.launch {
                    // Небольшой дилей, чтоб дать элементу свайпнуться обратно
                    delay(150)
                    onSwiped(uiState)
                }
            }
            dismissValue != SwipeToDismissBoxValue.StartToEnd
        },
        positionalThreshold = SwipeToDismissBoxDefaults.positionalThreshold
    )

    val elevation = animateDpAsState(
        if (isDragging) ElevationSizeMedium else ElevationSizeNormal
    )

    SwipeToDismissBox(
        state = dismissState,
        modifier = modifier,
        enableDismissFromEndToStart = true,
        enableDismissFromStartToEnd = false,
        backgroundContent = {
            // Направление текущего свайпа
            val direction = dismissState.dismissDirection

            // цвет фона в зависимости от того, запинен элемент или нет
            val color by animateColorAsState(
                if (uiState.isPinned) {
                    Color.Red.copy(alpha = 0.3f)
                } else {
                    Color.Green.copy(alpha = 0.3f)
                }
            )

            // Если мы движемся в направлении дефолтного состояния,
            // То анимировано уменьшаем иконку
            val scale by animateFloatAsState(
                if (dismissState.targetValue == SwipeToDismissBoxValue.Settled) 0.75f else 1f
            )

            Row(
                modifier = Modifier
                    .fillMaxSize()
            ) {
                SpacerVertical(size = SpaceLarge)
                Surface(
                    color = color,
                    shape = MainTheme.shapes.medium,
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
                                resource = if (uiState.isPinned) Res.drawable.ic_pin else Res.drawable.ic_pin_filled
                            ),
                            contentDescription = null
                        )
                    }
                }
            }
        },
    ) {
        Surface(
            shape = MainTheme.shapes.medium,
            shadowElevation = elevation.value,
            modifier = modifier
                .clickable { onClicked(uiState) }
                .fillMaxWidth(),
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(all = SpaceSmall)
            ) {
                Column(
                    modifier = Modifier.weight(1.0f)
                ) {
                    Text(
                        text = uiState.name,
                        style = MainTheme.typography.header.smallSize.weightRegular,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    SpacerHorizontalThin()
                    Text(
                        text = uiState.code + " (курс: ${uiState.rate})", // TODO Перевод
                        style = MainTheme.typography.body.mediumSize.weightRegular,
                    )
                    SpacerHorizontalThin()
                    Text(
                        text = uiState.value,
                        style = MainTheme.typography.body.mediumSize.weightRegular,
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
            }
        }
    }
}
