package com.hmcl.product.components.cards

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.hmcl.product.components.extensions.clickDebounce
import com.hmcl.product.app.theme.AppColor
import com.hmcl.product.app.theme.AppColor.cardColorPrimary
import com.hmcl.product.app.theme.AppColor.gradientOrange1
import com.hmcl.product.app.theme.AppColor.gradientOrange2
import com.hmcl.product.app.theme.AppColor.gradientOrange3

@Composable
fun CardView(
    modifier: Modifier = Modifier,
    cardBgColor: Color? = null,
    elevation: Int? = null,
    borderStroke: BorderStroke? = null,
    radius: Int = 16,
    content: @Composable () -> Unit,
) {
    Card(
        elevation =
            if (elevation != null) {
                CardDefaults.cardElevation(
                    defaultElevation = elevation.dp
                )
            } else {
                CardDefaults.cardElevation()
            },
        shape = RoundedCornerShape(radius.dp),
        colors = CardDefaults.cardColors(cardBgColor ?: cardColorPrimary),
        modifier = modifier.fillMaxWidth().wrapContentHeight(),
        border = borderStroke
    ) {
        content()
    }
}

@Composable
fun CardViewGoldenBorder(
    modifier: Modifier = Modifier,
    elevation: Int? = null,
    borderStroke: BorderStroke = BorderStroke(
        0.5.dp,
        Brush.linearGradient(
            listOf(gradientOrange3, gradientOrange2, gradientOrange1)
        )
    ),
    content: @Composable () -> Unit,
) {
    CardView(modifier, borderStroke = borderStroke, elevation = elevation) {
        content()
    }
}

@Composable
fun CardViewWithBorder(
    boxPadding: Int = 0,
    backgroundColor: Color = AppColor.White,
    borderColor: Color = AppColor.dividerColor,
    borderGradient: Brush? = null,
    elevation: Int = 0,
    borderWidth: Float = .5f,
    cornerRadius: Int = 16,
    clickListener: (() -> Unit)? = null,
    modifier: Modifier = Modifier.fillMaxWidth(),
    childAlignment: Alignment = Alignment.TopStart,
    gradientBackground: Brush =
        Brush.verticalGradient(
            listOf(
                Color.Transparent,
                Color.Transparent
            )
        ),
    fullSize: Boolean = true,
    fullWidth: Boolean = true,
    content: @Composable BoxScope.() -> Unit,
) {
    val cornerShape = RoundedCornerShape(cornerRadius.dp)
    val borderStroke =
        if (borderGradient != null) {
            BorderStroke(borderWidth.dp, borderGradient)
        } else {
            BorderStroke(borderWidth.dp, borderColor)
        }
    Card(
        elevation =
            CardDefaults.cardElevation(
                defaultElevation = elevation.dp
            ),
        colors = CardDefaults.cardColors(backgroundColor),
        border = borderStroke,
        shape = cornerShape,
        modifier = modifier
    ) {
        Box(
            modifier =
                Modifier
                    .background(brush = gradientBackground)
                    .clickDebounce(enableClick = clickListener != null) { clickListener?.invoke() }
                    .padding(boxPadding.dp)
                    .then(
                        if (fullSize) {
                            Modifier.fillMaxSize()
                        } else {
                            if (fullWidth) {
                                Modifier.wrapContentHeight().fillMaxWidth()
                            } else {
                                Modifier.wrapContentHeight().wrapContentWidth()
                            }
                        }
                    ),
            contentAlignment = childAlignment
        ) {
            content()
        }
    }
}





