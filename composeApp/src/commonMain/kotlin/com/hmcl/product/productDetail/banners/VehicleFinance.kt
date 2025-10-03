package com.hmcl.product.productDetail.banners

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.hmcl.product.components.imageviews.ImageView
import com.hmcl.product.components.paddings.PaddingY
import com.hmcl.product.components.textviews.StyleTStarBody14Medium
import com.hmcl.product.components.textviews.StyleTransHeading16Bold
import com.hmcl.product.components.textviews.StyleTransTitle14Medium
import com.hmcl.product.components.textviews.StyleTransTitle9Bold
import com.hmcl.product.components.textviews.TextView
import com.hmcl.product.components.extensions.clickDebounce
import com.hmcl.product.app.theme.AppColor
import com.hmcl.product.components.buttons.RoundedButton
import org.jetbrains.compose.resources.DrawableResource
import productpage.composeapp.generated.resources.Res
import productpage.composeapp.generated.resources.approve_loan
import productpage.composeapp.generated.resources.digifin_banner_bg
import productpage.composeapp.generated.resources.select_offer_icon
import productpage.composeapp.generated.resources.select_product_icon
import productpage.composeapp.generated.resources.step_number
import productpage.composeapp.generated.resources.step_number_1
import productpage.composeapp.generated.resources.step_number_2
import productpage.composeapp.generated.resources.step_number_3
import productpage.composeapp.generated.resources.verify_details

@Composable
fun VehicleFinance(isBikePremium: Boolean) {
    PaddingY(40)
    Box(
        modifier =
            Modifier
                .fillMaxWidth()
                .height(336.dp)
    ) {
        ImageView(
            imageRes = Res.drawable.digifin_banner_bg,
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop
        )
        VehicleFinanceContent()
    }
}

@Composable
fun VehicleFinanceContent() {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
        modifier = Modifier.padding(horizontal = 24.dp)
    ) {
        PaddingY(40)
        FinanceHeadingText()
        PaddingY(4)
        FinanceHeadingText(
            color = AppColor.White,
            text = " in just 4 easy steps"
        )
        PaddingY(24)
        FinanceVehicleSteps()
        PaddingY(24)
        FinanceHeadingText(
            color = AppColor.dividerColor,
            text = "Get your motorbike with EMI of ",
            textStyle = StyleTStarBody14Medium()
        )
        PaddingY(4)
        FinanceHeadingText(
            color = AppColor.White,
            text = "₹5000/month only"
        )
        PaddingY(24)
        LearnOfferButtons()
        PaddingY(40)
    }
}

val financeVehicleSteps =
    listOf(
        Triple(Res.drawable.step_number, Res.drawable.verify_details, "Verify\n" + "Details"),
        Triple(Res.drawable.step_number_1, Res.drawable.select_offer_icon, "Select\n" + "Offer"),
        Triple(
            Res.drawable.step_number_2,
            Res.drawable.select_product_icon,
            "Select\n" + "Product"
        ),
        Triple(Res.drawable.step_number_3, Res.drawable.approve_loan, "Approve\n" + "Loan")
    )

@Composable
fun FinanceVehicleSteps() {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically
    ) {
        financeVehicleSteps.forEach { data ->
            FinanceStepData(
                modifier = Modifier.weight(1f),
                financeStepData = data
            )
        }
    }
}

@Composable
fun FinanceStepData(
    modifier: Modifier,
    financeStepData: Triple<DrawableResource, DrawableResource, String>,
) {
    Row(verticalAlignment = Alignment.Top, modifier = modifier) {
        ImageView(
            imageRes = financeStepData.first,
            modifier = Modifier,
            contentScale = ContentScale.Crop
        )
        Column(
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.Start,
            modifier = Modifier.padding(start = 4.dp)
        ) {
            ImageView(
                imageRes = financeStepData.second,
                contentScale = ContentScale.Crop,
                modifier = Modifier
            )
            PaddingY(4)
            TextView(
                text = financeStepData.third,
                textStyle = StyleTransTitle9Bold(),
                textColor = AppColor.White
            )
        }
    }
}

@Composable
fun LearnOfferButtons() {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        RoundedButton(
            buttonText = "Learn more",
            modifier = Modifier.weight(1f).clickDebounce { },
            borderColor = AppColor.White,
            backgroundColor = Color.Transparent,
            textColor = AppColor.White,
            textStyle = StyleTransTitle14Medium(),
            cornerRadius = 100
        )
        RoundedButton(
            buttonText = "Check offers",
            modifier = Modifier.weight(1f).clickDebounce { },
            borderColor = AppColor.brandPrimary,
            backgroundColor = AppColor.brandPrimary,
            textColor = AppColor.White,
            textStyle = StyleTransTitle14Medium(),
            cornerRadius = 100
        )
    }
}

@Composable
fun FinanceHeadingText(
    color: Color = AppColor.brandOrange,
    text: String = "Finance your vehicle",
    textStyle: TextStyle = StyleTransHeading16Bold(),
) {
    TextView(
        text = text,
        textStyle = textStyle,
        textColor = color,
        textAlign = TextAlign.Center,
        maxLine = 1,
        overflow = TextOverflow.Ellipsis,
        modifier = Modifier.fillMaxWidth()
    )
}
