package com.hmcl.product.productDetail

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.hmcl.product.productDetail.banners.BannerTitleText
import com.hmcl.product.components.cards.CardView
import com.hmcl.product.components.imageviews.ImageView
import com.hmcl.product.components.paddings.PaddingY
import com.hmcl.product.components.textviews.StyleTransTitle12Medium
import com.hmcl.product.components.textviews.TextView
import com.hmcl.product.app.theme.AppColor
import org.jetbrains.compose.resources.DrawableResource
import productpage.composeapp.generated.resources.Res
import productpage.composeapp.generated.resources.near_dealer_ship_icon
import productpage.composeapp.generated.resources.offers_icon
import productpage.composeapp.generated.resources.on_road_price_icon

@Composable
fun PlanYourOwnerShip(isBikePremium: Boolean) {
    PaddingY(56)
    BannerTitleText(title = "Plan your ownership", isBikePremium = isBikePremium)
    PlanYourOwnerShipContent()
}

@Composable
fun PlanYourOwnerShipContent() {
    val planYourOwnerShipList =
        listOf(
            Pair("On road price", Res.drawable.on_road_price_icon),
            Pair("Offers", Res.drawable.offers_icon),
            Pair("Nearby dealership", Res.drawable.near_dealer_ship_icon)
        )
    Row(
        modifier = Modifier.fillMaxWidth().padding(horizontal = 24.dp),
        horizontalArrangement = Arrangement.spacedBy(15.dp)
    ) {
        planYourOwnerShipList.forEach {
            PlanYourOwnerShipCard(data = it, modifier = Modifier.weight(1f))
        }
    }
}

@Composable
fun PlanYourOwnerShipCard(
    modifier: Modifier = Modifier,
    data: Pair<String, DrawableResource>,
) {
    val height = rememberTextHeight(StyleTransTitle12Medium(), 2)
    CardView(modifier = modifier, cardBgColor = AppColor.jetBlack) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            PaddingY(15)
            ImageView(
                imageRes = data.second,
                modifier = Modifier,
                contentScale = ContentScale.Crop
            )
            PaddingY(6)
            TextView(
                text = data.first,
                textStyle = StyleTransTitle12Medium(),
                textColor = AppColor.White,
                maxLine = 2,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth().padding(horizontal = 5.dp).height(height)
            )
            PaddingY(15)
        }
    }
}
