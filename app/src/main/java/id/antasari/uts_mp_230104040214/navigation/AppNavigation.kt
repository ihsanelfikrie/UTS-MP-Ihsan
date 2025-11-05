package id.antasari.uts_mp_230104040214.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import id.antasari.uts_mp_230104040214.ui.*

/**
 * Sealed class untuk mendefinisikan rute navigasi
 */
sealed class Screen(val route: String) {
    object Splash : Screen("splash")
    object ProfileForm : Screen("form")

    object ProfileSummary : Screen("summary/{nama}/{kelas}/{hobi}") {
        fun createRoute(nama: String, kelas: String, hobi: String): String {
            return "summary/$nama/$kelas/$hobi"
        }
    }

    object SavedSettings : Screen("settings")
    object DataList : Screen("data_list")
}

/**
 * Composable utama untuk mengatur navigasi aplikasi
 */
@Composable
fun AppNavigation(
    isDarkMode: Boolean,
    onToggleDarkMode: (Boolean) -> Unit
) {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Screen.Splash.route
    ) {
        // Screen 0: Splash Screen
        composable(route = Screen.Splash.route) {
            SplashScreen {
                navController.navigate(Screen.ProfileForm.route) {
                    popUpTo(Screen.Splash.route) { inclusive = true }
                }
            }
        }

        // Screen 1: Form Profil (Halaman Input)
        composable(route = Screen.ProfileForm.route) {
            ProfileFormScreen(navController = navController)
        }

        // Screen 2: Ringkasan Profil (Halaman Review & Toggle)
        composable(
            route = Screen.ProfileSummary.route,
            arguments = listOf(
                navArgument("nama") { type = NavType.StringType },
                navArgument("kelas") { type = NavType.StringType },
                navArgument("hobi") { type = NavType.StringType }
            )
        ) { backStackEntry ->
            val nama = backStackEntry.arguments?.getString("nama") ?: ""
            val kelas = backStackEntry.arguments?.getString("kelas") ?: ""
            val hobi = backStackEntry.arguments?.getString("hobi") ?: ""

            ProfileSummaryScreen(
                navController = navController,
                nama = nama,
                kelas = kelas,
                hobi = hobi,
                isDarkMode = isDarkMode,
                onToggleDarkMode = onToggleDarkMode
            )
        }

        // Screen 3: Pengaturan Tersimpan (Halaman Data Tersimpan)
        composable(route = Screen.SavedSettings.route) {
            SavedSettingsScreen(
                navController = navController,
                isDarkMode = isDarkMode,
                onToggleDarkMode = onToggleDarkMode
            )
        }

        // Screen 4: Data List (Halaman Lihat Semua Data)
        composable(route = Screen.DataList.route) {
            DataListScreen(navController = navController)
        }
    }
}