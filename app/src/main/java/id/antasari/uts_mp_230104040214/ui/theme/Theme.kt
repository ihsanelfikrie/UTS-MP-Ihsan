package id.antasari.uts_mp_230104040214.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material.MaterialTheme
import androidx.compose.material.darkColors
import androidx.compose.material.lightColors
import androidx.compose.runtime.Composable

// Tema Dark (Navy Blue + Hitam)
private val DarkColorPalette = darkColors(
    primary = AccentCyan,           // Tombol/Aksen - Cyan terang
    primaryVariant = AccentCyan,
    secondary = AccentCyan,
    background = NavyBlue,          // Background - Navy gelap
    surface = DarkSlate,            // Card/Input - Slate gelap
    onPrimary = NavyBlue,           // Teks di tombol
    onSecondary = NavyBlue,
    onBackground = LightText,       // Teks putih di background
    onSurface = LightText           // Teks putih di surface
)

// Tema Light (Biru + Putih)
private val LightColorPalette = lightColors(
    primary = LightBlue,            // Tombol/Aksen - Biru terang
    primaryVariant = LightBlueVariant,
    secondary = LightBlue,
    background = LightBackground,   // Background - Putih
    surface = LightSurface,         // Card/Input - Abu sangat terang
    onPrimary = LightText,          // Teks putih di tombol
    onSecondary = LightText,
    onBackground = DarkText,        // Teks gelap di background
    onSurface = DarkText            // Teks gelap di surface
)

@Composable
fun UTS_MP_IhsanTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    // Gunakan tema sesuai dengan parameter darkTheme
    val colors = if (darkTheme) {
        DarkColorPalette
    } else {
        LightColorPalette
    }

    MaterialTheme(
        colors = colors,
        typography = Typography,
        shapes = Shapes,
        content = content
    )
}