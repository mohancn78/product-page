package com.hmcl.product.productDetail

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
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
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.util.lerp
import com.hmcl.product.components.imageviews.ImageView
import com.hmcl.product.components.paddings.PaddingY
import com.hmcl.product.components.textviews.StyleTStarBody14Medium
import com.hmcl.product.components.textviews.StyleTStarBody16Medium
import com.hmcl.product.components.textviews.StyleTransHeading16Bold
import com.hmcl.product.components.textviews.StyleTransTitle14Regular
import com.hmcl.product.components.textviews.StyleTransTitle22Bold
import com.hmcl.product.components.textviews.TextView
import com.hmcl.product.app.theme.AppColor
import com.hmcl.product.productDetail.banners.DotsIndicator
import kotlinx.coroutines.delay
import kotlinx.coroutines.isActive
import org.jetbrains.compose.resources.painterResource
import productpage.composeapp.generated.resources.Res
import productpage.composeapp.generated.resources.animation_forward_icon
import productpage.composeapp.generated.resources.bike_engine_image
import kotlin.math.absoluteValue

@Composable
fun PerformanceDetail(
    modifier: Modifier,
    isBikePremium: Boolean,
) {
    PaddingY(if (isBikePremium) 16 else 32)
    if (isBikePremium) {
        PremiumDetail(modifier = modifier)
    } else {
        PerformanceHeading()
        PaddingY(24)
        FeatureCard(modifier = modifier)
    }
}

@Composable
fun PerformanceHeading() {
    TextView(
        text = "Challenging the boundaries of",
        textStyle = StyleTransTitle14Regular(),
        textColor = AppColor.textColorPrimary,
        textAlign = TextAlign.Center,
        maxLine = 1,
        modifier = Modifier.fillMaxWidth()
    )
    PaddingY(4)
    TextView(
        text = "Performance",
        textStyle = StyleTransHeading16Bold(),
        textColor = AppColor.textColorPrimary,
        textAlign = TextAlign.Center,
        maxLine = 1,
        modifier = Modifier.fillMaxWidth()
    )
}

@Composable
fun FeatureCard(modifier: Modifier) {
    val pagerState = rememberPagerState(pageCount = { 5 })
    LaunchedEffect(pagerState) {
        while (isActive) {
            delay(5000)
            pagerState.animateScrollToPage(
                page = (pagerState.currentPage + 1) % (pagerState.pageCount),
                animationSpec = tween(durationMillis = 600, easing = FastOutSlowInEasing)
            )
        }
    }
    BoxWithConstraints {
        val cardWidth = 246.dp
        val screenWidth1 = maxWidth
        val edgePadding = (screenWidth1 - cardWidth) / 2
        HorizontalPager(
            verticalAlignment = Alignment.CenterVertically,
            contentPadding =
                PaddingValues(
                    start = edgePadding,
                    end = edgePadding
                ),
            pageSpacing = 5.dp,
            state = pagerState,
            pageSize = PageSize.Fixed(246.dp)
        ) { page ->
            val pageOffset =
                ((pagerState.currentPage - page) + pagerState.currentPageOffsetFraction).absoluteValue

            val scale = lerp(0.92f, 1f, 1f - pageOffset.coerceIn(0f, 1f))
            val alpha = lerp(0.5f, 1f, 1f - pageOffset.coerceIn(0f, 1f))

            Box(
                modifier =
                    Modifier
                        .width(246.dp)
                        .height(360.dp)
                        .graphicsLayer {
                            this.scaleX = scale
                            this.scaleY = scale
                            this.alpha = alpha
                        }.clip(RoundedCornerShape(27.dp))
                        .background(Color.Black)
                        .shadow(12.dp, RoundedCornerShape(27.dp))
            ) {
                Image(
                    painter = painterResource(Res.drawable.bike_engine_image),
                    contentDescription = null,
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Crop
                )

                Box(
                    modifier =
                        Modifier
                            .align(Alignment.BottomStart)
                            .fillMaxWidth()
                            .background(
                                Brush.verticalGradient(
                                    colors = listOf(
                                        Color.Transparent,
                                        Color.Black.copy(alpha = 0.7f)
                                    )
                                )
                            )
                ) {
                    FeatureCardDetailText(
                        modifier = Modifier.align(Alignment.BottomStart)
                    )
                }
            }
        }
    }
    PaddingY(16)
    if (pagerState.pageCount > 1) {
        DotsIndicator(
            animationDurationMillis = 5000,
            currentPage = pagerState.currentPage,
            pageCount = pagerState.pageCount,
            unSelectedDotColor = AppColor.dividerColor,
            modifier = modifier.fillMaxWidth()
        )
        PaddingY(48)
    }
}

