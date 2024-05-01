package com.easyapps.currencyConverter.ui.test.swiper

import androidx.compose.animation.core.animateOffsetAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CornerSize
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Surface
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.blur
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.easyapps.currencyConverter.ui.theme.RadiusMedium
import com.easyapps.currencyConverter.ui.theme.SpaceLarge
import com.easyapps.currencyConverter.ui.theme.SpaceNormal
import com.easyapps.currencyConverter.ui.theme.SpaceZero
import kotlin.math.abs

data class SwipeElement(
    val title: String
)

data class SwiperViewState(
    val firstElement: SwipeElement,
    val secondElement: SwipeElement,
    val isThirdElement: Boolean,
    val isFourthElement: Boolean
)

@Composable
fun SwiperContent(
    log: (message: String) -> Unit = {}
) {
    var rootWidthPx by remember { mutableStateOf(1f) }
    var rootHeightPx by remember { mutableStateOf(1f) }

    // Максимальное смещение за пределы жкрана?
    val maxHorizontalOffset = rootWidthPx * 2
    val maxVerticalOffset = rootHeightPx

    // Внешний контейнер в рамках которого будет свайп
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colors.background)
            .onGloballyPositioned {
                rootWidthPx = it.size.width.toFloat()
                rootHeightPx = it.size.height.toFloat()
            }
    ) {
        // Свободное перемещение карточки
        val isFreeDrag = false

        // Смещение первого элемента
        var offset by remember { mutableStateOf(Offset.Zero) }
        log("offset.x = ${offset.x}")
        log("offset.y = ${offset.y}")

        var isDragged by remember {
            mutableStateOf(false)
        }
        log("isDragged = $isDragged")

        val animOffset = if (isDragged) offset else {
            val state by animateOffsetAsState(
                targetValue = offset,
                label = "",
                animationSpec = tween(
                    500
                )
            )
            state
        }

        // Ширина и высота первого элемента
        var widthPx by remember { mutableIntStateOf(1) }
        var heightPx by remember { mutableIntStateOf(1) }
        log("widthPx = $widthPx")
        log("heightPx = $heightPx")

        // Рассчитаем текущий прогресс
        val horizontalProgress = animOffset.x / widthPx
        val verticalProgress = animOffset.y / widthPx
        val absHorizontalProgress = abs(horizontalProgress)
        val absVerticalProgress = abs(verticalProgress)
        val progress = absHorizontalProgress.coerceAtLeast(absVerticalProgress)
        log("horizontalProgress = $horizontalProgress")
        log("verticalProgress = $verticalProgress")
        log("progress = $progress")

        // Масштабы карточек
        val scale0 = 1f
        val scale1 = 0.9f
        val scale2 = 0.8f
        val scale3 = 0.7f

        // Смещения карточек
        val translationY0 = SpaceZero
        val translationY1 = SpaceLarge
        val translationY2 = SpaceLarge * 2
        val translationY3 = SpaceLarge * 3

        // Максимальный 0 элемента
        val maxRotation0 = 50f

        // Предельное значение смещения
        val verticalThresholdPart = 0.5f
        val horizontalThresholdPart = 0.5f

        val needStartAnim = !isDragged && offset != Offset.Zero

        LaunchedEffect(key1 = needStartAnim) {
            log("needStartAnim launched")

            val isVerticalSwiped = absVerticalProgress > verticalThresholdPart
            val isHorizontalSwiped = absHorizontalProgress > horizontalThresholdPart

            offset = when {
                isVerticalSwiped && isHorizontalSwiped -> {
                    log("isVerticalSwiped && isHorizontalSwiped")
                    if (absHorizontalProgress >= absVerticalProgress) {
                        getHorizontalOffset(
                            maxHorizontalOffset = maxHorizontalOffset,
                            horizontalProgress = horizontalProgress
                        )
                    } else {
                        getVerticalOffset(
                            maxVerticalOffset = maxVerticalOffset,
                            verticalProgress = verticalProgress
                        )
                    }
                }

                // вертикальная анимация свайпа
                isVerticalSwiped -> {
                    log("isVerticalSwiped")
                    getVerticalOffset(
                        maxVerticalOffset = maxVerticalOffset,
                        verticalProgress = verticalProgress
                    )
                }
                // горизонтальная анимация свайпа
                isHorizontalSwiped -> {
                    log("isHorizontalSwiped")
                    getHorizontalOffset(
                        maxHorizontalOffset = maxHorizontalOffset,
                        horizontalProgress = horizontalProgress
                    )
                }

                else -> {
                    log("else")
                    Offset.Zero
                }// Анимация возврата
            }
        }

        // 3 элемент
        Card(
            modifier = Modifier
                .align(alignment = Alignment.Center)
                .graphicsLayer {
                    translationY = calculateValue(
                        progress = progress,
                        initial = translationY3.toPx(),
                        target = translationY2.toPx()
                    )

                    val scale = calculateValue(
                        progress = progress,
                        initial = scale3,
                        target = scale2
                    )
                    scaleX = scale
                    scaleY = scale
                }
                .alpha(
                    calculateValue(
                        progress = progress,
                        initial = 0f,
                        target = 1f
                    )
                ),
            rootWidthPx = rootWidthPx
        )

        // 2 элемент
        Card(
            modifier = Modifier
                .align(alignment = Alignment.Center)
                .graphicsLayer {
                    translationY = calculateValue(
                        progress = progress,
                        initial = translationY2.toPx(),
                        target = translationY1.toPx(),
                    )
                    val scale = calculateValue(
                        progress = progress,
                        initial = scale2,
                        target = scale1
                    )
                    scaleX = scale
                    scaleY = scale
                },
            rootWidthPx = rootWidthPx
        )

        // 1 элемент
        Card(
            modifier = Modifier
                .align(alignment = Alignment.Center)
                .graphicsLayer {
                    translationY = calculateValue(
                        progress = progress,
                        initial = translationY1.toPx(),
                        target = translationY0.toPx()
                    )
                    val scale = calculateValue(
                        progress = progress,
                        initial = scale1,
                        target = scale0
                    ).apply {
                        log("card2 scale = $this")
                    }
                    scaleX = scale
                    scaleY = scale
                },
            rootWidthPx = rootWidthPx
        )

        val dragModifier3 = Modifier.pointerInput("1") {
            detectDragGestures(
                onDragStart = {
                    isDragged = true
                },
                onDragEnd = {
                    isDragged = false
                },
                onDragCancel = {
                    isDragged = false
                },
                onDrag = { _, dragAmount ->
                    offset += dragAmount
                }
            )
        }

        // 0 элемент
        Card(
            modifier = dragModifier3
                .align(alignment = Alignment.Center)
                .onGloballyPositioned {
                    widthPx = it.size.width
                    heightPx = it.size.height
                }
                .graphicsLayer {
                    translationX = animOffset.x
                    translationY = animOffset.y
                    rotationZ = calculateValue(
                        progress = horizontalProgress,
                        initial = 0f,
                        target = maxRotation0
                    ).apply {
                        log("rotationZ = $this")
                    }
                },
            foregroundColor = calculateValue(
                progress = absHorizontalProgress,
                initial = 0f,
                target = 0.6f,
            ).let {
                when {
                    horizontalProgress > 0 -> Color.Green.copy(alpha = it)
                    horizontalProgress < 0 -> Color.Red.copy(alpha = it)
                    else -> Color.Transparent
                }
            },
            blurRadius = calculateValue(
                progress = absHorizontalProgress,
                initial = 0f,
                target = 4f
            ).dp,
            rootWidthPx = rootWidthPx
        )
    }
}

