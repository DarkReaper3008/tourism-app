package com.tourism.app.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.Typography
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// Travel Shield brand palette — matches mockups exactly.
val Navy = Color(0xFF0B2545)
val NavyDark = Color(0xFF081A33)
val ActionBlue = Color(0xFF1A6FE8)
val ActionBlueDark = Color(0xFF1254B3)
val ActionBlueSoft = Color(0xFFE7F1FC)
val Background = Color(0xFFF5F7FA)
val CardWhite = Color(0xFFFFFFFF)
val BorderSoft = Color(0xFFE1E8F0)
val TextPrimary = Color(0xFF142133)
val TextSecondary = Color(0xFF607085)
val ConfirmedBg = Color(0xFFE4F6EC)
val ConfirmedText = Color(0xFF1E8E5A)
val RatingAmber = Color(0xFFF5A623)
val DealRed = Color(0xFFD93F3C)
val InkDark = Color(0xFF0B2545)
val MutedGrey = Color(0xFF9AA5B1)

private val TravelColors = lightColorScheme(
    primary = ActionBlue,
    onPrimary = Color.White,
    primaryContainer = ActionBlueSoft,
    onPrimaryContainer = ActionBlueDark,
    secondary = Navy,
    onSecondary = Color.White,
    tertiary = DealRed,
    onTertiary = Color.White,
    background = Background,
    onBackground = TextPrimary,
    surface = CardWhite,
    onSurface = TextPrimary,
    surfaceVariant = ActionBlueSoft,
    onSurfaceVariant = TextSecondary,
    outline = BorderSoft,
    outlineVariant = BorderSoft,
    error = DealRed,
    onError = Color.White
)

private val TravelShapes = Shapes(
    extraSmall = RoundedCornerShape(8.dp),
    small = RoundedCornerShape(14.dp),
    medium = RoundedCornerShape(20.dp),
    large = RoundedCornerShape(24.dp),
    extraLarge = RoundedCornerShape(28.dp)
)

private val TravelTypography = Typography(
    headlineMedium = TextStyle(fontSize = 24.sp, fontWeight = FontWeight.Bold, color = TextPrimary),
    titleLarge = TextStyle(fontSize = 20.sp, fontWeight = FontWeight.Bold, color = TextPrimary),
    titleMedium = TextStyle(fontSize = 16.sp, fontWeight = FontWeight.SemiBold, color = TextPrimary),
    bodyLarge = TextStyle(fontSize = 15.sp, color = TextPrimary),
    bodyMedium = TextStyle(fontSize = 13.sp, color = TextSecondary),
    labelLarge = TextStyle(fontSize = 14.sp, fontWeight = FontWeight.SemiBold)
)

@Composable
fun TravelShieldTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = TravelColors,
        shapes = TravelShapes,
        typography = TravelTypography,
        content = content
    )
}
