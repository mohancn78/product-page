package com.hmcl.product.productDetail

import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.VerticalDivider
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.hmcl.product.components.cards.CardViewWithBorder
import com.hmcl.product.components.imageviews.ImageView
import com.hmcl.product.components.paddings.PaddingY
import com.hmcl.product.components.textviews.StyleTStarBody12Medium
import com.hmcl.product.components.textviews.StyleTStarBody14Medium
import com.hmcl.product.components.textviews.StyleTStarBody16Medium
import com.hmcl.product.components.textviews.StyleTransHeading16Bold
import com.hmcl.product.components.textviews.StyleTransTitle22Bold
import com.hmcl.product.components.textviews.TextView
import com.hmcl.product.components.extensions.commonShadow
import com.hmcl.product.app.theme.AppColor
import com.hmcl.product.components.animation.AnimatedComponent
import com.hmcl.product.components.animation.Direction
import com.hmcl.product.shared.getPlatformType
import com.hmcl.product.util.Constants
import productpage.composeapp.generated.resources.Res
import productpage.composeapp.generated.resources.bike_name_logo
import productpage.composeapp.generated.resources.location_edit_icon
import productpage.composeapp.generated.resources.maverick_bike_name_icon
import productpage.composeapp.generated.resources.mavrickBike
import productpage.composeapp.generated.resources.side_arrow_animation

val premiumBikeColorVertical = listOf(
    Color(0xFF000000).copy(alpha = 0.45f),
    Color(0xFF1A1A1A).copy(alpha = 0.85f),
    Color(0xFF1A1A1A).copy(alpha = 0.85f)
)
val bikeDetailCardBg = Brush.verticalGradient(
    colors = premiumBikeColorVertical,
    startY = 0f,
    endY = Float.POSITIVE_INFINITY
)

@Composable
fun BikeDetail(
    modifier: Modifier = Modifier,
    isBikePremium: MutableState<Boolean>,
) {
    val bgColor =
        if (isBikePremium.value) {
            AppColor.jetGrey.copy(0.3f)
        } else {
            AppColor.White
        }

    val elevation = if (getPlatformType().equals(Constants.IOS, ignoreCase = true)) 0 else 2

    val baseModifier =
        modifier
            .padding(horizontal = 24.dp)
            .then(
                if (getPlatformType().equals(Constants.IOS, ignoreCase = true)) {
                    Modifier.commonShadow(
                        if (isBikePremium.value) 0 else 16,
                        elevation = if (isBikePremium.value) 0 else 4
                    )
                } else {
                    Modifier
                }
            )
    AnimatedComponent(Direction.BOTTOM_TO_TOP) { offset ->
        CardViewWithBorder(
            modifier = baseModifier.then(Direction.BOTTOM_TO_TOP.modifier(offset)),
            backgroundColor = bgColor,
            borderColor = AppColor.dividerColor,
            fullSize = false,
            elevation = elevation,
            borderGradient = if (isBikePremium.value) bikeDetailCardBg else null
        ) {
            BikeDetailContent(isBikePremium)
        }
    }
}

@Composable
fun BikeDetailContent(isBikePremium: MutableState<Boolean>) {
    val bgColor =
        if (isBikePremium.value) {
            Brush.verticalGradient(
                colors = premiumBikeColorVertical,
                startY = 0f,
                endY = Float.POSITIVE_INFINITY
            )
        } else {
            Brush.verticalGradient(
                listOf(
                    Color(0xFFFFDACE).copy(0f),
                    Color(0x00FFD9CD),
                    AppColor.White
                )
            )
        }
    Column(
        modifier =
            Modifier
                .fillMaxWidth()
                .background(brush = bgColor)
                .padding(horizontal = 24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        if (isBikePremium.value) {
            PaddingY(24)
            val infiniteTransition = rememberInfiniteTransition(label = "arrow_animation_transition")
            val animatedOffsetY by infiniteTransition.animateFloat(
                initialValue = 0f,
                targetValue = 10f, // Moves 10dp down
                animationSpec = infiniteRepeatable(
                    animation = tween(durationMillis = 800), // Duration for one way (e.g., down)
                    repeatMode = RepeatMode.Reverse // Reverses to move up
                ),
                label = "arrow_offset_y"
            )
            ImageView(
                imageRes = Res.drawable.side_arrow_animation,
                modifier = Modifier.offset(y = animatedOffsetY.dp),
                contentScale = ContentScale.Crop
            )
        }
        PaddingY(24)
        ImageView(
            imageRes = if (isBikePremium.value) Res.drawable.maverick_bike_name_icon else Res.drawable.bike_name_logo,
            modifier = Modifier.width(250.dp).height(70.dp)
        )
        PaddingY(36)
        if (isBikePremium.value) {
            PremiumBikeDetail()
            HorizontalDivider(
                color = AppColor.textColorSecondary,
                thickness = 0.5.dp,
                modifier = Modifier.fillMaxWidth().padding(top = 24.dp)
            )
        } else {
            BikeEngineDetail()
        }
        PaddingY(if (isBikePremium.value) 28 else 24)
        BikePriceLocation(ProductDummyData.BikeDetails(), isBikePremium.value)
        PaddingY(20)
        BookAndEnquireButton(isBikePremium, modifier = Modifier.padding(horizontal = 10.dp))
        PaddingY(32)
    }
}

@Composable
fun PremiumBikeDetail(modifier: Modifier = Modifier) {
    val bikeData =
        listOf(
            Pair("440 CC", "Oil cooled “TORQX’\nengine"),
            Pair("36 Nm", "@ 4000 RPM"),
            Pair("06", "Speed transmission"),
            Pair("35", "Connected features")
        )
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.weight(1f)
        ) {
            bikeData.forEachIndexed { index, data ->
                if (index != 0) {
                    PaddingY(16)
                }
                PremiumBikeDetailContent(data)
                if (index != bikeData.lastIndex) {
                    PaddingY(16)
                    HorizontalDivider(
                        color = AppColor.textColorSecondary,
                        thickness = 0.5.dp,
                        modifier = Modifier
                    )
                }
            }
        }
        Spacer(Modifier.width(16.dp))
        ImageView(
            imageRes = Res.drawable.mavrickBike,
            modifier = modifier.height(290.dp),
            contentScale = ContentScale.Crop
        )
    }
}

