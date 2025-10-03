package com.hmcl.product.productDetail

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.HorizontalDivider
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.hmcl.product.components.cards.CardViewWithBorder
import com.hmcl.product.components.imageviews.ImageView
import com.hmcl.product.components.paddings.PaddingY
import com.hmcl.product.components.textviews.StyleTransTitle12Medium
import com.hmcl.product.components.textviews.StyleTransTitle14Medium
import com.hmcl.product.components.textviews.TextView
import com.hmcl.product.components.extensions.commonShadow
import com.hmcl.product.app.theme.AppColor
import com.hmcl.product.shared.getPlatformType
import com.hmcl.product.util.Constants
import productpage.composeapp.generated.resources.Res
import productpage.composeapp.generated.resources.download
import productpage.composeapp.generated.resources.icon_share

@Composable
fun MoreAboutBike(isBikePremium: Boolean) {
    val bgColor =
        if (isBikePremium) {
            AppColor.jetGrey.copy(alpha = 0.30f)
        } else {
            AppColor.White
        }
    val borderColor =
        if (isBikePremium) {
            AppColor.jetGrey.copy(alpha = 0.30f)
        } else {
            AppColor.dividerColor
        }
    val elevation = if (getPlatformType().equals(Constants.IOS, ignoreCase = true)) 0 else 2
    val baseModifier =
        Modifier
            .padding(horizontal = 24.dp)
            .then(
                if (getPlatformType().equals(Constants.IOS, ignoreCase = true)) {
                    Modifier.commonShadow(
                        if (isBikePremium) 0 else 16,
                        elevation = if (isBikePremium) 0 else 4
                    )
                } else {
                    Modifier
                }
            )

    PaddingY(24)
    CardViewWithBorder(
        modifier = baseModifier,
        fullSize = false,
        elevation = elevation,
        backgroundColor = bgColor,
        borderColor = borderColor
    ) {
        Column(modifier = Modifier.padding(horizontal = 16.dp, vertical = 24.dp)) {
            AboutBikeContent(isBikePremium)
        }
    }
}

@Composable
fun AboutBikeContent(isBikePremium: Boolean) {
    TextView(
        text = "Want to know more",
        textStyle = StyleTransTitle12Medium(),
        textColor = AppColor.textColorSecondary1,
        maxLine = 1,
        textAlign = TextAlign.Center,
        modifier = Modifier.fillMaxWidth()
    )
    PaddingY(8)
    ConfigureBikeText(
        text = if (isBikePremium) "Mavrick 440 Brochure" else "Xtreme 125R Brochure",
        horizontal = 0,
        isBikePremium
    )
    if (isBikePremium) {
        PaddingY(16)
        HorizontalDivider(
            color = AppColor.textColorSecondary,
            thickness = 0.5.dp,
            modifier = Modifier.padding(horizontal = 56.dp)
        )
    }
    PaddingY(19)
    DownloadShareCTA(isBikePremium)
}

@Composable
fun DownloadShareCTA(isBikePremium: Boolean) {
    TextView(
        text = "Download",
        textStyle = StyleTransTitle14Medium(),
        textColor = if (isBikePremium) AppColor.White else AppColor.brandPrimary,
        endImage = {
            ImageView(
                imageRes = Res.drawable.download,
                tintColor = if (isBikePremium) AppColor.White else AppColor.brandPrimary,
                width = 18,
                height = 18,
                modifier = Modifier.padding(start = 7.dp, end = 24.dp)
            )
            TextView(
                text = "Share",
                textStyle = StyleTransTitle14Medium(),
                textColor = if (isBikePremium) AppColor.White else AppColor.brandPrimary,
                endImage = {
                    ImageView(
                        imageRes = Res.drawable.icon_share,
                        tintColor = if (isBikePremium) AppColor.White else AppColor.brandPrimary,
                        width = 18,
                        height = 18,
                        modifier = Modifier.padding(start = 7.dp)
                    )
                }
            )
        },
        rowModifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.Center
    )
}
