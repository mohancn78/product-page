package com.hmcl.product.components.toolbar

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import com.hmcl.product.components.textviews.StyleTitle14Medium

@Composable
fun SliderToolbar(
    tabTitle: String,
    showUpIcon: Boolean = false,
    tabTitleStyle: TextStyle = StyleTitle14Medium(),
    imagTint: Color? = null,
    backCallBack: (() -> Unit)? = null,
    iconContent: @Composable () -> Unit = { },
) {
    ToolbarUp(tabTitle, showUpIcon, tabTitleStyle, backCallBack = backCallBack, imageTint = imagTint) {
        iconContent()
    }
}




