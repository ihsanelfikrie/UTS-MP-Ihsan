package id.antasari.uts_mp_230104040214.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.List
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import id.antasari.uts_mp_230104040214.navigation.Screen

/**
 * Screen 1: Form Profil - iOS Style
 * Halaman untuk input data nama, kelas, dan hobi
 */
@Composable
fun ProfileFormScreen(navController: NavController) {
    var nama by remember { mutableStateOf("") }
    var kelas by remember { mutableStateOf("") }
    var hobi by remember { mutableStateOf("") }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        "Profil Saya",
                        fontWeight = FontWeight.SemiBold
                    )
                },
                backgroundColor = MaterialTheme.colors.surface,
                contentColor = MaterialTheme.colors.onSurface,
                elevation = 0.dp,
                actions = {
                    IconButton(onClick = {
                        navController.navigate(Screen.DataList.route)
                    }) {
                        Icon(
                            imageVector = Icons.Default.List,
                            contentDescription = "Lihat Data",
                            tint = MaterialTheme.colors.primary
                        )
                    }
                }
            )
        },
        backgroundColor = MaterialTheme.colors.background
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(24.dp))

            // Header
            Text(
                text = "Buat Profil Anda",
                style = MaterialTheme.typography.h4,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colors.onBackground
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Isi data di bawah ini untuk melanjutkan",
                style = MaterialTheme.typography.body2,
                color = MaterialTheme.colors.onBackground.copy(alpha = 0.6f)
            )

            Spacer(modifier = Modifier.height(32.dp))

            // Input Fields dengan iOS Style
            Card(
                modifier = Modifier.fillMaxWidth(),
                backgroundColor = MaterialTheme.colors.surface,
                shape = RoundedCornerShape(16.dp),
                elevation = 2.dp
            ) {
                Column(modifier = Modifier.padding(20.dp)) {
                    IOSStyleTextField(
                        value = nama,
                        onValueChange = { nama = it },
                        label = "Nama Lengkap",
                        placeholder = "Masukkan nama lengkap"
                    )

                    Divider(
                        modifier = Modifier.padding(vertical = 16.dp),
                        color = MaterialTheme.colors.onSurface.copy(alpha = 0.1f)
                    )

                    IOSStyleTextField(
                        value = kelas,
                        onValueChange = { kelas = it },
                        label = "Kelas",
                        placeholder = "Contoh: 5A, 6B"
                    )

                    Divider(
                        modifier = Modifier.padding(vertical = 16.dp),
                        color = MaterialTheme.colors.onSurface.copy(alpha = 0.1f)
                    )

                    IOSStyleTextField(
                        value = hobi,
                        onValueChange = { hobi = it },
                        label = "Hobi",
                        placeholder = "Masukkan hobi Anda"
                    )
                }
            }

            Spacer(modifier = Modifier.weight(1f))

            // Info Text
            if (nama.isBlank() || kelas.isBlank() || hobi.isBlank()) {
                Text(
                    text = "Mohon isi semua field untuk melanjutkan",
                    style = MaterialTheme.typography.caption,
                    color = MaterialTheme.colors.primary,
                    modifier = Modifier.padding(bottom = 12.dp)
                )
            }

            // Button iOS Style
            Button(
                onClick = {
                    if (nama.isNotBlank() && kelas.isNotBlank() && hobi.isNotBlank()) {
                        navController.navigate(
                            Screen.ProfileSummary.createRoute(nama, kelas, hobi)
                        )
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                colors = ButtonDefaults.buttonColors(
                    backgroundColor = MaterialTheme.colors.primary,
                    disabledBackgroundColor = MaterialTheme.colors.primary.copy(alpha = 0.3f)
                ),
                shape = RoundedCornerShape(16.dp),
                enabled = nama.isNotBlank() && kelas.isNotBlank() && hobi.isNotBlank(),
                elevation = ButtonDefaults.elevation(
                    defaultElevation = 0.dp,
                    pressedElevation = 2.dp
                )
            ) {
                Text(
                    text = "Lanjutkan",
                    style = MaterialTheme.typography.button,
                    fontWeight = FontWeight.SemiBold,
                    color = MaterialTheme.colors.onPrimary
                )
            }

            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}

/**
 * TextField dengan gaya iOS - Minimalis tanpa border
 */
@Composable
fun IOSStyleTextField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    placeholder: String
) {
    Column {
        Text(
            text = label,
            style = MaterialTheme.typography.caption,
            fontWeight = FontWeight.Medium,
            color = MaterialTheme.colors.onSurface.copy(alpha = 0.6f)
        )
        Spacer(modifier = Modifier.height(8.dp))
        TextField(
            value = value,
            onValueChange = onValueChange,
            placeholder = {
                Text(
                    placeholder,
                    color = MaterialTheme.colors.onSurface.copy(alpha = 0.4f)
                )
            },
            modifier = Modifier.fillMaxWidth(),
            colors = TextFieldDefaults.textFieldColors(
                textColor = MaterialTheme.colors.onSurface,
                backgroundColor = MaterialTheme.colors.surface,
                cursorColor = MaterialTheme.colors.primary,
                focusedIndicatorColor = MaterialTheme.colors.surface,
                unfocusedIndicatorColor = MaterialTheme.colors.surface,
                disabledIndicatorColor = MaterialTheme.colors.surface
            ),
            singleLine = true
        )
    }
}