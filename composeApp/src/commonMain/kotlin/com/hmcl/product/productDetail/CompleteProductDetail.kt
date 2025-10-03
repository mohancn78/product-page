package com.hmcl.product.productDetail

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.offset
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.hmcl.kogs.productDetail.DealerShip
import com.hmcl.product.productDetail.banners.BlogBanner
import com.hmcl.product.productDetail.banners.ExpertOpinionBanner
import com.hmcl.product.productDetail.banners.OfferBanner
import com.hmcl.product.productDetail.banners.VehicleFinance
import com.hmcl.product.components.paddings.PaddingY

@Composable
fun CompleteProductDetails(isBikePremium: Boolean) {
    Column(Modifier.fillMaxWidth().offset(y = if (isBikePremium) (-200).dp else (-65).dp)) {
        PerformanceDetail(
            modifier = Modifier.align(Alignment.CenterHorizontally),
            isBikePremium = isBikePremium
        )

        when {
            isBikePremium ->
                PremiumSections(
                    isBikePremium,
                    modifier = Modifier.align(alignment = Alignment.CenterHorizontally)
                )

            else -> StandardSections(isBikePremium)
        }
        BlogBanner(isBikePremium)
        PaddingY(height = if (isBikePremium) 0 else 50)
    }
}

@Composable
private fun PremiumSections(
    isBikePremium: Boolean,
    modifier: Modifier,
) {
    PremiumBikeStory()
    ChooseYourVariant(isBikePremium)
    FeatureStory(isBikePremium)
    MoreAboutBike(isBikePremium)
    PremiumBikeGallery(modifier = modifier)
    PlanYourOwnerShip(isBikePremium)
    ExpertOpinionBanner(isBikePremium)
}

@Composable
private fun StandardSections(isBikePremium: Boolean) {
    ChooseYourVariant(isBikePremium)
    RoadPriceCalculator(isBikePremium)
    PaddingY(32)
    FeatureStory(isBikePremium)
    MoreAboutBike(isBikePremium)
    ExpertOpinionBanner(isBikePremium)
    VehicleFinance(isBikePremium)
    OfferBanner(isBikePremium)
    DealerShip(isBikePremium)
}
