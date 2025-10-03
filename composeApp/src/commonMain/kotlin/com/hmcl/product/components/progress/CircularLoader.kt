package com.hmcl.product.components.progress

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier

@Composable
fun CircularLoader(
    isLoading: Boolean = false,
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit = { },
) {
    if (isLoading) {
        Box(modifier = modifier.fillMaxWidth()) {
            CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
        }
    } else {
        content()
    }
}