@Composable
fun PremiumBikeDetailContent(data: Pair<String, String>) {
    TextView(
        text = data.first,
        textStyle = StyleTransHeading16Bold(),
        textColor = AppColor.White,
        textAlign = TextAlign.Start
    )
    PaddingY(4)
    TextView(
        text = data.second,
        textStyle = StyleTStarBody12Medium(),
        textColor = AppColor.dividerColor,
        textAlign = TextAlign.Start,
        maxLine = 2
    )
}

@Composable
fun BikeEngineDetail() {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically
    ) {
        ProductDummyData.bikePowerDetail.forEachIndexed { index, bikeDetail ->
            BikePowerDetail(bikeDetail = bikeDetail, modifier = Modifier.weight(1f))
            if (index != ProductDummyData.bikePowerDetail.lastIndex) {
                VerticalDivider(
                    Modifier.height(77.dp).padding(horizontal = 4.dp),
                    thickness = 0.5.dp,
                    AppColor.dividerColor
                )
            }
        }
    }
}

@Composable
fun BikePowerDetail(
    bikeDetail: Pair<String, String>,
    modifier: Modifier,
) {
    Column(
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier
    ) {
        TextView(
            text = bikeDetail.first,
            textStyle = StyleTransHeading16Bold(),
            maxLine = 1,
            textColor = AppColor.textColorPrimary,
            textAlign = TextAlign.Center
        )
        PaddingY(8)
        TextView(
            text = bikeDetail.second,
            textStyle = StyleTStarBody14Medium(),
            maxLine = 2,
            textColor = AppColor.textColorSecondary,
            textAlign = TextAlign.Center
        )
    }
}

@Composable
fun BikePriceLocation(
    bikeDetail: ProductDummyData.BikeDetails,
    isBikePremium: Boolean,
    isVariantSelection: Boolean = false,
    textColor: Color = AppColor.textColorSecondary1,
    locationTextColor: Color = AppColor.textColorPrimary
) {
    val text = if (isBikePremium) "Price starts at" else "Ex-showroom price"
    if (bikeDetail.showShowRoomPrice) {
        TextView(
            text = text,
            textStyle = if (isBikePremium) StyleTStarBody14Medium() else StyleTStarBody16Medium(),
            textColor = if (isBikePremium) AppColor.dividerColor else AppColor.textColorPrimary,
            textAlign = TextAlign.Center
        )
    }
    PaddingY(4)
    TextView(
        text = "₹${bikeDetail.price}*",
        textStyle = StyleTransTitle22Bold(),
        textColor = if (isBikePremium) AppColor.White else AppColor.textColorPrimary,
        textAlign = TextAlign.Center
    )
    if (isVariantSelection) {
        PaddingY(12)
        TextView(
            text = bikeDetail.location,
            textStyle = StyleTStarBody14Medium(),
            textColor = if (isBikePremium) AppColor.dividerColor else locationTextColor,
            textAlign = TextAlign.Center,
            endImage = {
                ImageView(
                    imageRes = Res.drawable.location_edit_icon,
                    modifier = Modifier.padding(start = 8.dp)
                )
            },
            rowModifier = Modifier.padding(vertical = 4.dp)
        )
        PaddingY(4)
        TextView(
            text = bikeDetail.terms,
            textStyle = StyleTStarBody12Medium(),
            textColor = if (isBikePremium) AppColor.textColorSecondary1 else textColor,
            textAlign = TextAlign.Center
        )
    }
}
