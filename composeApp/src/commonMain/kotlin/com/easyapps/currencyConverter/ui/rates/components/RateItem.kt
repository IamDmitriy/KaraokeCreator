package com.easyapps.currencyConverter.ui.rates.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.Orientation
import androidx.compose.foundation.gestures.detectDragGesturesAfterLongPress
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.material.DismissDirection
import androidx.compose.material.DismissValue
import androidx.compose.material.ExperimentalMaterialApi
import androidx.compose.material.FractionalThreshold
import androidx.compose.material.Icon
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Surface
import androidx.compose.material.SwipeToDismiss
import androidx.compose.material.SwipeableState
import androidx.compose.material.Text
import androidx.compose.material.rememberDismissState
import androidx.compose.material.rememberSwipeableState
import androidx.compose.material.swipeable
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import com.easyapps.currencyConverter.ui.components.SpacerHorizontalThin
import com.easyapps.currencyConverter.ui.components.SpacerVertical
import com.easyapps.currencyConverter.ui.components.SpacerVerticalSmall
import com.easyapps.currencyConverter.ui.rates.models.RateItemUiState
import com.easyapps.currencyConverter.ui.rates.models.defaultRateItemUiState
import com.easyapps.currencyConverter.ui.rates.swipeToAction
import com.easyapps.currencyConverter.ui.test.reorder.reorderable.ReorderableLazyListState
import com.easyapps.currencyConverter.ui.test.reorder.reorderable.detectReorder
import com.easyapps.currencyConverter.ui.theme.ElevationSizeMedium
import com.easyapps.currencyConverter.ui.theme.ElevationSizeNormal
import com.easyapps.currencyConverter.ui.theme.IconSizeNormal
import com.easyapps.currencyConverter.ui.theme.SpaceLarge
import com.easyapps.currencyConverter.ui.theme.SpaceNormal
import com.easyapps.currencyConverter.ui.theme.SpaceSmall
import currencyconverter.composeapp.generated.resources.Res
import currencyconverter.composeapp.generated.resources.ic_pin
import currencyconverter.composeapp.generated.resources.ic_pin_filled
import currencyconverter.composeapp.generated.resources.ic_reorder
import kotlinx.coroutines.async
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import org.jetbrains.compose.resources.ExperimentalResourceApi
import org.jetbrains.compose.resources.painterResource
import kotlin.math.roundToInt

@OptIn(ExperimentalResourceApi::class)
@Composable
fun RateItem(
    modifier: Modifier = Modifier,
    uiState: RateItemUiState,
    onClicked: (rateItemUiState: RateItemUiState) -> Unit = { },
    onSwiped: (rateItemUiState: RateItemUiState) -> Unit = { }
) {
    val offsetX = remember { Animatable(0f) }

    val cs = rememberCoroutineScope()

    Surface(
        shape = MaterialTheme.shapes.medium,
        elevation = ElevationSizeNormal,
        modifier = modifier
            .clickable { onClicked(uiState) }
            .swipeToAction(
                offsetX = offsetX,
                maximumWidth = 200f,
                onAction = {
                    cs.launch {
                        offsetX.animateTo(0f)
                    }
                    onSwiped(uiState)
                }
            )
            /*            .dragToReorder(
                            rateItemUiState = rateItemUiState,
                            shoesArticles,
                            itemHeight,
                            updateSlideState,
                            isDraggedAfterLongPress = true,
                            { isDragged.value = true },
                            { cIndex, dIndex ->
                                isDragged.value = false
                                isPlaced.value = true
                                currentIndex.value = cIndex
                                destinationIndex.value = dIndex
                            }
                        )*/
            .fillMaxWidth()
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
                    style = MaterialTheme.typography.subtitle1,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                SpacerHorizontalThin()
                Text(
                    text = uiState.code + " (курс: ${uiState.rate})",
                    style = MaterialTheme.typography.body2,
                )
                SpacerHorizontalThin()
                Text(
                    text = uiState.value,
                    style = MaterialTheme.typography.body1,
                    maxLines = 2
                )
            }
            if (uiState.isPinned) {
                SpacerVerticalSmall()
                Icon(
                    painter = painterResource(Res.drawable.ic_reorder),
                    contentDescription = null,
                    modifier = Modifier.wrapContentWidth()
                )
            }
        }
    }
}

