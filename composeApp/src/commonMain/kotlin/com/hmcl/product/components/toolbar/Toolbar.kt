package com.hmcl.product.components.toolbar

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.hmcl.product.app.theme.AppColor
import com.hmcl.product.components.imageviews.ToolbarUpImage
import com.hmcl.product.components.textviews.TextView
import org.jetbrains.compose.resources.DrawableResource
import productpage.composeapp.generated.resources.Res
import productpage.composeapp.generated.resources.ic_chevron_down

@Composable
fun ToolbarUp(
    title: String,
    showUpIcon: Boolean = false,
    style: TextStyle,
    textColor: Color = AppColor.textColorPrimary,
    imageRes: DrawableResource? = null,
    imageTint: Color? = null,
    backCallBack: (() -> Unit)? = null,
    height: Int = 92,
    topSpace: Int = 16,
    contentRightHalf: @Composable () -> Unit = {},
) {
    Row(
        Modifier
            .height(height.dp)
            .padding(start = 6.dp, end = 6.dp)
            .fillMaxWidth()
            .padding(top = topSpace.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            if (showUpIcon) {
                if (imageRes == null) {
                    ToolbarUpImage(
                        Res.drawable.ic_chevron_down,
                        imageTint = imageTint ?: AppColor.textColorPrimary,
                        backCallBack = backCallBack
                    )
                } else {
                    ToolbarUpImage(
                        imageRes,
                        imageTint = imageTint ?: AppColor.textColorPrimary,
                        backCallBack = backCallBack
                    )
                }
            } else {
                Spacer(Modifier.width(24.dp).height(60.dp))
            }
            TextView(title, style, textColor, maxLine = 1, overflow = TextOverflow.Ellipsis)
        }
        contentRightHalf()
    }
}
