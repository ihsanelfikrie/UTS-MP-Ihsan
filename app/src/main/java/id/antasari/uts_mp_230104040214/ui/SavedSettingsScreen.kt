package id.antasari.uts_mp_230104040214.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Info
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import id.antasari.uts_mp_230104040214.data.ProfileData
import id.antasari.uts_mp_230104040214.data.ProfilePreferences
import id.antasari.uts_mp_230104040214.navigation.Screen

/**
 * Screen 3: Pengaturan Tersimpan
 * Halaman untuk menampilkan data yang telah disimpan di SharedPreferences
 */
@Composable
fun SavedSettingsScreen(
    navController: NavController,
    isDarkMode: Boolean,
    onToggleDarkMode: (Boolean) -> Unit
) {
    val context = LocalContext.current

    // Cek apakah ada data tersimpan
    val hasData = ProfilePreferences.hasData(context)

    // Muat data jika tersedia
    val savedData = if (hasData) {
        ProfilePreferences.loadProfile(context)
    } else {
        null
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Pengaturan Tersimpan") },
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
                text = "Data Tersimpan",
                style = MaterialTheme.typography.h4,
                color = MaterialTheme.colors.onBackground
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Data profil yang tersimpan di perangkat",
                style = MaterialTheme.typography.body1,
                color = MaterialTheme.colors.onBackground.copy(alpha = 0.7f),
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(32.dp))

            if (savedData != null) {
                // Jika ada data, tampilkan

                // Icon Success
                Icon(
                    imageVector = Icons.Default.CheckCircle,
                    contentDescription = "Data Tersimpan",
                    tint = MaterialTheme.colors.primary,
                    modifier = Modifier.size(64.dp)
                )

                Spacer(modifier = Modifier.height(24.dp))

                // Card Data Profil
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
                        // Header Card
                        Text(
                            text = "Informasi Profil",
                            style = MaterialTheme.typography.h6,
                            color = MaterialTheme.colors.primary
                        )

                        Spacer(modifier = Modifier.height(16.dp))

                        // Data Nama
                        SavedDataRow(label = "Nama", value = savedData.nama)

                        Divider(
                            modifier = Modifier.padding(vertical = 12.dp),
                            color = MaterialTheme.colors.onSurface.copy(alpha = 0.2f)
                        )

                        // Data Kelas
                        SavedDataRow(label = "Kelas", value = savedData.kelas)

                        Divider(
                            modifier = Modifier.padding(vertical = 12.dp),
                            color = MaterialTheme.colors.onSurface.copy(alpha = 0.2f)
                        )

                        // Data Hobi
                        SavedDataRow(label = "Hobi", value = savedData.hobi)
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Card Toggle Dark Mode - Bisa diubah di sini juga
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
                            onCheckedChange = { newValue ->
                                onToggleDarkMode(newValue)
                                // Update ke SharedPreferences juga
                                val updatedData = savedData.copy(isDarkMode = newValue)
                                ProfilePreferences.saveProfile(context, updatedData)
                            },
                            colors = SwitchDefaults.colors(
                                checkedThumbColor = MaterialTheme.colors.primary,
                                checkedTrackColor = MaterialTheme.colors.primary.copy(alpha = 0.5f),
                                uncheckedThumbColor = MaterialTheme.colors.onSurface.copy(alpha = 0.4f),
                                uncheckedTrackColor = MaterialTheme.colors.onSurface.copy(alpha = 0.2f)
                            )
                        )
                    }
                }

                Spacer(modifier = Modifier.height(8.dp))

                // Info Card
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 8.dp),
                    backgroundColor = MaterialTheme.colors.primary.copy(alpha = 0.1f),
                    elevation = 0.dp,
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Row(
                        modifier = Modifier.padding(12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Default.Info,
                            contentDescription = "Info",
                            tint = MaterialTheme.colors.primary,
                            modifier = Modifier.size(20.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "Data tersimpan secara lokal di perangkat Anda",
                            style = MaterialTheme.typography.caption,
                            color = MaterialTheme.colors.onSurface.copy(alpha = 0.8f)
                        )
                    }
                }

            } else {
                // Jika belum ada data

                // Icon Info
                Icon(
                    imageVector = Icons.Default.Info,
                    contentDescription = "Belum Ada Data",
                    tint = MaterialTheme.colors.onBackground.copy(alpha = 0.4f),
                    modifier = Modifier.size(64.dp)
                )

                Spacer(modifier = Modifier.height(24.dp))

                // Pesan Kosong
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 8.dp),
                    backgroundColor = MaterialTheme.colors.surface,
                    elevation = 4.dp,
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(32.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = "Belum Ada Data",
                            style = MaterialTheme.typography.h6,
                            color = MaterialTheme.colors.onSurface
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        Text(
                            text = "Silakan isi profil terlebih dahulu untuk menyimpan data",
                            style = MaterialTheme.typography.body2,
                            color = MaterialTheme.colors.onSurface.copy(alpha = 0.6f),
                            textAlign = TextAlign.Center
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.weight(1f))

            // Tombol Kembali ke Form
            Button(
                onClick = {
                    navController.navigate(Screen.ProfileForm.route) {
                        popUpTo(Screen.ProfileForm.route) { inclusive = true }
                    }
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
                    text = if (savedData != null) "Ubah Data Profil" else "Isi Profil",
                    style = MaterialTheme.typography.button
                )
            }
        }
    }
}

/**
 * Composable helper untuk menampilkan row data yang tersimpan
 */
@Composable
fun SavedDataRow(label: String, value: String) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.body2,
            color = MaterialTheme.colors.onSurface.copy(alpha = 0.6f)
        )
        Text(
            text = value,
            style = MaterialTheme.typography.body1,
            color = MaterialTheme.colors.onSurface
        )
    }
}