@Composable
fun FeatureCardDetailText(modifier: Modifier = Modifier) {
    Column(modifier = modifier.padding(horizontal = 16.dp, vertical = 24.dp)) {
        TextView(
            text = "0-60 in 5.9 Sec Best in segment",
            textStyle = StyleTransHeading16Bold(),
            textColor = AppColor.White,
            maxLine = 2,
            overflow = TextOverflow.Ellipsis,
            textAlign = TextAlign.Start
        )
        PaddingY(6)
        Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
            TextView(
                text = "Goes from 0 to 60 in just 5.9 seconds, fastest in the seconds, fastest in the",
                textStyle = StyleTStarBody14Medium(),
                textColor = AppColor.progressBarBgColor,
                maxLine = 2,
                overflow = TextOverflow.Ellipsis,
                textAlign = TextAlign.Start,
                rowModifier = Modifier.weight(1f)
            )
            // todo need to add lottie or gif file
            ImageView(
                modifier =
                    Modifier
                        .padding(start = 8.dp),
                imageRes = Res.drawable.animation_forward_icon,
                tintColor = AppColor.White,
                contentScale = ContentScale.Crop
            )
        }
    }
}

@Composable
fun PremiumDetail(modifier: Modifier) {
    ProductDummyData.maverickBikeDetail.forEachIndexed { index, detail ->
        val isEndAligned = index == 1
        val boxContentAlignment = if (isEndAligned) Alignment.TopEnd else Alignment.TopStart
        val columnModifierAlignment = if (isEndAligned) Alignment.TopEnd else Alignment.TopStart
        val columnItemsHorizontalAlignment = if (isEndAligned) Alignment.End else Alignment.Start
        val currentTextAlignment = if (isEndAligned) TextAlign.End else TextAlign.Start
        val rowItemsArrangement = if (isEndAligned) Arrangement.End else Arrangement.Start

        Box(
            modifier = modifier,
            contentAlignment = boxContentAlignment
        ) {
            ImageView(
                imageRes = detail.image,
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop
            )
            Column(
                horizontalAlignment = columnItemsHorizontalAlignment,
                modifier = Modifier
                    .align(columnModifierAlignment)
                    .padding(horizontal = 32.dp)
            ) {
                PaddingY(40)
                MultipleColorText(
                    detail = detail,
                    itemTextAlign = currentTextAlignment,
                    itemHorizontalArrangement = rowItemsArrangement
                )
                PaddingY(8)
                TextView(
                    text = detail.discription,
                    textStyle = StyleTStarBody16Medium(),
                    textColor = AppColor.dividerColor,
                    textAlign = currentTextAlignment,
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }
    }
}

@Composable
fun MultipleColorText(
    detail: ProductDummyData.MaverickBikeDetail,
    coloredText: String = "x",
    itemTextAlign: TextAlign = TextAlign.Start,
    itemHorizontalArrangement: Arrangement.Horizontal = Arrangement.Start,
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = itemHorizontalArrangement,
        modifier = Modifier.fillMaxWidth()
    ) {
        TextView(
            text = detail.title,
            textStyle = StyleTransTitle22Bold(),
            textColor = AppColor.White,
            textAlign = itemTextAlign,
            maxLine = 2
        )
        TextView(
            text = " $coloredText ",
            textStyle = StyleTransTitle22Bold(),
            textColor = AppColor.brandPrimary,
            textAlign = itemTextAlign,
            maxLine = 2
        )
        TextView(
            text = detail.number,
            textStyle = StyleTransTitle22Bold(),
            textColor = AppColor.White,
            textAlign = itemTextAlign,
            maxLine = 2
        )
    }
}
