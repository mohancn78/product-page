package com.hmcl.product.components.actionbar

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.LinearOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.hmcl.product.shared.getPlatformType
import com.hmcl.product.util.Constants

private val gradientTop = Color(0xFFFFD9CD)
private val gradientBottom = Color(0x00FFDACE)

@Composable
fun AppThemedPage(content: @Composable () -> Unit) {
    val customTopColor = Brush.verticalGradient(listOf(gradientTop, gradientBottom))

    Box(Modifier.fillMaxSize()) {
        Column(Modifier.fillMaxSize().background(gradientBottom)) {
            Box(
                Modifier
                    .fillMaxWidth()
                    .height(getActionBarHeight())
                    .background(customTopColor)
            )
        }
        Column(Modifier.padding(top = 34.dp)) {
            content()
        }
    }
}

@Composable
fun ActionBar(
    modifier: Modifier = Modifier,
    topColor: Color? = null,
    topGradient: List<Color>? = null,
    content: @Composable () -> Unit,
) {
    val customTopColor = topColor?.let { Brush.verticalGradient(listOf(it, it)) } ?: run { topGradient?.let { Brush.verticalGradient(it) } }

    Column(modifier.fillMaxWidth(), horizontalAlignment = Alignment.CenterHorizontally) {
        Box(
            modifier =
                Modifier
                    .fillMaxWidth()
                    .height(getActionBarHeight())
                    .background(
                        customTopColor ?: Brush.verticalGradient(listOf(gradientTop, gradientBottom))
                    ).padding(top = if (getPlatformType().equals(Constants.IOS, ignoreCase = true)) 34.dp else 24.dp)
        ) {
            content()
        }
    }
}

@Composable
fun ActionBarWithEffect(
    modifier: Modifier = Modifier,
    topColor: Color? = null,
    topGradient: List<Color>? = null,
    content: @Composable () -> Unit,
) {
    val targetGradient =
        when {
            topColor != null -> listOf(topColor, topColor)
            topGradient != null -> topGradient
            else -> listOf(gradientTop, gradientBottom)
        }

    val animatedColors =
        targetGradient.mapIndexed { index, color ->
            animateColorAsState(
                targetValue = color,
                animationSpec = tween(durationMillis = 600, easing = LinearOutSlowInEasing)
            )
        }

    val animatedBrush = Brush.verticalGradient(colors = animatedColors.map { it.value })

    val isIOS = getPlatformType().equals(Constants.IOS, ignoreCase = true)
    val topPadding = if (isIOS) 34.dp else 24.dp
    val totalHeight = if (isIOS) 94.dp else 84.dp

    Column(
        modifier =
            Modifier
                .fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            modifier =
                Modifier
                    .fillMaxWidth()
                    .height(totalHeight)
                    .background(animatedBrush)
                    .padding(top = topPadding)
        ) {
            content()
        }
    }
}

@Composable
fun ActionBarWithEffect2(
    modifier: Modifier = Modifier,
    scrollOffset: Float = 0f,
    topColor: Color? = null,
    topGradient: List<Color>? = null,
    content: @Composable () -> Unit,
) {
    val targetGradient =
        when {
            topColor != null -> listOf(topColor, topColor)
            topGradient != null -> topGradient
            else -> listOf(gradientTop, gradientBottom)
        }

    val animatedColors =
        targetGradient.mapIndexed { index, color ->
            animateColorAsState(targetValue = color, label = "AnimatedGradientColor$index")
        }

    val animatedBrush = Brush.verticalGradient(colors = animatedColors.map { it.value })

    val isIOS = getPlatformType().equals(Constants.IOS, ignoreCase = true)
    val topPadding = if (isIOS) 34.dp else 24.dp
    val totalHeight = if (isIOS) 94.dp else 84.dp

    // Define a parallax offset in pixels
    val parallaxOffsetPx = scrollOffset * 0.3f

    Column(
        modifier =
            modifier
                .fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            modifier =
                Modifier
                    .fillMaxWidth()
                    .height(totalHeight)
                    .drawBehind {
                        // Shift the gradient's position vertically to simulate parallax
                        drawRect(
                            brush =
                                Brush.verticalGradient(
                                    colors = animatedColors.map { it.value },
                                    startY = parallaxOffsetPx,
                                    endY = (size.height + (parallaxOffsetPx))
                                ),
                            size = size
                        )
                    }.padding(top = topPadding)
        ) {
            content()
        }
    }
}

fun getActionBarHeight() = if (getPlatformType().equals(Constants.IOS, ignoreCase = true)) 94.dp else 84.dp
