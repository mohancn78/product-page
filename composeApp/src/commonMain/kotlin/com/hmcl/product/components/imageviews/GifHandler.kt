package com.hmcl.product.components.imageviews

import androidx.compose.foundation.Image
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import io.github.alexzhirkevich.compottie.Compottie
import io.github.alexzhirkevich.compottie.DotLottie
import io.github.alexzhirkevich.compottie.LottieCompositionSpec
import io.github.alexzhirkevich.compottie.animateLottieCompositionAsState
import io.github.alexzhirkevich.compottie.rememberLottieComposition
import io.github.alexzhirkevich.compottie.rememberLottiePainter
import org.jetbrains.compose.resources.ExperimentalResourceApi
import productpage.composeapp.generated.resources.Res


@Composable
fun ShowLottieFile(
    fileName: String,
    modifier: Modifier = Modifier,
) {
    val composition by rememberLottieComposition(fileName) { loadGifLottie(fileName) }
    val progress by animateLottieCompositionAsState(composition, iterations = Compottie.IterateForever)
    Image(
        painter =
            rememberLottiePainter(
                composition = composition,
                progress = { progress }
            ),
        contentDescription = "Background Visuals",
        modifier = modifier
    )
}

@OptIn(ExperimentalResourceApi::class)
suspend fun loadGifLottie(filePath: String): LottieCompositionSpec =
    LottieCompositionSpec.DotLottie(
        Res.readBytes(filePath)
    )

