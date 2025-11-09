package com.tumme.scrudstudents.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
//import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.googlefonts.Font
import androidx.compose.ui.text.googlefonts.GoogleFont
import androidx.compose.ui.unit.sp
import com.tumme.scrudstudents.R

// LOCAL FONT
//val Nunito = FontFamily(
//    Font(R.font.nunito_regular, FontWeight.Normal),
//    Font(R.font.nunito_semibold, FontWeight.SemiBold)
//)

// GOOGLE FONT (downloadable)
val provider = GoogleFont.Provider(
    providerAuthority = "com.google.android.gms.fonts",
    providerPackage = "com.google.android.gms",
    certificates = R.array.com_google_android_gms_fonts_certs
)

val gf = GoogleFont("Nunito")

val Nunito = FontFamily(
    Font(googleFont = gf, fontProvider = provider)
)

val AppTypography = Typography(
    bodyLarge = TextStyle(
        fontFamily = Nunito,
        fontSize = 16.sp
    ),
    titleLarge = TextStyle(
        fontFamily = Nunito,
        fontWeight = FontWeight.SemiBold,
        fontSize = 22.sp
    )
)
