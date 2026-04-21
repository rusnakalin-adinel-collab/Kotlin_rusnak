package com.example.labaa1.theme

import androidx.compose.material3.Typography
import androidx.compose.runtime.Composable
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import labaa1.composeapp.generated.resources.Res
import labaa1.composeapp.generated.resources.my_font // Твій файл
import org.jetbrains.compose.resources.Font

@Composable
fun getTypography(): Typography {
    val customFontFamily = FontFamily(
        Font(Res.font.my_font, FontWeight.Normal)
    )

    return Typography(
        // Для тексту "Світовий Годинник"
        headlineMedium = TextStyle(
            fontFamily = customFontFamily,
            fontWeight = FontWeight.Bold,
            fontSize = 28.sp
        ),
        // Для самого часу (9:41 pm)
        headlineLarge = TextStyle(
            fontFamily = customFontFamily,
            fontWeight = FontWeight.Normal,
            fontSize = 32.sp
        ),
        // Для міст "Мій час", "Токіо"
        titleLarge = TextStyle(
            fontFamily = customFontFamily,
            fontWeight = FontWeight.Normal,
            fontSize = 22.sp
        ),
        // Для дат
        bodyLarge = TextStyle(
            fontFamily = customFontFamily,
            fontWeight = FontWeight.Normal,
            fontSize = 16.sp
        ),
        // Для "Різниця в часі"
        bodyMedium = TextStyle(
            fontFamily = customFontFamily,
            fontWeight = FontWeight.Normal,
            fontSize = 14.sp
        )
    )
}
