package com.example.jetpackpractice.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.example.jetpackpractice.R


// Set of Material typography styles to start with
val Typography = Typography(
    bodyLarge = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = FontWeight.Normal,
        fontSize = 16.sp,
        lineHeight = 24.sp,
        letterSpacing = 0.5.sp
    )
    /* Other default text styles to override
    titleLarge = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = FontWeight.Normal,
        fontSize = 22.sp,
        lineHeight = 28.sp,
        letterSpacing = 0.sp
    ),
    labelSmall = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = FontWeight.Medium,
        fontSize = 11.sp,
        lineHeight = 16.sp,
        letterSpacing = 0.5.sp
    )
    */
)

val AlegreyaSans = FontFamily(
    Font(R.font.alegreyasans_regular, FontWeight.Normal),
    Font(R.font.alegreyasans_regular, FontWeight.Normal),
    Font(R.font.alegreyasans_medium, FontWeight.Medium),
    Font(R.font.alegreyasans_bold, FontWeight.Bold),
    Font(R.font.alegreyasans_black, FontWeight.Black),
    Font(R.font.alegreyasans_light, FontWeight.Light),
    Font(R.font.alegreyasans_thin, FontWeight.ExtraLight),
    Font(R.font.alegreyasans_italic, FontWeight.Normal, FontStyle.Italic),
    Font(R.font.alegreyasans_mediumitalic, FontWeight.Medium, FontStyle.Italic),
    Font(R.font.alegreyasans_bolditalic, FontWeight.Bold, FontStyle.Italic),
    Font(R.font.alegreyasans_blackitalic, FontWeight.Black, FontStyle.Italic),
    Font(R.font.alegreyasans_lightitalic, FontWeight.Light, FontStyle.Italic),
)

val Lemonada = FontFamily(
    Font(R.font.lemonada_regular, FontWeight.Normal),
    Font(R.font.lemonada_medium, FontWeight.Medium),
    Font(R.font.lemonada_semibold, FontWeight.SemiBold),
    Font(R.font.lemonada_bold, FontWeight.Bold),
    Font(R.font.lemonada_light, FontWeight.Light)
)

val MartelSans = FontFamily(
    Font(R.font.martelsans_regular, FontWeight.Normal),
    Font(R.font.martelsans_semibold, FontWeight.SemiBold),
    Font(R.font.martelsans_bold, FontWeight.Bold),
    Font(R.font.martelsans_light, FontWeight.Light),
    Font(R.font.martelsans_extrabold, FontWeight.ExtraBold),
    Font(R.font.martelsans_black, FontWeight.Black)
)



