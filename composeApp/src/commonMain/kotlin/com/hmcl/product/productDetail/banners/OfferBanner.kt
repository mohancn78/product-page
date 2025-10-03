package com.hmcl.product.productDetail.banners

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.EaseInOutQuad
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.hmcl.product.components.imageviews.ImageView
import com.hmcl.product.components.paddings.PaddingY
import com.hmcl.product.components.textviews.StyleTransHeading16Bold
import com.hmcl.product.components.textviews.StyleTransTitle12Regular
import com.hmcl.product.components.textviews.StyleTransTitle14Bold
import com.hmcl.product.components.textviews.TextView
import com.hmcl.product.app.theme.AppColor
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import org.jetbrains.compose.resources.DrawableResource
import productpage.composeapp.generated.resources.Res
import productpage.composeapp.generated.resources.banner_product_image
import productpage.composeapp.generated.resources.black_scrim_image
import productpage.composeapp.generated.resources.expert_opinion_image

@Composable
fun OfferBanner(isBikePremium: Boolean) {
    val currentIndex = remember { mutableStateOf(0) }
    val alphaOutgoing = remember { Animatable(1f) }
    val alphaIncoming = remember { Animatable(0f) }
    val scaleIncoming = remember { Animatable(0f) }
    val glowIncoming = remember { Animatable(0f) }
    val bannerList =
        listOf(
            Res.drawable.banner_product_image,
            Res.drawable.expert_opinion_image,
            Res.drawable.banner_product_image
        )

    val nextIndex = (currentIndex.value + 1) % bannerList.size
    LaunchedEffect(currentIndex.value) {
        launch {
            delay(100)
            alphaIncoming.animateTo(1f, tween(300, easing = EaseInOutQuad))
            scaleIncoming.animateTo(1f, tween(300, easing = EaseInOutQuad))
            glowIncoming.animateTo(1f, tween(300, easing = EaseInOutQuad))
        }
        launch {
            delay(1000)
            alphaOutgoing.animateTo(0f, tween(500, easing = EaseInOutQuad))
        }

        delay(5000)
        currentIndex.value = (currentIndex.value + 1) % bannerList.size

        alphaOutgoing.snapTo(1f)
        alphaIncoming.snapTo(0f)
        scaleIncoming.snapTo(0f)
        glowIncoming.snapTo(0f)
    }

    PaddingY(40)
    BannerTitleText(title = "Xtreme 125R exclusive offers", isBikePremium = isBikePremium)
    Box(modifier = Modifier.fillMaxSize()) {
        OfferBannerContent(
            image = bannerList[currentIndex.value],
            alpha = alphaOutgoing.value,
            scale = 1f,
            glow = 0f,
            isOutgoing = true
        )
        OfferBannerContent(
            image = bannerList[nextIndex],
            alpha = alphaIncoming.value,
            scale = scaleIncoming.value,
            glow = glowIncoming.value,
            isOutgoing = false
        )
    }
    PaddingY(24)
    if (bannerList.size > 1) {
        DotsIndicator(
            animationDurationMillis = 5000,
            currentPage = currentIndex.value,
            pageCount = bannerList.size,
            unSelectedDotColor = AppColor.dividerColor,
            modifier = Modifier.fillMaxWidth()
        )
    }
}

@Composable
fun OfferBannerContent(
    image: DrawableResource,
    alpha: Float,
    scale: Float,
    glow: Float = 0f,
    isOutgoing: Boolean,
    modifier: Modifier = Modifier,
) {
    Box(
        modifier =
            modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp)
                //   .height(320.dp)
                .aspectRatio(1.0f)
                .clip(RoundedCornerShape(16.dp))
    ) {
        ImageView(
            imageRes = image,
            modifier =
                Modifier
                    .fillMaxSize()
                    .graphicsLayer(
                        alpha = alpha,
                        scaleX = if (isOutgoing) 1f else scale,
                        scaleY = if (isOutgoing) 1f else scale,
                        shadowElevation = if (isOutgoing) 0f else glow * 30f
                    ),
            contentScale = ContentScale.Crop
        )
        ImageView(
            imageRes = Res.drawable.black_scrim_image,
            modifier = Modifier.height(140.dp).fillMaxSize().align(Alignment.BottomStart),
            contentScale = ContentScale.Crop
        )
        OfferBannerBottomContent(modifier = Modifier.align(Alignment.BottomStart))
    }
}

@Composable
fun OfferBannerBottomContent(modifier: Modifier) {
    Column(modifier = modifier.padding(horizontal = 24.dp, vertical = 26.dp)) {
        TextView(
            text = "₹5000/- FLAT off",
            textStyle = StyleTransHeading16Bold(),
            textColor = AppColor.White,
            textAlign = TextAlign.Start,
            maxLine = 1,
            overflow = TextOverflow.Ellipsis,
            modifier = Modifier.fillMaxWidth()
        )
        TextView(
            text = "Xtreme 125R",
            textStyle = StyleTransTitle12Regular(),
            textColor = AppColor.dividerColor,
            textAlign = TextAlign.Start,
            maxLine = 1,
            overflow = TextOverflow.Ellipsis,
            modifier = Modifier.fillMaxWidth()
        )
        PaddingY(7)
        TextView(
            text = "₹${91425} ",
            textStyle = StyleTransTitle14Bold(),
            textColor = AppColor.dividerColor,
            textAlign = TextAlign.Start,
            maxLine = 1,
            overflow = TextOverflow.Ellipsis,
            endImage = {
                TextView(
                    text = "₹${96425}",
                    textStyle = StyleTransTitle14Bold(),
                    textColor = AppColor.textColorSecondary1,
                    textAlign = TextAlign.Start,
                    maxLine = 1,
                    overflow = TextOverflow.Ellipsis,
                    textDecoration = TextDecoration.LineThrough
                )
            },
            rowModifier = Modifier.fillMaxWidth()
        )
    }
}
