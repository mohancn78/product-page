package com.hmcl.product.components.paddings

import androidx.compose.foundation.layout.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun PaddingY(
    height: Int,
    modifier: Modifier = Modifier,
) {
    Spacer(modifier.height(height.dp))
}

@Composable
fun PaddingX(
    width: Int,
    modifier: Modifier = Modifier,
) {
    Spacer(modifier.width(width.dp))
}