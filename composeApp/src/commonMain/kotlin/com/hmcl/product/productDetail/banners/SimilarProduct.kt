package com.hmcl.kogs.productDetail.banners

import androidx.compose.runtime.Composable
import com.hmcl.product.components.paddings.PaddingY
import com.hmcl.product.productDetail.banners.BannerTitleText

@Composable
fun SimilarProduct(isBikePremium: Boolean) {
    PaddingY(40)
    BannerTitleText(title = "Similar products")
    PaddingY(24)
    //  HorizontalBookPage1(content.title, content.banners, openImage, businessToken)
}
