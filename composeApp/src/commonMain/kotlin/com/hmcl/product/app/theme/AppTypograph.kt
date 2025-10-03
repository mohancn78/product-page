package com.hmcl.product.app.theme

import androidx.compose.runtime.Composable
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import org.jetbrains.compose.resources.Font
import productpage.composeapp.generated.resources.Res
import productpage.composeapp.generated.resources.t_star_pro_bold
import productpage.composeapp.generated.resources.t_star_pro_medium
import productpage.composeapp.generated.resources.t_star_pro_regular
import productpage.composeapp.generated.resources.transducer_bold
import productpage.composeapp.generated.resources.transducer_medium
import productpage.composeapp.generated.resources.transducer_regular

@Composable
fun TransducerBold() =
    FontFamily(
        Font(Res.font.transducer_bold, weight = FontWeight.Bold)
    )

@Composable
fun TransducerMedium() =
    FontFamily(
        Font(Res.font.transducer_medium, weight = FontWeight.Medium)
    )

@Composable
fun TransducerRegular() =
    FontFamily(
        Font(Res.font.transducer_regular, weight = FontWeight.Normal)
    )

@Composable
fun TStarProBold() =
    FontFamily(
        Font(Res.font.t_star_pro_bold, weight = FontWeight.Bold)
    )

@Composable
fun TStarProMedium() =
    FontFamily(
        Font(Res.font.t_star_pro_medium, weight = FontWeight.Medium)
    )

@Composable
fun TStarProRegular() =
    FontFamily(
        Font(Res.font.t_star_pro_regular, weight = FontWeight.Normal)
    )

