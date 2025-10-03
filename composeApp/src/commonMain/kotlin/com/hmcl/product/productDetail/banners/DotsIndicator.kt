package com.hmcl.product.productDetail.banners

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.hmcl.product.app.theme.AppColor
import kotlinx.coroutines.delay

@Composable
fun DotsIndicator(
    animationDurationMillis: Int = 300,
    currentPage: Int,
    pageCount: Int,
    boxAlignment: Alignment = Alignment.Center,
    modifier: Modifier = Modifier,
    selectedDotColor: Color = AppColor.SemanticRed,
    unSelectedDotColor: Color = AppColor.dividerColor,
    isWidthAnimation: Boolean = true,
    fullWidthIndicator: Boolean = false,
) {
    val animatable = remember { Animatable(0f) }
    var isAnimatingCurrentPage by remember(currentPage) { mutableStateOf(false) }

    LaunchedEffect(currentPage, fullWidthIndicator) {
        if (fullWidthIndicator) {
            animatable.stop()
            animatable.snapTo(0f)
            isAnimatingCurrentPage = true
            animatable.animateTo(
                targetValue = 1f,
                animationSpec = tween(
                    durationMillis = animationDurationMillis,
                    easing = LinearEasing
                )
            )
        } else {
            animatable.stop()
            animatable.snapTo(0f)
            isAnimatingCurrentPage = false
        }
    }

    Box(modifier = modifier, contentAlignment = boxAlignment) {
        Row(
            horizontalArrangement = Arrangement.spacedBy(4.dp),
            modifier = if (fullWidthIndicator) Modifier.fillMaxWidth() else Modifier
        ) {
            repeat(pageCount) { pageIndex ->
                if (fullWidthIndicator) {
                    val fillFraction = when (pageIndex) {
                        currentPage -> if (isAnimatingCurrentPage) animatable.value else 1f
                        else -> 0f
                    }

                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .height(7.dp)
                            .clip(CircleShape)
                            .background(unSelectedDotColor)
                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxHeight()
                                .fillMaxWidth(fillFraction)
                                .clip(CircleShape)
                                .background(selectedDotColor)
                        )
                    }
                } else {
                    val isSelectedDot = currentPage == pageIndex
                    val outerDotModifier = Modifier
                        .width(if (isSelectedDot && isWidthAnimation) 30.dp else 7.dp)
                        .height(7.dp)
                        .clip(CircleShape)
                        .background(unSelectedDotColor)

                    var innerDotTargetWidth by remember(pageIndex) { // Keyed by pageIndex
                        mutableStateOf(
                            if (currentPage == pageIndex && isWidthAnimation) 7.dp
                            else if (currentPage == pageIndex) 30.dp
                            else 7.dp
                        )
                    }

                    LaunchedEffect(isSelectedDot, isWidthAnimation, pageIndex) {
                        if (isSelectedDot) {
                            if (isWidthAnimation) {
                                if (innerDotTargetWidth != 7.dp && innerDotTargetWidth != 30.dp) innerDotTargetWidth =
                                    7.dp
                                delay(1300)
                                innerDotTargetWidth = 30.dp
                            } else {
                                innerDotTargetWidth = 30.dp
                            }
                        } else {
                            innerDotTargetWidth = 7.dp
                        }
                    }

                    val animatedInnerDotWidth by animateDpAsState(
                        targetValue = innerDotTargetWidth,
                        animationSpec = tween(
                            durationMillis = animationDurationMillis,
                            easing = FastOutSlowInEasing
                        ),
                        label = "innerDotWidthAnimation"
                    )

                    Box(modifier = outerDotModifier) {
                        if (isSelectedDot) {
                            Box(
                                modifier = Modifier
                                    .width(animatedInnerDotWidth)
                                    .height(7.dp)
                                    .clip(CircleShape)
                                    .background(selectedDotColor)
                            )
                        }
                    }
                }
            }
        }
    }
}
