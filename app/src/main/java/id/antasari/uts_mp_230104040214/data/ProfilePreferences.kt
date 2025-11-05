package id.antasari.uts_mp_230104040214.data

import android.content.Context
import androidx.core.content.edit

/**
 * Data class untuk menampung data profil yang akan disimpan
 */
data class ProfileData(
    val nama: String = "",
    val kelas: String = "",
    val hobi: String = "",
    val isDarkMode: Boolean = false
)

/**
 * Object untuk mengelola penyimpanan dan pembacaan data profil
 * menggunakan SharedPreferences
 */
object ProfilePreferences {
    private const val PREFS_NAME = "profile_prefs"
    private const val KEY_NAMA = "nama"
    private const val KEY_KELAS = "kelas"
    private const val KEY_HOBI = "hobi"
    private const val KEY_DARK_MODE = "dark_mode"

    /**
     * Fungsi untuk menyimpan data profil ke SharedPreferences
     * @param context Context aplikasi
     * @param data Data profil yang akan disimpan
     */
    fun saveProfile(context: Context, data: ProfileData) {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        prefs.edit {
            putString(KEY_NAMA, data.nama)
            putString(KEY_KELAS, data.kelas)
            putString(KEY_HOBI, data.hobi)
            putBoolean(KEY_DARK_MODE, data.isDarkMode)
        }
    }

    /**
     * Fungsi untuk memuat data profil dari SharedPreferences
     * @param context Context aplikasi
     * @return ProfileData yang tersimpan atau data kosong jika belum ada
     */
    fun loadProfile(context: Context): ProfileData {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        return ProfileData(
            nama = prefs.getString(KEY_NAMA, "") ?: "",
            kelas = prefs.getString(KEY_KELAS, "") ?: "",
            hobi = prefs.getString(KEY_HOBI, "") ?: "",
            isDarkMode = prefs.getBoolean(KEY_DARK_MODE, false)
        )
    }

    /**
     * Fungsi untuk mengecek apakah sudah ada data tersimpan
     * @param context Context aplikasi
     * @return true jika sudah ada data, false jika belum
     */
    fun hasData(context: Context): Boolean {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        return prefs.contains(KEY_NAMA)
    }
}