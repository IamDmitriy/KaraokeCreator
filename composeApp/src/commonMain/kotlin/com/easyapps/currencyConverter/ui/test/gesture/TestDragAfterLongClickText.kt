package com.easyapps.currencyConverter.ui.test.gesture

import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.Orientation
import androidx.compose.foundation.gestures.draggable
import androidx.compose.foundation.gestures.rememberDraggableState
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp

@Composable
fun TestDragAfterLongClickText() {
    var offset by remember { mutableStateOf(Offset.Zero) }
    Box(
        modifier = Modifier
            .draggable(
                state = rememberDraggableState {
                    offset = Offset(
                        x = offset.x + it,
                        y = offset.y
                    )
                },
                orientation = Orientation.Horizontal
            )
            .fillMaxSize()
    ) {
        Text(
            modifier = Modifier
                .graphicsLayer {
                    translationX = offset.x
                }
                .size(size = 100.dp)
                .background(color = Color.Magenta),
            text = "123",
            textAlign = TextAlign.Center
        )
    }
}