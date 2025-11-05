package id.antasari.uts_mp_230104040214.ui

import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay

/**
 * Splash Screen dengan animasi iOS-style
 * Tampil 2 detik lalu auto ke halaman utama
 */
@Composable
fun SplashScreen(onTimeout: () -> Unit) {
    // Animasi scale (zoom in)
    val scale = remember { Animatable(0f) }

    LaunchedEffect(key1 = true) {
        scale.animateTo(
            targetValue = 1f,
            animationSpec = tween(
                durationMillis = 800,
                easing = FastOutSlowInEasing
            )
        )
        delay(1500) // Splash screen tampil 2 detik total
        onTimeout()
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colors.primary),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.scale(scale.value)
        ) {
            // Judul Utama
            Text(
                text = "UTS",
                style = MaterialTheme.typography.h3.copy(
                    fontWeight = FontWeight.Bold,
                    fontSize = 56.sp,
                    letterSpacing = 2.sp
                ),
                color = MaterialTheme.colors.onPrimary
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Nama Mahasiswa
            Text(
                text = "Muhammad Nur Ihsan",
                style = MaterialTheme.typography.h5.copy(
                    fontWeight = FontWeight.Medium,
                    fontSize = 24.sp
                ),
                color = MaterialTheme.colors.onPrimary.copy(alpha = 0.9f)
            )

            Spacer(modifier = Modifier.height(8.dp))

            // Subtitle
            Text(
                text = "Mobile Programming",
                style = MaterialTheme.typography.body1.copy(
                    fontWeight = FontWeight.Normal,
                    fontSize = 16.sp
                ),
                color = MaterialTheme.colors.onPrimary.copy(alpha = 0.7f)
            )
        }
    }
}