package com.hmcl.product.productDetail.banners

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.EaseInOut
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.awaitDragOrCancellation
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.TransformOrigin
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.PointerInputChange
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.input.pointer.positionChange
import androidx.compose.ui.input.pointer.util.VelocityTracker
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.zIndex
import com.hmcl.product.productDetail.ProductDummyData
import com.hmcl.product.components.cards.CardView
import com.hmcl.product.components.imageviews.ImageView
import com.hmcl.product.components.paddings.PaddingY
import com.hmcl.product.components.textviews.SpaceBetweenTextView
import com.hmcl.product.components.textviews.StyleTStarBody14Medium
import com.hmcl.product.components.textviews.StyleTransHeading16Bold
import com.hmcl.product.components.textviews.StyleTransTitle12Bold
import com.hmcl.product.components.textviews.StyleTransTitle14Medium
import com.hmcl.product.components.textviews.TextView
import com.hmcl.product.components.extensions.clickDebounce
import com.hmcl.product.app.theme.AppColor
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import productpage.composeapp.generated.resources.Res
import productpage.composeapp.generated.resources.blog_banner_image
import productpage.composeapp.generated.resources.forward_arrow_icon
import productpage.composeapp.generated.resources.profile_banner_image
import kotlin.math.abs
import kotlin.math.roundToInt

@Composable
fun BlogBanner(isBikePremium: Boolean) {
    PaddingY(40)
    BannerTitleText(title = "Blogs", isBikePremium = isBikePremium)
    BlogBannerAnimation(ProductDummyData.blogBannerData, isBikePremium)
}

@Composable
fun BlogCard(
    modifier: Modifier,
    isBikePremium: Boolean,
) {
    CardView(
        cardBgColor = if (isBikePremium) AppColor.jetBlack else AppColor.White,
        elevation = 3,
        modifier =
            modifier
                .width(280.dp)
                .clip(RoundedCornerShape(16.dp))
                .shadow(12.dp, RoundedCornerShape(16.dp))
    ) {
        BlogImage()
        BlogCardContent(isBikePremium)
    }
}

@Composable
fun BlogImage() {
    ImageView(
        imageRes = Res.drawable.blog_banner_image,
        contentScale = ContentScale.Crop,
        modifier = Modifier.fillMaxSize()
    )
}

@Composable
fun BlogCardContent(isBikePremium: Boolean) {
    PaddingY(16)
    BlogDescription("Category", isBikePremium)
    PaddingY(4)
    BlogTitle(isBikePremium)
    PaddingY(4)
    BlogDescription("Blog description - 2 liner blog description will appear here", isBikePremium)
    PaddingY(14)
    ReadMoreCTAButton(isBikePremium)
    PaddingY(19)
}

@Composable
fun ReadMoreCTAButton(isBikePremium: Boolean) {
    Row(
        modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp),
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically
    ) {
        TextView(
            text = "Read more",
            textStyle = StyleTransTitle12Bold(),
            textColor = if (isBikePremium) AppColor.White else AppColor.textColorPrimary,
            textAlign = TextAlign.Start,
            modifier = Modifier.padding(end = 20.dp)
        )
        TextView(
            startImage = {
                ImageView(
                    imageRes = Res.drawable.profile_banner_image,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.padding(end = 6.dp)
                )
            },
            text = "by Pratheek Kunder",
            textStyle = StyleTStarBody14Medium(),
            textColor = if (isBikePremium) AppColor.dividerColor else AppColor.textColorSecondary,
            maxLine = 1,
            textAlign = TextAlign.Start,
            overflow = TextOverflow.Ellipsis,
            rowModifier = Modifier.weight(1f),
            horizontalArrangement = Arrangement.End
        )
    }
}

@Composable
fun BlogTitle(isBikePremium: Boolean) {
    TextView(
        text = "Blog title - 2 liner blog title will appear here",
        textStyle = StyleTransHeading16Bold(),
        textColor = if (isBikePremium) AppColor.White else AppColor.textColorPrimary,
        maxLine = 2,
        overflow = TextOverflow.Ellipsis,
        textAlign = TextAlign.Start,
        modifier = Modifier.padding(horizontal = 16.dp)
    )
}