fun getHorizontalOffset(
    maxHorizontalOffset: Float,
    horizontalProgress: Float
): Offset {
    return Offset(
        x = if (horizontalProgress > 0) {
            maxHorizontalOffset
        } else {
            -maxHorizontalOffset
        },
        y = 0f
    )
}

private fun getVerticalOffset(
    maxVerticalOffset: Float,
    verticalProgress: Float
): Offset {
    return Offset(
        x = 0f,
        y = if (verticalProgress > 0) {
            maxVerticalOffset
        } else {
            -maxVerticalOffset
        }
    )
}

fun main() {

}

private fun calculateValue(
    progress: Float,
    initial: Float,
    target: Float
): Float {
    val cleanProgress = if (progress > 1f) {
        1f
    } else {
        progress
    }
    return initial + (target - initial) * cleanProgress
}

@Composable
private fun Card(
    modifier: Modifier = Modifier,
    foregroundColor: Color? = null,
    blurRadius: Dp? = null,
    rootWidthPx: Float
) {
    val rootWidthDp = with(LocalDensity.current) {
        rootWidthPx.toDp()
    }
    val cardWidth = rootWidthDp - SpaceLarge

    Surface(
        modifier
            .size(
                height = 400.dp,
                width = cardWidth
            )
            .background(color = MaterialTheme.colors.surface),
        elevation = 40.dp,
        border = BorderStroke(
            width = 1.dp,
            color = MaterialTheme.colors.onSurface
        ),
        shape = RoundedCornerShape(CornerSize(size = RadiusMedium))
    ) {
        Box(
            modifier = Modifier
                .padding(all = SpaceNormal)
                .let {
                    if (blurRadius != null) {
                        it.blur(blurRadius)
                    } else {
                        it
                    }
                }
        ) {
            Text(
                modifier = Modifier
                    .align(Alignment.TopCenter),
                text = "top"
            )

            Text(
                modifier = Modifier
                    .align(Alignment.BottomCenter),
                text = "bottom"
            )

            Text(
                modifier = Modifier
                    .align(Alignment.CenterStart),
                text = "left"
            )

            Text(
                modifier = Modifier
                    .align(Alignment.CenterEnd),
                text = "right"
            )

            Text(
                modifier = Modifier
                    .align(Alignment.Center),
                text = "element 1"
            )
        }

        if (foregroundColor != null && blurRadius != null) {
            Box(
                modifier = Modifier
                    .background(color = foregroundColor)
            )
        }
    }

}