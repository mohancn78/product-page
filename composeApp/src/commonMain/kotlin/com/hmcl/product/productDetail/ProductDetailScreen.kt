package com.hmcl.product.productDetail

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.layout.boundsInWindow
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.unit.dp
import com.hmcl.product.components.toolbar.SliderToolbar
import com.hmcl.product.components.imageviews.ImageView
import com.hmcl.product.app.theme.AppColor
import com.hmcl.product.app.theme.AppColor.requestRaisedGradient
import com.hmcl.product.components.textviews.StyleBody12Regular
import com.hmcl.product.shared.getPlatformType
import com.hmcl.product.util.Constants
import productpage.composeapp.generated.resources.Res
import productpage.composeapp.generated.resources.maverick_bike_bg_image
import productpage.composeapp.generated.resources.product_bike_image

@Composable
fun ProductDetailScreen(
    inset: PaddingValues,
    onClick: () -> Unit = {},
) {
    val scrollState = rememberScrollState()
    var bikeDetailVisible by remember { mutableStateOf(true) }
    val isBikePremium = remember { mutableStateOf(true) }

    Box(
        modifier =
            Modifier
                .padding(bottom = inset.calculateBottomPadding())
                .fillMaxSize()
                .background(if (isBikePremium.value) AppColor.Black else AppColor.WindowBgLight)
    ) {
        Column(
            modifier = Modifier.verticalScroll(scrollState)
        ) {
            ProductImage(isBikePremium.value)

            BikeDetail(
                modifier =
                    Modifier
                        .offset(y = if (isBikePremium.value) (-200).dp else (-65).dp)
                        .onGloballyPositioned { coords ->
                            val parentBounds = coords.parentLayoutCoordinates?.boundsInWindow()
                            val childBounds = coords.boundsInWindow()
                            bikeDetailVisible = parentBounds?.overlaps(childBounds) == true
                        },
                isBikePremium = isBikePremium
            )
            CompleteProductDetails(isBikePremium.value)
        }
        AnimatedVisibility(
            visible = !bikeDetailVisible,
            enter = fadeIn() + slideInVertically { it / 2 },
            exit = fadeOut() + slideOutVertically { it / 2 },
            modifier = Modifier.align(Alignment.BottomCenter)
        ) {
            BookAndEnquireButton(
                isBikePremium = isBikePremium,
                showCardView = true,
                modifier = Modifier.fillMaxWidth(),
                cardModifier = Modifier.padding(vertical = 20.dp, horizontal = 24.dp)
            )
        }
        ProductToolbar(
            isBikePremium = isBikePremium.value,
            bikeDetailVisible = bikeDetailVisible,
            onClick = onClick
        )
    }
}

@Composable
fun ProductImage(isBikePremium: Boolean) {
    ImageView(
        imageRes = if (isBikePremium) Res.drawable.maverick_bike_bg_image else Res.drawable.product_bike_image,
        contentScale = ContentScale.Crop,
        modifier =
            Modifier
                .fillMaxWidth()
                .clip(
                    RoundedCornerShape(
                        bottomStart = if (isBikePremium) 0.dp else 16.dp,
                        bottomEnd = if (isBikePremium) 0.dp else 16.dp
                    )
                )
    )
}