@Composable
fun BlogDescription(
    text: String,
    isBikePremium: Boolean,
) {
    TextView(
        text = text,
        textStyle = StyleTStarBody14Medium(),
        textColor = if (isBikePremium) AppColor.dividerColor else AppColor.textColorSecondary,
        maxLine = 2,
        textAlign = TextAlign.Start,
        overflow = TextOverflow.Ellipsis,
        modifier = Modifier.padding(horizontal = 16.dp, vertical = 4.dp)
    )
}

@Composable
fun BlogBannerAnimation(
    blogBannerData: List<String>,
    isBikePremium: Boolean,
) {
    if (blogBannerData.isEmpty()) {
        return
    }
    var isDrag by remember { mutableStateOf(false) }

    var currentIndex by remember { mutableStateOf(0) }
    val pagerState = remember { Animatable((-1).toFloat()) }

    val fadeAlpha = remember { Animatable(1f) }
    val scope = rememberCoroutineScope()
    val itemCount = blogBannerData.size

    suspend fun snapToNearest(targetOrg: Int? = null) {
        val target = targetOrg ?: pagerState.value.roundToInt().coerceIn(0, itemCount - 1)
        pagerState.snapTo(
            target.toFloat()
        )
        fadeAlpha.snapTo(1f)
        isDrag = true
        currentIndex = target
    }

    LaunchedEffect(currentIndex) {
        while (true) {
            if (!isDrag) {
                launch {
                    if (currentIndex > 0) {
                        fadeAlpha.animateTo(0f, animationSpec = tween(1500))
                    }
                }
                launch {
                    if (currentIndex == 0) {
                        pagerState.snapTo(0f)
                    } else {
                        pagerState.animateTo(
                            targetValue = currentIndex.toFloat(),
                            animationSpec = tween(durationMillis = 1000, easing = EaseInOut)
                        )
                    }
                }
                if (currentIndex > 0) {
                    delay(700)
                    fadeAlpha.animateTo(1f, tween(1000))
                }
            }

            delay(5000)
            isDrag = false

            currentIndex = (currentIndex + 1) % blogBannerData.size
        }
    }

    Box(
        modifier =
            Modifier
                .fillMaxWidth()
                .background(color = if (isBikePremium) AppColor.Black else AppColor.WindowBgLight)
                .clip(RoundedCornerShape(16.dp))
                .pointerInput(Unit) {
                    val velocityTracker = VelocityTracker()
                    awaitPointerEventScope {
                        while (true) {
                            val down = awaitPointerEvent().changes.firstOrNull() ?: continue
                            var dragDirection: DragDirection? = null

                            val drag = awaitDragOrCancellation(down.id) ?: continue
                            var pointer: PointerInputChange? = drag
                            var totalDragAmountX = 0f

                            while (pointer != null && pointer.pressed) {
                                val event = awaitPointerEvent()
                                val change = event.changes.first()
                                val dragAmount = change.positionChange()

                                velocityTracker.addPosition(change.uptimeMillis, change.position)

                                if (dragDirection == null) {
                                    dragDirection =
                                        if (abs(dragAmount.x) > abs(dragAmount.y)) {
                                            DragDirection.HORIZONTAL
                                        } else {
                                            DragDirection.VERTICAL
                                        }
                                }

                                if (dragDirection == DragDirection.HORIZONTAL) {
                                    change.consume()
                                    totalDragAmountX += dragAmount.x

                                    val newOffset =
                                        (pagerState.value - dragAmount.x / 500f).coerceIn(
                                            0f,
                                            (itemCount - 1).toFloat()
                                        )
                                    scope.launch {
                                        pagerState.snapTo(newOffset)
                                    }
                                } else {
                                    break
                                }

                                pointer = event.changes.firstOrNull()
                            }

                            val velocity = velocityTracker.calculateVelocity()
                            val xVelocity = velocity.x

                            if (dragDirection == DragDirection.HORIZONTAL) {
                                val targetPage =
                                    when {
                                        (xVelocity < -200f || totalDragAmountX < -50f) -> {
                                            if (pagerState.value.roundToInt() == itemCount - 1) {
                                                0f
                                            } else {
                                                (pagerState.value + 1).coerceAtMost(itemCount - 1f)
                                            }
                                        }

                                        (xVelocity > 200f || totalDragAmountX > 50f) -> {
                                            (pagerState.value - 0).coerceAtLeast(0f)
                                        }

                                        else -> pagerState.value.roundToInt().toFloat()
                                    }

                                scope.launch {
                                    snapToNearest(targetPage.toInt())
                                }
                            } else {
                                scope.launch { snapToNearest() }
                            }
                        }
                    }
                }.clickDebounce {}
    ) {
        blogBannerData.take(5).forEachIndexed { index, item ->
            val offset = (index - pagerState.value).coerceIn(0f, 1f)
            val isForeground = abs(offset) < 0.1f

            val scale = if (isForeground) 1f else 0.85f + 0.2f * (1f - abs(offset))
            val translationX = offset * 100f
            val zIndex = if (isForeground) 1f else -index.toFloat()
            val alpha = if (isForeground) fadeAlpha.value else 0.3f

            val paddingModifier =
                Modifier.padding(
                    end = if (isForeground) 72.dp else 60.dp,
                    start = if (isForeground) 24.dp else 24.dp
                )
            BlogCard(
                modifier =
                    paddingModifier
                        .graphicsLayer(
                            scaleX = scale,
                            scaleY = if (isForeground) 1f else scale,
                            translationX = translationX,
                            alpha = alpha,
                            transformOrigin =
                                if (isForeground) {
                                    TransformOrigin(0f, 0.5f)
                                } else {
                                    TransformOrigin(1f, 0.5f)
                                },
                            clip = true
                        ).fillMaxWidth(1f)
                        .zIndex(zIndex),
                isBikePremium = isBikePremium
            )

            if (currentIndex == blogBannerData.size - 1 && index == 0) {
                BlogCard(
                    modifier =
                        paddingModifier
                            .graphicsLayer(
                                scaleX = 0.85f,
                                scaleY = 0.85f,
                                translationX = 0f,
                                alpha = 0.3f,
                                clip = true,
                                transformOrigin = TransformOrigin(1f, 0.5f)
                            )
                            .fillMaxWidth(1f)
                            .zIndex(0f),
                    isBikePremium = isBikePremium
                )
            }
        }
    }
    SpaceBetweenTextView(
        startContent = {
            if (blogBannerData.size > 1) {
                DotsIndicator(
                    animationDurationMillis = 5000,
                    currentPage = currentIndex,
                    pageCount = blogBannerData.size,
                    boxAlignment = Alignment.TopStart,
                    selectedDotColor = AppColor.brandPrimary,
                    unSelectedDotColor = if (isBikePremium) AppColor.textColorSecondary else AppColor.dividerColor
                )
            }
        },
        endContent = {
            TextView(
                "View all ",
                textStyle = StyleTransTitle14Medium(),
                textColor = if (isBikePremium) AppColor.White else AppColor.brandPrimary,
                endImage = {
                    ImageView(
                        imageRes = Res.drawable.forward_arrow_icon,
                        modifier = Modifier.padding(start = 4.dp),
                        contentScale = ContentScale.Crop,
                        tintColor = if (isBikePremium) AppColor.White else AppColor.brandPrimary
                    )
                }
            )
        },
        modifier =
            Modifier
                .background(if (!isBikePremium) AppColor.WindowBgLight else AppColor.Black)
                .padding(horizontal = 24.dp, vertical = 24.dp)
    )
}

enum class DragDirection {
    HORIZONTAL,
    VERTICAL,
}
