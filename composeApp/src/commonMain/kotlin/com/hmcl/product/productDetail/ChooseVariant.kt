package com.hmcl.product.productDetail

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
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
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.hmcl.product.components.cards.CardViewGoldenBorder
import com.hmcl.product.components.imageviews.ImageView
import com.hmcl.product.components.paddings.PaddingX
import com.hmcl.product.components.paddings.PaddingY
import com.hmcl.product.components.textviews.StyleTStarBody12Medium
import com.hmcl.product.components.textviews.StyleTransHeading16Bold
import com.hmcl.product.components.textviews.StyleTransTitle14Bold
import com.hmcl.product.components.textviews.StyleTransTitle14Medium
import com.hmcl.product.components.textviews.StyledTextSpanComponent
import com.hmcl.product.components.textviews.TextView
import com.hmcl.product.components.extensions.clickDebounce
import com.hmcl.product.components.extensions.commonShadow
import com.hmcl.product.app.theme.AppColor
import com.hmcl.product.app.theme.AppColor.gradientOrange1
import com.hmcl.product.app.theme.AppColor.gradientOrange2
import com.hmcl.product.app.theme.AppColor.gradientOrange3
import com.hmcl.product.app.theme.AppColor.textColorPrimary
import com.hmcl.product.app.theme.AppColor.textColorSecondary
import com.hmcl.product.app.theme.AppColor.textColorSecondary1
import com.hmcl.product.app.theme.TStarProBold
import com.hmcl.product.app.theme.TStarProMedium
import com.hmcl.product.shared.getPlatformType
import com.hmcl.product.util.Constants
import com.hmcl.product.components.buttons.RoundedButton
import productpage.composeapp.generated.resources.Res
import productpage.composeapp.generated.resources.bike_360_degree
import productpage.composeapp.generated.resources.left_cta_button
import productpage.composeapp.generated.resources.maverick_bike_360_degree
import productpage.composeapp.generated.resources.premium_left_cta_button
import productpage.composeapp.generated.resources.premium_right_cta_button
import productpage.composeapp.generated.resources.right_cta_button
import productpage.composeapp.generated.resources.varient_bg

@Composable
fun ChooseYourVariant(isBikePremium: Boolean) {
    var selectedIndex by remember { mutableStateOf(0) }
    val brush =
        if (isBikePremium) {
            Brush.verticalGradient(
                colors = AppColor.transparentGradient
            )
        } else {
            Brush.verticalGradient(
                colors = AppColor.requestRaisedGradient
            )
        }
    Box(
        contentAlignment = Alignment.TopStart
    ) {
        if (isBikePremium) {
            ImageView(
                imageRes = Res.drawable.varient_bg,
                modifier = Modifier.fillMaxWidth(),
                contentScale = ContentScale.Crop
            )
        }
        Column(
            modifier =
                Modifier
                    .background(brush = brush)
                    .padding(horizontal = 24.dp)
        ) {
            PaddingY(40)
            ChooseYourVariantHeading(isBikePremium)
            PaddingY(24)
            Image360View(isBikePremium)
            PaddingY(24)
            VariantSelection(isBikePremium)
            PaddingY(24)

            SelectableCircleRow(
                selectedIndex = selectedIndex,
                onSelectionChanged = { index -> selectedIndex = index },
                isBikePremium
            )
            PriceDetails(isBikePremium)
            PaddingY(24)
            ConfigureBike(isBikePremium)
        }
    }
}

@Composable
fun ConfigureBike(isBikePremium: Boolean) {
    val content: @Composable () -> Unit = {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.fillMaxWidth()
        ) {
            if (!isBikePremium) {
                PaddingY(24)
                ConfigureBikeText(isBikePremium = isBikePremium)
                PaddingY(12)
            }
            ConfigureCTAButton(isBikePremium)
            if (!isBikePremium) {
                PaddingY(32)
            }
        }
    }
    val elevation = if (getPlatformType().equals(Constants.IOS, ignoreCase = true)) 0 else 3
    val baseModifier =
        Modifier
            .then(
                if (getPlatformType().equals(Constants.IOS, ignoreCase = true)) {
                    Modifier.commonShadow(16, elevation = 4)
                } else {
                    Modifier
                }
            )

    if (isBikePremium) {
        content()
    } else {
        CardViewGoldenBorder(
            modifier = baseModifier,
            elevation = elevation,
            borderStroke = BorderStroke(
                0.5.dp,
                Brush.verticalGradient(
                    colorStops = arrayOf(
                        0.0f to gradientOrange1,
                        0.46f to gradientOrange2,
                        1.0f to gradientOrange3
                    )
                )
            )
        )
        {
            content()
        }
    }
    PaddingY(40)
}

@Composable
fun ConfigureCTAButton(
    isBikePremium: Boolean,
    onClick: (() -> Unit)? = null,
) {
    RoundedButton(
        buttonText = "Configure now",
        modifier =
            Modifier.clickDebounce {
                onClick?.invoke()
            },
        borderColor = if (isBikePremium) AppColor.White else AppColor.SemanticRed,
        backgroundColor = if (isBikePremium) AppColor.Black else AppColor.White,
        textColor = if (isBikePremium) AppColor.White else AppColor.SemanticRed,
        textStyle = StyleTransTitle14Medium(),
        cornerRadius = 100
    )
}

