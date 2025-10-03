package com.hmcl.product.productDetail

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.hmcl.product.components.cards.CardView
import com.hmcl.product.components.imageviews.ImageView
import com.hmcl.product.components.paddings.PaddingY
import com.hmcl.product.components.textviews.StyleTStarBody14Medium
import com.hmcl.product.components.textviews.StyleTransHeading16Bold
import com.hmcl.product.components.textviews.StyleTransTitle10Bold
import com.hmcl.product.components.textviews.StyleTransTitle12Bold
import com.hmcl.product.components.textviews.StyleTransTitle12Regular
import com.hmcl.product.components.textviews.StyleTransTitle22Bold
import com.hmcl.product.components.textviews.TextView
import com.hmcl.product.components.extensions.clickDebounce
import com.hmcl.product.app.theme.AppColor
import com.hmcl.product.app.theme.AppColor.gradientOrange1
import com.hmcl.product.app.theme.AppColor.gradientOrange2
import com.hmcl.product.app.theme.AppColor.gradientOrange3
import com.hmcl.product.app.theme.AppColor.progressBarBgColor
import com.hmcl.product.productDetail.banners.DotsIndicator
import kotlinx.coroutines.delay
import productpage.composeapp.generated.resources.Res
import productpage.composeapp.generated.resources.mavrick_story_bg
import productpage.composeapp.generated.resources.share_btn_icon

private const val AUTO_SCROLL_INTERVAL = 5000L
private val CARD_SIZE = 112.dp to 80.dp
val HORIZONTAL_PADDING = 24.dp
private val BOTTOM_PADDING = 40.dp
private val DOTS_TOP_PADDING = 40

@Composable
fun FeatureStory(isBikePremium: Boolean) {
    var selectedCategoryIndex by remember { mutableStateOf(0) }
    var selectedImageIndex by remember { mutableStateOf(0) }
    LaunchedEffect(Unit) {
        while (true) {
            delay(AUTO_SCROLL_INTERVAL)

            val currentCategory =
                if (isBikePremium) ProductDummyData.PremiumFeatureData[selectedCategoryIndex] else ProductDummyData.FeatureData[selectedCategoryIndex]
            val imagesCount = currentCategory.images.size

            if (imagesCount > 0) {
                selectedImageIndex = (selectedImageIndex + 1) % imagesCount
                if (selectedImageIndex == 0) {
                    selectedCategoryIndex =
                        (selectedCategoryIndex + 1) % if (isBikePremium) ProductDummyData.PremiumFeatureData.size else ProductDummyData.FeatureData.size
                }
            }
        }
    }

    Box(modifier = Modifier.fillMaxSize()) {
        val currentImage =
            if (isBikePremium) ProductDummyData.PremiumFeatureData[selectedCategoryIndex].images[selectedImageIndex] else ProductDummyData.FeatureData[selectedCategoryIndex].images[selectedImageIndex]
        ImageView(
            imageRes = currentImage.first,
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop
        )
        FeatureStoryContent(
            isBikePremium = isBikePremium,
            selectedCategoryIndex = selectedCategoryIndex,
            selectedImageIndex = selectedImageIndex,
            featureData = if (isBikePremium) ProductDummyData.PremiumFeatureData else ProductDummyData.FeatureData
        )

        FeaturesStoryCard(
            isBikePremium = isBikePremium,
            data = if (isBikePremium) ProductDummyData.PremiumFeatureData else ProductDummyData.FeatureData,
            selectedIndex = selectedCategoryIndex,
            onCardClick = { index ->
                selectedCategoryIndex = index
                selectedImageIndex = 0
            },
            modifier = Modifier
                .align(Alignment.BottomStart)
                .padding(bottom = BOTTOM_PADDING)
        )
    }
}

@Composable
fun PremiumBikeStory() {
    Box(modifier = Modifier.fillMaxSize()) {
        ImageView(
            imageRes = Res.drawable.mavrick_story_bg,
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop
        )
        PremiumBikeHeading()

        PremiumBikeContent(modifier = Modifier.align(Alignment.BottomStart))
    }
}

