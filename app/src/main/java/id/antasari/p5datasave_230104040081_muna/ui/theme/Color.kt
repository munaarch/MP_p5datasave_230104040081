package id.antasari.p5datasave_230104040081_muna.ui.theme

import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.graphics.Color

// Brand colors
val Green = Color(0xFF0DBA66)
val Blue = Color(0xFF287BFF)
val Purple = Color(0xFF9B6BFF)
val Teal = Color(0xFF148846)
val Bg = Color(0xFFF6F9FC)
val OnBg = Color(0xFF0F172A)

val LightColors = lightColorScheme(
    primary = Blue,
    onPrimary = Color.White,
    secondary = Teal,
    onSecondary = Color.White,
    tertiary = Purple,
    background = Bg,
    onBackground = OnBg,
    surface = Color.White,
    onSurface = OnBg,
    surfaceVariant = Color(0xFFE8EEF5),
    onSurfaceVariant = Color(0xFF334155),
    outline = Color(0xFFCBD5E1)
)

val DarkColors = darkColorScheme(
    primary = Blue,
    onPrimary = Color.White,
    secondary = Teal,
    onSecondary = Color.White,
    tertiary = Purple,
    background = Color(0xFF0B1220),
    onBackground = Color(0xFFE5E7EB),
    surface = Color(0xFF101827),
    onSurface = Color(0xFFE5E7EB),
    surfaceVariant = Color(0xFF1F2937),
    onSurfaceVariant = Color(0xFFC7D2FE),
    outline = Color(0xFF475569)
)
