package id.antasari.uts_mp_230104040214.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import id.antasari.uts_mp_230104040214.data.ProfileData
import id.antasari.uts_mp_230104040214.data.ProfilePreferences
import id.antasari.uts_mp_230104040214.navigation.Screen

/**
 * Screen 2: Ringkasan Profil
 * Halaman untuk menampilkan ringkasan data dan pengaturan dark mode
 */
@Composable
fun ProfileSummaryScreen(
    navController: NavController,
    nama: String,
    kelas: String,
    hobi: String,
    isDarkMode: Boolean,
    onToggleDarkMode: (Boolean) -> Unit
) {
    val context = LocalContext.current

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Ringkasan Profil") },
                backgroundColor = MaterialTheme.colors.surface,
                contentColor = MaterialTheme.colors.onSurface
            )
        },
        backgroundColor = MaterialTheme.colors.background
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Judul
            Text(
                text = "Review Data Anda",
                style = MaterialTheme.typography.h4,
                color = MaterialTheme.colors.onBackground
            )

            Spacer(modifier = Modifier.height(32.dp))

            // Card untuk menampilkan data profil
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp),
                backgroundColor = MaterialTheme.colors.surface,
                elevation = 4.dp,
                shape = RoundedCornerShape(12.dp)
            ) {
                Column(
                    modifier = Modifier.padding(20.dp)
                ) {
                    // Data Nama
                    ProfileDataRow(label = "Nama", value = nama)

                    Divider(
                        modifier = Modifier.padding(vertical = 12.dp),
                        color = MaterialTheme.colors.onSurface.copy(alpha = 0.2f)
                    )

                    // Data Kelas
                    ProfileDataRow(label = "Kelas", value = kelas)

                    Divider(
                        modifier = Modifier.padding(vertical = 12.dp),
                        color = MaterialTheme.colors.onSurface.copy(alpha = 0.2f)
                    )

                    // Data Hobi
                    ProfileDataRow(label = "Hobi", value = hobi)
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Card untuk pengaturan Dark Mode
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp),
                backgroundColor = MaterialTheme.colors.surface,
                elevation = 4.dp,
                shape = RoundedCornerShape(12.dp)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(20.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "Mode Gelap",
                            style = MaterialTheme.typography.body1,
                            color = MaterialTheme.colors.onSurface
                        )
                        Text(
                            text = if (isDarkMode) "Aktif" else "Tidak Aktif",
                            style = MaterialTheme.typography.caption,
                            color = MaterialTheme.colors.onSurface.copy(alpha = 0.6f)
                        )
                    }

                    Switch(
                        checked = isDarkMode,
                        onCheckedChange = onToggleDarkMode,
                        colors = SwitchDefaults.colors(
                            checkedThumbColor = MaterialTheme.colors.primary,
                            checkedTrackColor = MaterialTheme.colors.primary.copy(alpha = 0.5f),
                            uncheckedThumbColor = MaterialTheme.colors.onSurface.copy(alpha = 0.4f),
                            uncheckedTrackColor = MaterialTheme.colors.onSurface.copy(alpha = 0.2f)
                        )
                    )
                }
            }

            Spacer(modifier = Modifier.weight(1f))

            // Tombol Simpan ke Perangkat
            Button(
                onClick = {
                    // Simpan data ke SharedPreferences
                    val dataToSave = ProfileData(
                        nama = nama,
                        kelas = kelas,
                        hobi = hobi,
                        isDarkMode = isDarkMode
                    )
                    ProfilePreferences.saveProfile(context, dataToSave)

                    // Navigasi ke Screen 3
                    navController.navigate(Screen.SavedSettings.route)
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp),
                colors = ButtonDefaults.buttonColors(
                    backgroundColor = MaterialTheme.colors.primary,
                    contentColor = MaterialTheme.colors.onPrimary
                )
            ) {
                Text(
                    text = "Simpan ke Perangkat",
                    style = MaterialTheme.typography.button
                )
            }
        }
    }
}

/**
 * Composable helper untuk menampilkan row data profil
 */
@Composable
fun ProfileDataRow(label: String, value: String) {
    Column {
        Text(
            text = label,
            style = MaterialTheme.typography.caption,
            color = MaterialTheme.colors.onSurface.copy(alpha = 0.6f)
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = value,
            style = MaterialTheme.typography.body1,
            color = MaterialTheme.colors.onSurface
        )
    }
}