@Composable
fun PremiumBikeContent(modifier: Modifier) {
    TextView(
        text =
            "In a world where most people fit in,\n" +
                "there are those who stand out.\n" +
                "\n" +
                "Filled with wonder, ready to wander.\n" +
                "To them every new place feels like a \n" +
                "home, they just haven't been to yet.\n" +
                "\n" +
                "We call them Mavericks.\n" +
                "\n" +
                "A maverick unlike any other,\n" +
                "Needs a machine unlike any other.\n" +
                "\n" +
                "Two beats but one heart.\n" +
                "Two wheels but one journey.\n" +
                "\n" +
                "Together, they're original.\n" +
                "Together, they're unforgettable.",
        textStyle = StyleTStarBody14Medium(),
        textColor = AppColor.dividerColor,
        textAlign = TextAlign.Start,
        modifier = modifier.padding(horizontal = 32.dp, vertical = 80.dp),
        rowModifier = modifier
    )
}

@Composable
fun PremiumBikeHeading() {
    Column(
        modifier =
            Modifier
                .fillMaxSize()
                .padding(horizontal = 32.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        PaddingY(40)
        TextView(
            text = "Story of the Bike",
            textStyle = StyleTransTitle10Bold(),
            textColor = AppColor.White,
            maxLine = 1,
            textAlign = TextAlign.Center,
            modifier = Modifier.fillMaxWidth()
        )
        PaddingY(8)
        Row(
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            TextView(
                text = "Maverick",
                textStyle = StyleTransTitle22Bold(),
                textColor = AppColor.White,
                maxLine = 1
            )
            TextView(
                text = " meets",
                textStyle = StyleTransTitle22Bold(),
                textColor = AppColor.brandPrimary,
                maxLine = 1
            )
        }
        TextView(
            text = "Maverick",
            textStyle = StyleTransTitle22Bold(),
            textColor = AppColor.White,
            maxLine = 1,
            textAlign = TextAlign.Center
        )
    }
}

@Composable
fun FeatureStoryContent(
    isBikePremium: Boolean,
    selectedCategoryIndex: Int,
    selectedImageIndex: Int,
    featureData: List<ProductDummyData.FeatureStoryData>,
) {
    val currentCategory = featureData[selectedCategoryIndex]
    val gradientColors = if (isBikePremium) {
        listOf(
            Color(0xFF171717),
            Color(0x00000000)
        )
    } else {
        listOf(
            progressBarBgColor,
            Color(0x00E2E2E2)
        )
    }
    Column(
        modifier = Modifier
            .background(
                brush = Brush.verticalGradient(
                    colors = gradientColors,
                    endY = Float.POSITIVE_INFINITY
                )
            )
    ) {
        PaddingY(DOTS_TOP_PADDING)
        DotsIndicator(
            animationDurationMillis = AUTO_SCROLL_INTERVAL.toInt(),
            currentPage = selectedImageIndex,
            pageCount = currentCategory.images.size,
            unSelectedDotColor = if (isBikePremium) AppColor.textColorSecondary else AppColor.dividerColor,
            fullWidthIndicator = true,
            modifier = Modifier.padding(horizontal = HORIZONTAL_PADDING)
        )

        PaddingY(33)

        FeaturesText(
            data = currentCategory,
            imageIndex = selectedImageIndex,
            isBikePremium = isBikePremium
        )
        PaddingY(100)
    }
}


@Composable
fun FeaturesStoryCard(
    isBikePremium: Boolean,
    data: List<ProductDummyData.FeatureStoryData>,
    selectedIndex: Int,
    onCardClick: (Int) -> Unit,
    modifier: Modifier = Modifier,
) {
    val listState = rememberLazyListState()

    LaunchedEffect(selectedIndex) {
        listState.animateScrollToItem(selectedIndex)
    }

    LazyRow(
        state = listState,
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        contentPadding = PaddingValues(horizontal = HORIZONTAL_PADDING),
        modifier = modifier
            .fillMaxWidth()
    ) {
        itemsIndexed(data) { index, dataModel ->
            FeaturesStoryCardContent(
                data = dataModel,
                isSelected = index == selectedIndex,
                onClick = { onCardClick(index) },
                isBikePremium = isBikePremium
            )
        }
    }
}

@Composable
fun FeaturesStoryCardContent(
    data: ProductDummyData.FeatureStoryData,
    isSelected: Boolean,
    onClick: () -> Unit,
    isBikePremium: Boolean,
) {
    val textColor =
        if (isSelected) {
            if (isBikePremium) AppColor.dividerColor else AppColor.textColorPrimary
        } else {
            if (isBikePremium) AppColor.dividerColor else AppColor.White
        }

    CardView(
        modifier =
            Modifier
                .height(80.dp)
                .size(CARD_SIZE.first, CARD_SIZE.second)
                .clickDebounce { onClick() },
        cardBgColor =
            if (isSelected) {
                if (isBikePremium) AppColor.Black else AppColor.White
            } else {
                AppColor.shadowColor.copy(0.36f)
            },
        borderStroke =
            if (isBikePremium) {
                if (isSelected) {
                    BorderStroke(
                        width = 0.5.dp,
                        brush =
                            Brush.linearGradient(
                                listOf(gradientOrange3, gradientOrange2, gradientOrange1)
                            )
                    )
                } else {
                    null
                }
            } else {
                null
            }
    ) {
        FeaturesStoryCardData(data, textColor, isSelected, isBikePremium)
    }
}

@Composable
fun FeaturesStoryCardData(
    data: ProductDummyData.FeatureStoryData,
    textColor: Color,
    isSelected: Boolean,
    isBikePremium: Boolean,
) {
    Box(modifier = Modifier.fillMaxSize().padding(12.dp)) {
        TextView(
            text = "0${data.images.size}",
            textStyle = StyleTransTitle12Regular(),
            textColor = textColor,
            maxLine = 1,
            rowModifier = Modifier.align(Alignment.TopStart)
        )

        TextView(
            text = data.title,
            textStyle = StyleTransTitle12Bold(),
            textColor = if (isSelected) {
                if (isBikePremium) AppColor.White else AppColor.textColorPrimary
            } else {
                AppColor.White
            },
            maxLine = 2,
            rowModifier = Modifier.align(Alignment.BottomStart)
        )
    }
}

@Composable
fun FeaturesText(
    data: ProductDummyData.FeatureStoryData,
    imageIndex: Int,
    isBikePremium: Boolean,
) {
    val currentImage = data.images[imageIndex]
    Row(
        modifier =
            Modifier
                .fillMaxWidth()
                .padding(horizontal = HORIZONTAL_PADDING),
        verticalAlignment = Alignment.Top
    ) {
        Column(modifier = Modifier.weight(1f)) {
            TextView(
                text = currentImage.second,
                textStyle = StyleTransHeading16Bold(),
                textColor = if (isBikePremium) AppColor.White else AppColor.textColorPrimary,
                maxLine = 1,
                overflow = TextOverflow.Ellipsis
            )
            PaddingY(8)
            TextView(
                text = currentImage.third,
                textStyle = StyleTStarBody14Medium(),
                textColor = if (isBikePremium) AppColor.White else AppColor.textColorPrimary,
                maxLine = 3,
                overflow = TextOverflow.Ellipsis
            )
        }

        ImageView(
            imageRes = Res.drawable.share_btn_icon,
            modifier = Modifier,
            contentScale = ContentScale.Crop
        )
    }
}

@Composable
fun rememberTextHeight(
    style: TextStyle,
    maxLines: Int,
): Dp {
    val density = LocalDensity.current
    return remember(style, maxLines, density) {
        with(density) {
            (style.lineHeight.toPx() * maxLines).toDp()
        }
    }
}