@Composable
fun ConfigureBikeText(
    text: String = "Build your bike as per \nyour choice.",
    horizontal: Int = 16,
    isBikePremium: Boolean,
) {
    val textStyle = if (isBikePremium) {
        StyleTransHeading16Bold().copy(
            brush = Brush.verticalGradient(
                colors = listOf(
                    gradientOrange1,
                    gradientOrange2,
                    gradientOrange3
                )
            )
        )
    } else {
        StyleTransHeading16Bold().copy(
            color = textColorPrimary
        )
    }

    TextView(
        text = text,
        textStyle = textStyle,
        textAlign = TextAlign.Center,
        maxLine = 2,
        modifier = Modifier.fillMaxWidth().padding(horizontal = horizontal.dp)
    )
}

@Composable
fun PriceDetails(isBikePremium: Boolean) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        PaddingY(12)
        VariantBikeColor(isBikePremium)
        PaddingY(24)
        BikePriceLocation(
            ProductDummyData.BikeDetails(
                showShowRoomPrice = false,
                terms = "*Ex-showroom price (T&C apply)",
                price = if (isBikePremium) "2,24,500" else "96,425"
            ),
            isBikePremium = isBikePremium,
            true,
            textColor = textColorSecondary,
            locationTextColor = textColorSecondary
        )
    }
}

@Composable
fun VariantBikeColor(isBikePremium: Boolean) {
    StyledTextSpanComponent(
        primaryText = "Color ",
        spanText = " Cobalt blue",
        primaryTextStyle =
            SpanStyle(
                fontSize = 12.sp,
                color = if (isBikePremium) textColorSecondary1 else textColorSecondary,
                fontFamily = TStarProMedium()
            ),
        spanTextStyle =
            SpanStyle(
                fontSize = 12.sp,
                color = if (isBikePremium) AppColor.White else textColorPrimary,
                fontFamily = TStarProBold()
            )
    )
}

@Composable
fun SelectableCircleRow(
    selectedIndex: Int,
    onSelectionChanged: (Int) -> Unit,
    isBikePremium: Boolean,
) {
    val variants =
        listOf(
            SolidColor(AppColor.textColorPrimary),
            Brush.linearGradient(AppColor.bikeVariant),
            SolidColor(AppColor.brandPrimary),
            SolidColor(AppColor.gradientBlue1)
        )
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically
    ) {
        variants.forEachIndexed { index, brush ->
            val isSelected = selectedIndex == index

            Box(
                modifier =
                    Modifier
                        .size(32.dp)
                        .clip(CircleShape)
                        .background(
                            brush =
                                if (isSelected) {
                                    if (isBikePremium) {
                                        brush
                                    } else {
                                        SolidColor(Color.White)
                                    }
                                } else {
                                    brush
                                }
                        ).border(
                            width =
                                if (isSelected) {
                                    if (isBikePremium) {
                                        1.dp
                                    } else {
                                        2.dp
                                    }
                                } else {
                                    1.dp
                                },
                            brush =
                                if (isSelected) {
                                    if (isBikePremium) {
                                        SolidColor(AppColor.White)
                                    } else {
                                        brush
                                    }
                                } else {
                                    SolidColor(
                                        textColorSecondary
                                    )
                                },
                            shape = CircleShape
                        ).clickable { onSelectionChanged(index) },
                contentAlignment = Alignment.Center
            ) {
                if (isSelected) {
                    if (isBikePremium.not()) {
                        Box(
                            modifier =
                                Modifier
                                    .size(22.dp)
                                    .clip(CircleShape)
                                    .background(brush)
                        )
                    }
                }
            }
            if (index < variants.size - 1) {
                PaddingX(13)
            }
        }
    }
}

@Composable
fun VariantSelection(isBikePremium: Boolean) {
    Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
        ImageView(
            imageRes = if (isBikePremium) Res.drawable.premium_left_cta_button else Res.drawable.left_cta_button,
            modifier = Modifier.size(40.dp),
            contentScale = ContentScale.Crop
        )
        VariantSelectionText(modifier = Modifier.weight(1f), isBikePremium)
        ImageView(
            imageRes = if (isBikePremium) Res.drawable.premium_right_cta_button else Res.drawable.right_cta_button,
            modifier = Modifier.size(40.dp),
            contentScale = ContentScale.Crop
        )
    }
}

@Composable
fun VariantSelectionText(
    modifier: Modifier = Modifier,
    isBikePremium: Boolean,
) {
    Column(
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier.padding(horizontal = 15.dp)
    ) {
        TextView(
            text = "Variant",
            textStyle = StyleTStarBody12Medium(),
            textColor = if (isBikePremium) textColorSecondary1 else textColorSecondary,
            maxLine = 1
        )
        PaddingY(4)
        TextView(
            text = if (isBikePremium) "Top" else "Xtreme 125R ABS \n ${"Single Seat"}",
            textStyle = if (isBikePremium) StyleTransHeading16Bold() else StyleTransTitle14Bold(),
            textColor = if (isBikePremium) AppColor.White else textColorPrimary,
            maxLine = 2,
            textAlign = TextAlign.Center
        )
    }
}

@Composable
fun ChooseYourVariantHeading(isBikePremium: Boolean) {
    TextView(
        text = "Choose your variant",
        textStyle = StyleTransHeading16Bold(),
        textColor = if (isBikePremium) AppColor.White else textColorPrimary,
        textAlign = TextAlign.Center,
        maxLine = 1,
        modifier = Modifier.fillMaxWidth()
    )
}

@Composable
fun Image360View(isBikePremium: Boolean) {
    ImageView(
        imageRes = if (isBikePremium) Res.drawable.maverick_bike_360_degree else Res.drawable.bike_360_degree,
        modifier = Modifier.fillMaxWidth(),
        contentScale = ContentScale.Crop
    )
}
