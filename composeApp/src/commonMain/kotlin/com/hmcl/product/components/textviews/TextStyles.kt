package com.hmcl.product.components.textviews

import androidx.compose.material3.MaterialTheme.typography
import androidx.compose.runtime.Composable
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.hmcl.product.app.theme.TStarProBold
import com.hmcl.product.app.theme.TStarProMedium
import com.hmcl.product.app.theme.TStarProRegular
import com.hmcl.product.app.theme.TransducerBold
import com.hmcl.product.app.theme.TransducerMedium
import com.hmcl.product.app.theme.TransducerRegular

@Composable
fun StyleBody14Bold(): TextStyle = typography.bodyLarge.copy(fontSize = 14.sp, lineHeight = 20.sp)

@Composable
fun StyleBody14Medium(): TextStyle = typography.bodySmall.copy(fontSize = 14.sp, lineHeight = 20.sp)

@Composable
fun StyleBody12Bold(): TextStyle = typography.bodyLarge.copy(fontSize = 12.sp, lineHeight = 16.sp)

@Composable
fun StyleBody16Bold(): TextStyle = typography.bodyLarge.copy(fontSize = 16.sp, lineHeight = 20.sp)

@Composable
fun StyleBody12Medium(): TextStyle = typography.bodySmall.copy(fontSize = 12.sp, lineHeight = 16.sp)

@Composable
fun StyleBody14Regular(): TextStyle = typography.labelSmall.copy(fontSize = 14.sp, lineHeight = 18.sp)

@Composable
fun StyleBody12Regular(): TextStyle = typography.labelSmall.copy(fontSize = 12.sp, lineHeight = 16.sp)

@Composable
fun StyleBody11Medium(): TextStyle = typography.bodySmall.copy(fontSize = 11.sp, lineHeight = 12.sp)

@Composable
fun StyleBody10Medium(): TextStyle = typography.bodySmall.copy(fontSize = 10.sp, lineHeight = 12.sp)

@Composable
fun StyleBody16Medium(): TextStyle = typography.bodySmall.copy(fontSize = 16.sp, lineHeight = 20.sp)

@Composable
fun StyleBody11Bold(): TextStyle = typography.bodyLarge.copy(fontSize = 11.sp, lineHeight = 14.sp)

@Composable
fun StyleBody10Bold(): TextStyle = typography.bodyLarge.copy(fontSize = 10.sp, lineHeight = 14.sp)

// transducer

@Composable
fun StyleTitle20Bold(): TextStyle = typography.headlineLarge.copy(fontSize = 20.sp, lineHeight = 22.sp)

@Composable
fun StyleTitle36Bold(): TextStyle = typography.headlineLarge.copy(fontSize = 36.sp, lineHeight = 40.sp)

@Composable
fun StyleTitle14Bold(): TextStyle = typography.headlineLarge.copy(fontSize = 14.sp, lineHeight = 20.sp)

@Composable
fun StyleHeading16Bold(): TextStyle = typography.headlineLarge.copy(fontSize = 16.sp, lineHeight = 22.sp)

@Composable
fun StyleTitle14Medium(): TextStyle = typography.headlineMedium.copy(fontSize = 14.sp, lineHeight = 14.sp)

@Composable
fun StyleTitle20Medium(): TextStyle = typography.headlineMedium.copy(fontSize = 20.sp, lineHeight = 22.sp)

@Composable
fun StyleTitle14MediumTStar(): TextStyle = typography.bodySmall.copy(fontSize = 14.sp, lineHeight = 18.sp)

@Composable
fun StyleTitle14Regular(): TextStyle = typography.headlineSmall.copy(fontSize = 14.sp, lineHeight = 14.sp)

@Composable
fun StyleTitle12Bold(): TextStyle = typography.headlineLarge.copy(fontSize = 12.sp, lineHeight = 14.sp)

@Composable
fun StyleTitle16Bold(): TextStyle = typography.headlineLarge.copy(fontSize = 16.sp, lineHeight = 20.sp)

@Composable
fun StyleTitle12Medium(): TextStyle = typography.headlineMedium.copy(fontSize = 12.sp, lineHeight = 14.sp)

@Composable
fun StyleTitle8Medium(): TextStyle = typography.headlineMedium.copy(fontSize = 8.sp, lineHeight = 12.sp)

@Composable
fun StyleTitle12Regular(): TextStyle = typography.headlineSmall.copy(fontSize = 12.sp, lineHeight = 14.sp)

@Composable
fun StyleTitle10Bold(): TextStyle = typography.headlineLarge.copy(fontSize = 10.sp, lineHeight = 12.sp)

@Composable
fun StyleTitle10Medium(): TextStyle = typography.headlineMedium.copy(fontSize = 10.sp, lineHeight = 12.sp)

@Composable
fun StyleTitle19Bold(): TextStyle = typography.headlineLarge.copy(fontSize = 19.sp, lineHeight = 17.5.sp)

@Composable
fun StyleTransTitle9Regular() = TextStyle(fontFamily = TransducerRegular(), fontSize = 9.46.sp, lineHeight = 13.25.sp)

@Composable
fun StyleTransTitle9Bold() = TextStyle(fontFamily = TransducerBold(), fontSize = 9.46.sp, lineHeight = 13.25.sp)

@Composable
fun StyleTransTitle12Medium() = TextStyle(fontFamily = TransducerMedium(), fontSize = 12.sp, lineHeight = 16.sp)

