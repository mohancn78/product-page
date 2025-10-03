package com.hmcl.product.productDetail

import androidx.compose.animation.core.LinearOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.PageSize
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import com.hmcl.product.components.imageviews.ImageView
import com.hmcl.product.components.paddings.PaddingY
import com.hmcl.product.components.textviews.StyleTransHeading16Bold
import com.hmcl.product.components.textviews.StyleTransTitle14Regular
import com.hmcl.product.components.textviews.TextView
import com.hmcl.product.app.theme.AppColor
import com.hmcl.product.productDetail.banners.DotsIndicator
import kotlinx.coroutines.delay
import kotlinx.coroutines.isActive
import productpage.composeapp.generated.resources.Res
import productpage.composeapp.generated.resources.gallery_image
import kotlin.math.absoluteValue

@Composable
fun PremiumBikeGallery(modifier: Modifier) {
    PaddingY(56)
    PremiumBikeGalleryTitle(modifier)
    PaddingY(28)
    GalleryFramePager()
}

@Composable
fun PremiumBikeGalleryTitle(modifier: Modifier) {
    TextView(
        text = "Explore the",
        textStyle = StyleTransTitle14Regular(),
        textColor = AppColor.dividerColor,
        maxLine = 1,
        rowModifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.Center
    )
    PaddingY(5)
    TextView(
        text = "Mavrick Gallery",
        textStyle = StyleTransHeading16Bold(),
        textColor = AppColor.White,
        maxLine = 1,
        rowModifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.Center
    )
}

@Composable
fun GalleryFramePager() {
    val images = listOf(
        Res.drawable.gallery_image,
        Res.drawable.gallery_image,
        Res.drawable.gallery_image
    )
    val pagerState = rememberPagerState(pageCount = { images.size })

    LaunchedEffect(pagerState) {
        while (isActive) {
            delay(5000)
            val nextPage = (pagerState.currentPage + 1) % pagerState.pageCount
            pagerState.animateScrollToPage(
                page = nextPage,
                animationSpec = tween(
                    durationMillis = 600,
                    easing = LinearOutSlowInEasing
                )
            )
        }
    }

    BoxWithConstraints {
        HorizontalPager(
            state = pagerState,
            pageSize = PageSize.Fixed(248.dp),
            pageSpacing = 0.dp,
            contentPadding = PaddingValues(0.dp),
            verticalAlignment = Alignment.CenterVertically
        ) { page ->
            val pageOffset =
                ((pagerState.currentPage - page) + pagerState.currentPageOffsetFraction)
                    .absoluteValue

            val scale = 1f
            val elevation = (8 - 6 * pageOffset.coerceIn(0f, 1f)).dp
            val alpha = 1f

            Box(
                modifier = Modifier
                    .graphicsLayer {
                        scaleX = scale
                        scaleY = scale
                        this.alpha = alpha
                    }
                    .shadow(elevation, RoundedCornerShape(20.dp))
                    .clip(RoundedCornerShape(20.dp))
            ) {
                ImageView(
                    imageRes = images[page],
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Crop
                )
            }
        }
    }

    if (pagerState.pageCount > 1) {
        PaddingY(24)
        DotsIndicator(
            animationDurationMillis = 5000,
            currentPage = pagerState.currentPage,
            pageCount = pagerState.pageCount,
            unSelectedDotColor = AppColor.dividerColor,
            modifier = Modifier.fillMaxWidth()
        )
    }
}
