package com.hmcl.product.productDetail

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.hmcl.product.app.theme.AppColor
import com.hmcl.product.app.theme.AppColor.requestRaisedGradient
import com.hmcl.product.components.textviews.StyleBody12Regular
import com.hmcl.product.components.toolbar.SliderToolbar
import com.hmcl.product.shared.getPlatformType
import com.hmcl.product.util.Constants

@Composable
fun ProductToolbar(
    isBikePremium: Boolean,
    bikeDetailVisible: Boolean,
    onClick: () -> Unit
) {
    val premiumbikeGradient = listOf(Color(0xFF0F0F0F), Color(0xFF0F0F0F).copy(alpha = 0f))
    val transparentColor = listOf(Color.Transparent, Color.Transparent)

    val toolBarColor = when {
        isBikePremium && bikeDetailVisible -> Brush.verticalGradient(colors = transparentColor)
        isBikePremium && !bikeDetailVisible -> Brush.verticalGradient(colors = premiumbikeGradient)
        !isBikePremium && bikeDetailVisible -> Brush.verticalGradient(colors = transparentColor)
        else -> Brush.verticalGradient(colors = requestRaisedGradient)
    }

    ProductPageToolbar(
        appbarGradient = toolBarColor,
        imagTint = if (isBikePremium) AppColor.White else null,
        onClick = {
            onClick()
        }
    )
}

@Composable
fun ProductPageToolbar(
    appbarGradient: Brush,
    imagTint: Color? = null,
    onClick: () -> Unit = {},
    toolBarText: String = ""
) {
    Box(
        Modifier
            .background(appbarGradient)
            .padding(
                top = if (getPlatformType().equals(
                        Constants.IOS,
                        ignoreCase = true
                    )
                ) 10.dp else 0.dp
            )
    ) {
        SliderToolbar(
            toolBarText,
            showUpIcon = true,
            StyleBody12Regular(),
            imagTint = imagTint,
            backCallBack = {
                onClick()
            }
        )
    }
}
