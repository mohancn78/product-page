package com.hmcl.product.productDetail

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.unit.dp
import com.hmcl.product.components.cards.CardView
import com.hmcl.product.components.textviews.StyleTransTitle14Medium
import com.hmcl.product.components.extensions.clickDebounce
import com.hmcl.product.app.theme.AppColor
import com.hmcl.product.components.buttons.RoundedButton

@Composable
fun BookAndEnquireButton(
    isBikePremium: MutableState<Boolean>,
    modifier: Modifier = Modifier,
    showCardView: Boolean = false,
    cardModifier: Modifier = Modifier,
) {
    val content: @Composable RowScope.() -> Unit = {
        RoundedButton(
            buttonText = if (isBikePremium.value) if (showCardView) "Book now" else "Enquire now" else "Book now",
            modifier = Modifier.weight(1f).clickDebounce {
                isBikePremium.value = !isBikePremium.value
            },
            borderColor = if (isBikePremium.value) AppColor.White else AppColor.brandPrimary,
            backgroundColor = if (isBikePremium.value) AppColor.CharcoalBlack.copy(8f) else AppColor.White,
            textColor = if (isBikePremium.value) AppColor.White else AppColor.brandPrimary,
            textStyle = StyleTransTitle14Medium(),
            cornerRadius = 100
        )
        RoundedButton(
            buttonText = if (isBikePremium.value) if (showCardView) "Enquire now" else "Book now" else "Enquire now",
            modifier = Modifier.weight(1f).clickDebounce { },
            borderColor = AppColor.brandPrimary,
            backgroundColor = AppColor.brandPrimary,
            textColor = AppColor.White,
            textStyle = StyleTransTitle14Medium(),
            cornerRadius = 100
        )
    }

    if (showCardView) {
        CardView(
            elevation = 15,
            cardBgColor = if (isBikePremium.value) AppColor.CharcoalBlack.copy(8f) else AppColor.White,
            radius = 0,
            modifier =
                modifier.shadow(
                    elevation = 20.dp,
                    shape = RoundedCornerShape(0.dp),
                    clip = false
                )
        ) {
            Row(
                modifier = cardModifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                content = content
            )
        }
    } else {
        Row(
            modifier = modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            content = content
        )
    }
}
