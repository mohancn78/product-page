package com.hmcl.kogs.productDetail

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.hmcl.product.components.cards.CardViewWithBorder
import com.hmcl.product.components.paddings.PaddingY
import com.hmcl.product.components.textviews.StyleTStarBody12Bold
import com.hmcl.product.components.textviews.StyleTStarBody12Medium
import com.hmcl.product.components.textviews.StyleTransHeading16Bold
import com.hmcl.product.components.textviews.StyleTransTitle12Bold
import com.hmcl.product.components.textviews.StyleTransTitle14Medium
import com.hmcl.product.components.textviews.TextView
import com.hmcl.product.components.extensions.clickDebounce
import com.hmcl.product.components.extensions.commonShadow
import com.hmcl.product.app.theme.AppColor
import com.hmcl.product.productDetail.GenericDropdownBox
import com.hmcl.product.productDetail.HORIZONTAL_PADDING
import com.hmcl.product.productDetail.ProductDummyData
import com.hmcl.product.productDetail.rememberTextHeight
import com.hmcl.product.shared.getPlatformType
import com.hmcl.product.util.Constants

@Composable
fun DealerShip(isBikePremium: Boolean) {
    PaddingY(40)
    DealerShipViewAll()
    PaddingY(20)
    DealerShipDropDown()
    PaddingY(20)
    DealerShipCards()
}

@Composable
fun DealerShipCards() {
    var selectedIndex by remember { mutableStateOf(0) }
    Row(
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        modifier =
            Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState())
                .padding(horizontal = HORIZONTAL_PADDING)
    ) {
        ProductDummyData.dealerShipData.forEachIndexed { index, dealerShip ->
            DealerShipCardContent(
                dealerShip = dealerShip,
                isSelected = index == selectedIndex,
                onClick = { selectedIndex = index }
            )
        }
    }
}

@Composable
fun DealerShipCardContent(
    dealerShip: ProductDummyData.DealerShip,
    isSelected: Boolean,
    onClick: () -> Unit,
) {
    val bgColor =
        if (isSelected) {
            Brush.verticalGradient(AppColor.requestRaisedGradient)
        } else {
            SolidColor(
                AppColor.White
            )
        }
    val elevation = if (getPlatformType().equals(Constants.IOS, ignoreCase = true)) 0 else 2
    val baseModifier =
        Modifier
            .width(272.dp)
            .clickDebounce {
                onClick()
            }
            .then(
                if (getPlatformType().equals(Constants.IOS, ignoreCase = true)) {
                    Modifier.commonShadow(16, elevation = 4)
                } else {
                    Modifier
                }
            )

    CardViewWithBorder(
        modifier = baseModifier,
        fullSize = false,
        elevation = elevation,
        borderColor = if (isSelected) AppColor.brandPrimary else AppColor.dividerColor,
        borderWidth = 0.5f,
        gradientBackground = bgColor,
        backgroundColor = AppColor.White
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            DealerNameDistance(dealerShip)
            PaddingY(12)
            DottedLine(color = if (isSelected) AppColor.brandPrimary else AppColor.dividerColor)
            PaddingY(12)
            DealerAddress(dealerShip)
        }
    }
}

@Composable
fun DealerAddress(dealerShip: ProductDummyData.DealerShip) {
    val height = rememberTextHeight(StyleTransTitle12Bold(), 2)
    TextView(
        text = dealerShip.dealerAddress,
        textStyle = StyleTStarBody12Medium(),
        textColor = AppColor.textColorSecondary,
        maxLine = 2,
        overflow = TextOverflow.Ellipsis,
        textAlign = TextAlign.Start,
        modifier = Modifier.height(height)
    )
}

@Composable
fun DealerNameDistance(dealerShip: ProductDummyData.DealerShip) {
    TextView(
        text = dealerShip.dealerName,
        textStyle = StyleTransTitle12Bold(),
        textColor = AppColor.textColorPrimary,
        maxLine = 1,
        textAlign = TextAlign.Start,
        isSpaceBetween = true,
        endImage = {
            TextView(
                text = dealerShip.dealerDistance,
                textColor = AppColor.textColorPrimary,
                textStyle = StyleTStarBody12Bold()
            )
        },
        rowModifier = Modifier.fillMaxWidth()
    )
}

@Composable
fun DealerShipDropDown() {
    val stateCityMap =
        mapOf(
            "Gujarat" to listOf("Ahmedabad", "Surat", "Vadodara"),
            "Karnataka" to listOf("Bengaluru", "Mysuru", "Mangaluru"),
            "Delhi" to listOf("New Delhi", "Dwarka", "Rohini")
        )

    var selectedState by remember { mutableStateOf("") }
    var isStateDropdownExpanded by remember { mutableStateOf(false) }

    GenericDropdownBox(
        optionsList = stateCityMap.keys.toList(),
        selectedValue = selectedState,
        isExpanded = isStateDropdownExpanded,
        onExpandedChange = { expanded ->
            isStateDropdownExpanded = expanded
        },
        onValueSelected = { value ->
            selectedState = value
            isStateDropdownExpanded = false
        },
        placeholderText = "State (City)",
        modifier = Modifier.fillMaxWidth().padding(horizontal = 24.dp),
        isShadowEnable = true
    )
}

@Composable
fun DealerShipViewAll(onViewAllClick: (() -> Unit)? = null) {
    TextView(
        text = "Nearby dealership",
        textStyle = StyleTransHeading16Bold(),
        textColor = AppColor.textColorPrimary,
        maxLine = 1,
        textAlign = TextAlign.Start,
        isSpaceBetween = true,
        endImage = {
            TextView(
                text = "View all",
                textColor = AppColor.brandPrimary,
                textStyle = StyleTransTitle14Medium(),
                modifier =
                    Modifier.padding(vertical = 10.dp).clickDebounce {
                        onViewAllClick?.invoke()
                    }
            )
        },
        rowModifier = Modifier.fillMaxWidth().padding(horizontal = 24.dp)
    )
}

@Composable
fun DottedLine(
    color: Color = AppColor.brandPrimary,
    strokeWidth: Float = 1.5f,
    intervals: FloatArray = floatArrayOf(5f, 5f),
    modifier: Modifier = Modifier.fillMaxWidth().height(0.3.dp),
) {
    Canvas(modifier = modifier) {
        drawLine(
            color = color,
            start = Offset(0f, size.height / 2),
            end = Offset(size.width, size.height / 2),
            strokeWidth = strokeWidth,
            pathEffect = PathEffect.dashPathEffect(intervals, 0f)
        )
    }
}