@OptIn(
    ExperimentalResourceApi::class, ExperimentalMaterialApi::class,
    ExperimentalFoundationApi::class
)
@Composable
fun RateItem2(
    modifier: Modifier = Modifier,
    uiState: RateItemUiState,
    onClicked: (uiState: RateItemUiState) -> Unit = { },
    onSwiped: (uiState: RateItemUiState) -> Unit = { },
    newOffsetY: (uiState: RateItemUiState, newOffsetY: Float) -> Unit,
    offsetY: Float
) {
    val cs = rememberCoroutineScope()

    val normalState = 0
    val swipedState = 1
    var swipableState2: SwipeableState<Int>? = null
    val swipeableState = rememberSwipeableState(
        initialValue = 0,
        confirmStateChange = {
            when (it) {
                swipedState -> {
                    cs.launch {
                        val c = async {
                            delay(150)
                            onSwiped(uiState)
                        }
                        val a = async {
                            swipableState2?.animateTo(
                                targetValue = normalState
                            )
                        }
                        a.await()
                        c.await()
                    }
                }
            }
            true
        }
    )
    swipableState2 = swipeableState

    var widthPx by remember { mutableStateOf(0) }
    var heightPx by remember { mutableStateOf(0) }

    val (widthDp, heightDp) = with(LocalDensity.current) {
        widthPx.toDp() to heightPx.toDp()
    }

    Box(
        modifier = modifier
            .onGloballyPositioned {
                widthPx = it.size.width
                heightPx = it.size.height
            }.let { m ->
                if (widthPx != 0) {
                    m.swipeable(
                        state = swipeableState,
                        anchors = mapOf(
                            0f to normalState,
                            -widthPx.toFloat() to swipedState
                        ),
                        orientation = Orientation.Horizontal,
                        thresholds = { _, _ -> FractionalThreshold(0.5f) },
                    )
                } else {
                    m
                }
            }
    ) {
        if (heightDp != 0.dp && widthDp != 0.dp) {
            Row(
                modifier = modifier
                    .size(
                        width = widthDp,
                        height = heightDp
                    )
            ) {
                SpacerVertical(size = SpaceLarge)
                Surface(
                    color = if (uiState.isPinned) {
                        Color.Red.copy(alpha = 0.3f)
                    } else {
                        Color.Green.copy(alpha = 0.3f)
                    },
                    shape = MaterialTheme.shapes.medium,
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
                            ).size(size = IconSizeNormal),
                            painter = painterResource(
                                if (uiState.isPinned) Res.drawable.ic_pin else Res.drawable.ic_pin_filled
                            ),
                            contentDescription = null
                        )
                    }
                }
            }
        }

        Surface(
            shape = MaterialTheme.shapes.medium,
            elevation = ElevationSizeNormal,
            modifier = modifier
                .clickable { onClicked(uiState) }
                .fillMaxWidth()
                .offset {
                    IntOffset(
                        swipeableState.offset.value.roundToInt(),
                        0
                    )
                }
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
                        style = MaterialTheme.typography.subtitle1,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    SpacerHorizontalThin()
                    Text(
                        text = uiState.code + " (курс: ${uiState.rate})",
                        style = MaterialTheme.typography.body2,
                    )
                    SpacerHorizontalThin()
                    Text(
                        text = uiState.value,
                        style = MaterialTheme.typography.body1,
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
                            .pointerInput("123") {
                                detectDragGesturesAfterLongPress { change, dragAmount ->
                                    println("detectDragGesturesAfterLongPress dragAmount = $dragAmount")
                                    newOffsetY.invoke(
                                        uiState,
                                        offsetY + dragAmount.y
                                    )
                                }
                            }
                    )
                }
            }
        }
    }
}

