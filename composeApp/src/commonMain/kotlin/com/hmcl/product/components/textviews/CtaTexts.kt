package com.hmcl.product.components.textviews

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.hmcl.product.components.imageviews.ShowLottieFile
import com.hmcl.product.components.imageviews.ImageView
import org.jetbrains.compose.resources.DrawableResource

@Composable
fun ActionText(
    ctaText: String,
    suffixImage: DrawableResource? = null,
    isCentral: Boolean? = true,
    modifier: Modifier = Modifier,
    suffixGif: String? = null,
) {
    Row(
        modifier
            .padding(top = 15.dp, bottom = 15.dp, start = 8.dp, end = 8.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = if (isCentral == true) Arrangement.Center else Arrangement.Start
    ) {
        TextView(
            ctaText,
            StyleTitle14Medium(),
            MaterialTheme.colorScheme.primary,
            Modifier.padding(end = 4.dp),
            textAlign = TextAlign.Center
        )
        suffixImage?.let { ImageView(it, 18, 18) }
        suffixGif?.let { ShowLottieFile(it, Modifier.size(18.dp, 18.dp)) }
    }
}

