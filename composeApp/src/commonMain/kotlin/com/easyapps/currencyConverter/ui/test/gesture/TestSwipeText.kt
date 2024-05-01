package com.easyapps.currencyConverter.ui.test.gesture

import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.Orientation
import androidx.compose.foundation.gestures.detectDragGesturesAfterLongPress
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.size
import androidx.compose.material.ExperimentalMaterialApi
import androidx.compose.material.Text
import androidx.compose.material.rememberSwipeableState
import androidx.compose.material.swipeable
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.PointerInputChange
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import kotlin.math.roundToInt

@OptIn(ExperimentalMaterialApi::class)
@Composable
fun TestSwipeText() {
    val squareSize = 100.dp

    val sizePx = with(LocalDensity.current) {
        squareSize.toPx()
    }
    val swipeableState = rememberSwipeableState(
        initialValue = 0
    )

    var y by remember { mutableStateOf(0) }

    Box(
        modifier = Modifier
            .swipeable(
                state = swipeableState,
                anchors = mapOf(
                    Pair(0f, 0),
                    Pair(sizePx, 1),
                    Pair(sizePx * 2, 2),
                ),
                orientation = Orientation.Horizontal
            )
            .pointerInput("1") {
                detectDragGesturesAfterLongPress(
                    onDrag = { change: PointerInputChange, dragAmount: Offset ->
                        println("dragAmount = $dragAmount")
                        y += y + dragAmount.y.toInt()
                    }
                )
            }
            .fillMaxSize()
    ) {
        Text(
            modifier = Modifier
                .offset {
                    IntOffset(
                        swipeableState.offset.value.roundToInt(),
                        y
                    )
                }
                .size(size = squareSize)
                .background(color = Color.Magenta),
            text = "123",
            textAlign = TextAlign.Center
        )
    }
}