package id.antasari.uts_mp_230104040214

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Surface
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import id.antasari.uts_mp_230104040214.data.ProfilePreferences
import id.antasari.uts_mp_230104040214.navigation.AppNavigation
import id.antasari.uts_mp_230104040214.ui.theme.UTS_MP_IhsanTheme

/**
 * MainActivity - Entry point aplikasi
 * UTS Mobile Programming - Profile & Preference App
 *
 * Nama: Ihsan
 * NIM: 230104040214
 * Package: id.antasari.uts_mp_230104040214
 */
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            val context = LocalContext.current

            // State untuk dark mode yang bisa berubah secara real-time
            var isDarkMode by remember {
                mutableStateOf(ProfilePreferences.loadProfile(context).isDarkMode)
            }

            // Terapkan tema dengan state yang dinamis
            UTS_MP_IhsanTheme(darkTheme = isDarkMode) {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colors.background
                ) {
                    // Pass state dan callback ke Navigation
                    AppNavigation(
                        isDarkMode = isDarkMode,
                        onToggleDarkMode = { newValue ->
                            isDarkMode = newValue
                        }
                    )
                }
            }
        }
    }
}