@OptIn(ExperimentalResourceApi::class, ExperimentalMaterialApi::class)
@Composable
fun RateItem3(
    modifier: Modifier = Modifier,
    uiState: RateItemUiState = defaultRateItemUiState,
    onClicked: (rateItemUiState: RateItemUiState) -> Unit = { },
    onSwiped: (rateItemUiState: RateItemUiState) -> Unit = { },
) {
    val cs = rememberCoroutineScope()
    // dismissState будет для каждого элемента в списке свой
    // Не надо держать мапу по идее
    val dismissState = rememberDismissState(
        confirmStateChange = { dismissValue ->
            // Если новое состояние - свайпнуто к началу
            // Говорим, что элемент свайпнут
            // Но не подтверждаем данное состояние
            // И тогда оно автоматически скипается
            if (dismissValue == DismissValue.DismissedToStart) {
                cs.launch {
                    // Небольшой дилей, чтоб дать элементу свайпнуться обратно
                    delay(150)
                    onSwiped(uiState)
                }
            }
            dismissValue != DismissValue.DismissedToStart
        }
    )

    // Вариант из урока
    if (dismissState.isDismissed(direction = DismissDirection.EndToStart)) {
        println("dismissState.isDismissed")
    }

    SwipeToDismiss(
        state = dismissState,
        modifier = modifier,
        directions = setOf(DismissDirection.EndToStart),
        background = {
            // Направление текущего свайпа
            val direction = dismissState.dismissDirection ?: return@SwipeToDismiss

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
                if (dismissState.targetValue == DismissValue.Default) 0.75f else 1f
            )

            Row(
                modifier = Modifier
                    .fillMaxSize()
            ) {
                SpacerVertical(size = SpaceLarge)
                Surface(
                    color = color,
                    shape = MaterialTheme.shapes.medium,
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
        }
    ) {
        Surface(
            shape = MaterialTheme.shapes.medium,
            elevation = ElevationSizeNormal,
            modifier = modifier
                .clickable { onClicked(uiState) }
                .fillMaxWidth()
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
                        style = MaterialTheme.typography.subtitle1,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    SpacerHorizontalThin()
                    Text(
                        text = uiState.code + " (курс: ${uiState.rate})",
                        style = MaterialTheme.typography.body2,
                    )
                    SpacerHorizontalThin()
                    Text(
                        text = uiState.value,
                        style = MaterialTheme.typography.body1,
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
                    )
                }
            }
        }
    }
}

@OptIn(ExperimentalResourceApi::class, ExperimentalMaterialApi::class)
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
    val dismissState = rememberDismissState(
        confirmStateChange = { dismissValue ->
            // Если новое состояние - свайпнуто к началу
            // Говорим, что элемент свайпнут
            // Но не подтверждаем данное состояние
            // И тогда оно автоматически скипается
            if (dismissValue == DismissValue.DismissedToStart) {
                cs.launch {
                    // Небольшой дилей, чтоб дать элементу свайпнуться обратно
                    delay(150)
                    onSwiped(uiState)
                }
            }
            dismissValue != DismissValue.DismissedToStart
        }
    )

    val elevation = animateDpAsState(
        if (isDragging) ElevationSizeMedium else ElevationSizeNormal
    )

    SwipeToDismiss(
        state = dismissState,
        modifier = modifier,
        directions = setOf(DismissDirection.EndToStart),
        background = {
            // Направление текущего свайпа
            val direction = dismissState.dismissDirection ?: return@SwipeToDismiss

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
                if (dismissState.targetValue == DismissValue.Default) 0.75f else 1f
            )

            Row(
                modifier = Modifier
                    .fillMaxSize()
            ) {
                SpacerVertical(size = SpaceLarge)
                Surface(
                    color = color,
                    shape = MaterialTheme.shapes.medium,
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
        }
    ) {
        Surface(
            shape = MaterialTheme.shapes.medium,
            elevation = elevation.value,
            modifier = modifier
                .clickable { onClicked(uiState) }
                .fillMaxWidth()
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
                        style = MaterialTheme.typography.subtitle1,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    SpacerHorizontalThin()
                    Text(
                        text = uiState.code + " (курс: ${uiState.rate})",
                        style = MaterialTheme.typography.body2,
                    )
                    SpacerHorizontalThin()
                    Text(
                        text = uiState.value,
                        style = MaterialTheme.typography.body1,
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