@Composable
fun StyleTransTitle14Medium() = TextStyle(fontFamily = TransducerMedium(), fontSize = 14.sp, lineHeight = 18.sp)

@Composable
fun StyleTransTitle16Medium() = TextStyle(fontFamily = TransducerMedium(), fontSize = 16.sp, lineHeight = 18.sp)

@Composable
fun StyleTransBody10Medium() = TextStyle(fontFamily = TransducerMedium(), fontSize = 10.sp, lineHeight = 14.sp)

@Composable
fun StyleTransTitle12Bold() = TextStyle(fontFamily = TransducerBold(), fontSize = 12.sp, lineHeight = 16.sp)

@Composable
fun StyleTransTitle24Bold() = TextStyle(fontFamily = TransducerBold(), fontSize = 24.sp, lineHeight = 36.sp)

@Composable
fun StyleTransTitle25Bold() = TextStyle(fontFamily = TransducerBold(), fontSize = 25.sp, lineHeight = 28.sp)

@Composable
fun StyleTransTitle28Bold() = TextStyle(fontFamily = TransducerBold(), fontSize = 28.sp, lineHeight = 42.48.sp)

@Composable
fun StyleTransTitle22Bold() = TextStyle(fontFamily = TransducerBold(), fontSize = 22.sp, lineHeight = 28.sp)

@Composable
fun StyleTransTitle20Medium() = TextStyle(fontFamily = TransducerMedium(), fontSize = 20.sp, lineHeight = 22.sp)

@Composable
fun StyleTransTitle12Regular() = TextStyle(fontFamily = TransducerRegular(), fontSize = 12.sp, lineHeight = 16.sp)

@Composable
fun StyleTransTitle14Regular() = TextStyle(fontFamily = TransducerRegular(), fontSize = 14.sp, lineHeight = 18.sp)

@Composable
fun StyleTransHeading16Bold() = TextStyle(fontFamily = TransducerBold(), fontSize = 16.sp, lineHeight = 22.sp)

@Composable
fun StyleTransHeading16Medium() = TextStyle(fontFamily = TransducerMedium(), fontSize = 16.sp, lineHeight = 22.sp)

@Composable
fun StyleTransTitle36Medium() = TextStyle(fontFamily = TransducerMedium(), fontSize = 36.sp, lineHeight = 29.sp)

@Composable
fun StyleTransTitle32Bold() = TextStyle(fontFamily = TransducerBold(), fontSize = 32.sp, lineHeight = 36.sp)

@Composable
fun StyleTransTitle14Bold() = TextStyle(fontFamily = TransducerBold(), fontSize = 14.sp, lineHeight = 20.sp)

@Composable
fun StyleTransTitle10Bold() = TextStyle(fontFamily = TransducerBold(), fontSize = 10.sp, lineHeight = 14.sp)

@Composable
fun StyleTransTitle10Medium() = TextStyle(fontFamily = TransducerMedium(), fontSize = 10.sp, lineHeight = 14.sp)

@Composable
fun StyleTransTitle10Regular() = TextStyle(fontFamily = TransducerRegular(), fontSize = 10.sp, lineHeight = 12.sp)

@Composable
fun StyleTStarBody12Bold() = TextStyle(fontFamily = TStarProBold(), fontSize = 12.sp, lineHeight = 16.sp)

@Composable
fun StyleTStarBody10Bold() = TextStyle(fontFamily = TStarProBold(), fontSize = 10.sp, lineHeight = 14.sp)

@Composable
fun StyleTStarBody10Medium() = TextStyle(fontFamily = TStarProMedium(), fontSize = 10.sp, lineHeight = 14.sp)

@Composable
fun StyleTStarBody12Medium() = TextStyle(fontFamily = TStarProMedium(), fontSize = 12.sp, lineHeight = 16.sp)

@Composable
fun StyleTStarBody14Medium() = TextStyle(fontFamily = TStarProMedium(), fontSize = 14.sp, lineHeight = 18.sp)

@Composable
fun StyleTStarBody14Regular() = TextStyle(fontFamily = TStarProRegular(), fontSize = 14.sp, lineHeight = 18.sp)

@Composable
fun StyleTStarBody12Regular() = TextStyle(fontFamily = TStarProRegular(), fontSize = 12.sp, lineHeight = 16.sp)

@Composable
fun StyleTStarBody16Bold() = TextStyle(fontFamily = TStarProBold(), fontSize = 16.sp, lineHeight = 20.sp)

@Composable
fun StyleTStarBody14Bold() = TextStyle(fontFamily = TStarProBold(), fontSize = 14.sp, lineHeight = 18.sp)

@Composable
fun StyleSansTitle14Bold() =
    TextStyle(
        fontFamily = FontFamily.SansSerif,
        fontSize = 14.sp,
        lineHeight = 15.sp,
        fontWeight = FontWeight.Bold
    )

@Composable
fun StyleTStarBody16Medium() = TextStyle(fontFamily = TStarProMedium(), fontSize = 16.sp, lineHeight = 20.sp)

@Composable
fun StyleTransTitle27Bold() = TextStyle(fontFamily = TransducerBold(), fontSize = 27.sp, lineHeight = 22.sp)

@Composable
fun StyleTransTitle18Bold() = TextStyle(fontFamily = TransducerBold(), fontSize = 18.sp, lineHeight = 22.sp)

@Composable
fun StyleTStarBody16Regular() = TextStyle(fontFamily = TStarProRegular(), fontSize = 16.sp, lineHeight = 20.sp)
