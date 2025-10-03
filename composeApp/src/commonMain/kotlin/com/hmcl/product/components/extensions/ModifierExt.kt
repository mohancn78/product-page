package com.hmcl.product.components.extensions

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Paint
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.clipRect
import androidx.compose.ui.input.pointer.PointerEventPass
import androidx.compose.ui.input.pointer.PointerInputChange
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.hmcl.product.app.theme.AppColor.Black
import com.hmcl.product.app.theme.AppColor.White
import com.hmcl.product.app.theme.AppColor.shadowColor
import kotlinx.datetime.Clock

fun Modifier.component(): Modifier = this.componentVertical().componentHorizontal()

fun Modifier.componentVertical(): Modifier = this.padding(top = 12.dp, bottom = 18.dp)

fun Modifier.componentHorizontal(): Modifier = this.padding(horizontal = 24.dp)



@Composable
fun Modifier.clickWithDebounce(
    enableClick: Boolean = true,
    allowDebounce: Boolean = true,
    intervalMillis: Long = 800,
    onClick: () -> Unit,
): Modifier {
    val lastClickTime = remember { mutableStateOf(0L) }

    return this.then(
        clickable(
            indication = null,
            interactionSource = remember { MutableInteractionSource() }
        ) {
            val currentTime = Clock.System.now().toEpochMilliseconds()
            if (enableClick) {
                if (allowDebounce) {
                    if (currentTime - lastClickTime.value >= intervalMillis) {
                        lastClickTime.value = currentTime
                        onClick()
                    }
                } else {
                    onClick()
                }
            }
        }
    )
}

fun Modifier.commonColumnModifier(): Modifier =
    this
        .fillMaxWidth()
        .padding(18.dp)
        .background(White)

fun Modifier.commonShadow(
    radius: Int,
    shadowAlpha: Float = 0.14f,
    elevation: Int = 12,
): Modifier =
    this.shadow(
        elevation = elevation.dp,
        shape = RoundedCornerShape(radius.dp),
        spotColor = shadowColor.copy(alpha = shadowAlpha),
        ambientColor = shadowColor.copy(alpha = shadowAlpha),
        clip = true
    )

fun Modifier.innerShadow(
    color: Color = Black.copy(alpha = 0.3f),
    spread: Dp = 8.dp,
) = drawWithContent {
    drawContent()

    val transparentColor = color.copy(alpha = 0f)

    // Top shadow
    clipRect {
        drawRect(
            brush =
                Brush.verticalGradient(
                    colors = listOf(color, transparentColor),
                    startY = 0f,
                    endY = spread.toPx()
                )
        )
    }

    // Bottom shadow
    clipRect {
        drawRect(
            brush =
                Brush.verticalGradient(
                    colors = listOf(transparentColor, color),
                    startY = size.height - spread.toPx(),
                    endY = size.height
                )
        )
    }

    // Left shadow
    clipRect {
        drawRect(
            brush =
                Brush.horizontalGradient(
                    colors = listOf(color, transparentColor),
                    startX = 0f,
                    endX = spread.toPx()
                )
        )
    }

    // Right shadow
    clipRect {
        drawRect(
            brush =
                Brush.horizontalGradient(
                    colors = listOf(transparentColor, color),
                    startX = size.width - spread.toPx(),
                    endX = size.width
                )
        )
    }
}

/**Disable click event on main composable*/
fun Modifier.gesturesDisabled(disabled: Boolean = true) =
    if (disabled) {
        pointerInput(Unit) {
            awaitPointerEventScope {
                while (true) {
                    awaitPointerEvent(pass = PointerEventPass.Initial)
                        .changes
                        .forEach(PointerInputChange::consume)
                }
            }
        }
    } else {
        this
    }

fun Modifier.borderOnCorners(
    cornerSize: Dp = 16.dp,
    borderWidth: Dp = 2.dp,
    borderColor: Color = White,
): Modifier =
    this.then(
        Modifier.drawBehind {
            val cornerSizePx = cornerSize.toPx()
            val borderWidthPx = borderWidth.toPx()

            // Paint for the border
            val borderPaint =
                Paint().apply {
                    color = borderColor
                    strokeWidth = borderWidthPx
                    isAntiAlias = true
                }

            // Draw corners (rounded rectangles)
            drawRoundRect(
                color = borderColor,
                size = Size(cornerSizePx, cornerSizePx),
                topLeft = Offset(0f, 0f),
                style = Stroke(borderWidthPx)
            )

            // Repeat for other corners
            drawRoundRect(
                color = borderColor,
                size = Size(cornerSizePx, cornerSizePx),
                topLeft = Offset(size.width - cornerSizePx, 0f),
                style = Stroke(borderWidthPx)
            )
            drawRoundRect(
                color = borderColor,
                size = Size(cornerSizePx, cornerSizePx),
                topLeft = Offset(0f, size.height - cornerSizePx),
                style = Stroke(borderWidthPx)
            )
            drawRoundRect(
                color = borderColor,
                size = Size(cornerSizePx, cornerSizePx),
                topLeft = Offset(size.width - cornerSizePx, size.height - cornerSizePx),
                style = Stroke(borderWidthPx)
            )
        }
    )

fun Modifier.clickDebounce(
    enableClick: Boolean = true,
    intervalMillis: Long = 600L,
    onClick: () -> Unit,
): Modifier = this.pointerInput(enableClick, intervalMillis) {
    var lastClickTime = 0L

    detectTapGestures {
        if (!enableClick) return@detectTapGestures

        val currentTime = Clock.System.now().toEpochMilliseconds()
        if (currentTime - lastClickTime >= intervalMillis) {
            lastClickTime = currentTime
            onClick()
        }
    }
}
