# 📱 UTS Mobile Programming - Profile & Preference App

<div align="center">

![Android](https://img.shields.io/badge/Android-3DDC84?style=for-the-badge&logo=android&logoColor=white)
![Kotlin](https://img.shields.io/badge/Kotlin-0095D5?style=for-the-badge&logo=kotlin&logoColor=white)
![Jetpack Compose](https://img.shields.io/badge/Jetpack%20Compose-4285F4?style=for-the-badge&logo=jetpack-compose&logoColor=white)

**Aplikasi Profile & Preference dengan Modern UI Design**

[Screenshots](#-screenshots) • [Features](#-features) • [Tech Stack](#-tech-stack) • [Installation](#-installation)

</div>

---

## 👨‍🎓 Informasi Mahasiswa

| Item | Detail |
|------|--------|
| **Nama** | Muhammad Nur Ihsan |
| **NIM** | 230104040214 |
| **Mata Kuliah** | Mobile Programming |
| **Tugas** | UTS - Profile & Preference App |
| **Package Name** | `id.antasari.uts_mp_230104040214` |

---

## 📋 Deskripsi Aplikasi

Aplikasi **Profile & Preference App** adalah aplikasi Android modern yang dibangun menggunakan **Jetpack Compose** dengan fitur utama:

- ✅ Input dan penyimpanan data profil pengguna
- ✅ Dark Mode dan Light Mode yang dinamis
- ✅ Persistent storage menggunakan SharedPreferences
- ✅ Navigasi multi-screen yang smooth
- ✅ UI design modern dengan gaya iOS-inspired
- ✅ Splash screen dengan animasi

---

## ✨ Features

### 🎨 UI/UX Design
- **Light Mode**: Tema Biru & Putih yang fresh dan clean
- **Dark Mode**: Tema Navy Blue & Hitam yang elegan
- **iOS-Style Interface**: Minimalis, modern, dan user-friendly
- **Smooth Animations**: Transisi yang halus antar screen

### 🔐 Data Management
- **SharedPreferences**: Penyimpanan data lokal yang persistent
- **Real-time Updates**: Perubahan tema langsung terlihat
- **Data Validation**: Input validation untuk semua form field

### 🧭 Navigation
- **4 Main Screens**:
    1. Splash Screen dengan animasi
    2. Profile Form Screen (Input data)
    3. Profile Summary Screen (Review & toggle dark mode)
    4. Saved Settings Screen (Data tersimpan)
- **Bonus Screen**: Data List Screen untuk melihat semua data

---

## 📸 Screenshots

### Light Mode
<div align="center">

| Splash Screen | Form Screen | Summary Screen | Settings Screen |
|:-------------:|:-----------:|:--------------:|:---------------:|
| <img src="screenshots/light_splash.png" alt="Splash Screen" width="200"/> | <img src="screenshots/light_form.png" alt="Form Screen" width="200"/> | <img src="screenshots/light_summary.png" alt="Summary Screen" width="200"/> | <img src="screenshots/light_settings.png" alt="Settings Screen" width="200"/> |

</div>

### Dark Mode
<div align="center">

| Splash Screen | Form Screen | Summary Screen | Settings Screen |
|:-------------:|:-----------:|:--------------:|:---------------:|
| <img src="screenshots/dark_splash.png" alt="Dark Splash" width="200"/> | <img src="screenshots/dark_form.png" alt="Dark Form" width="200"/> | <img src="screenshots/dark_summary.png" alt="Dark Summary" width="200"/> | <img src="screenshots/dark_settings.png" alt="Dark Settings" width="200"/> |

</div>

> **Catatan**: Tambahkan screenshot ke folder `screenshots/` di repository

---

## 🛠 Tech Stack

| Technology | Version | Purpose |
|------------|---------|---------|
| **Kotlin** | 1.9.10 | Programming Language |
| **Jetpack Compose** | 1.5.3 | Modern UI Toolkit |
| **Material Design 3** | Latest | UI Components |
| **Navigation Compose** | 2.7.5 | Screen Navigation |
| **SharedPreferences** | - | Data Persistence |
| **Android Gradle Plugin** | 8.1.4 | Build System |

---

## 📂 Project Structure
```
id.antasari.uts_mp_230104040214/
│
├── data/
│   └── ProfilePreferences.kt          # Data management & storage
│
├── navigation/
│   └── AppNavigation.kt               # Navigation graph & routes
│
├── ui/
│   ├── SplashScreen.kt                # Splash screen dengan animasi
│   ├── ProfileFormScreen.kt           # Form input profil
│   ├── ProfileSummaryScreen.kt        # Review profil & toggle dark mode
│   ├── SavedSettingsScreen.kt         # Display saved data
│   ├── DataListScreen.kt              # List view of all data
│   │
│   └── theme/
│       ├── Color.kt                   # Color palette definition
│       ├── Theme.kt                   # Theme configuration
│       ├── Type.kt                    # Typography styles
│       └── Shape.kt                   # Shape definitions
│
└── MainActivity.kt                     # Entry point & state management
```

---

## 🚀 Installation

### Prerequisites
- Android Studio Hedgehog | 2023.1.1 atau lebih baru
- JDK 17 atau lebih baru
- Android SDK (Min SDK: 24, Target SDK: 34)
- Gradle 8.x

### Steps

1. **Clone Repository**
```bash
   git clone https://github.com/YOUR_USERNAME/UTS_MP_Ihsan.git
   cd UTS_MP_Ihsan
```

2. **Open in Android Studio**
    - File → Open → Pilih folder project
    - Tunggu Gradle sync selesai

3. **Build Project**
```bash
   ./gradlew clean build
```

4. **Run Application**
    - Pilih emulator atau device fisik
    - Klik tombol Run ▶️ atau tekan `Shift + F10`

---

## 🎯 Fitur Implementasi UTS

### ✅ Kriteria Penilaian (Paket A - 70%)

| No | Kriteria | Status | Keterangan |
|----|----------|--------|------------|
| 1 | **Navigasi 3 Screen** | ✅ | Form → Summary → Settings |
| 2 | **Data Antar Screen** | ✅ | Menggunakan Navigation Arguments |
| 3 | **Data Persistence** | ✅ | SharedPreferences |
| 4 | **UI Rapi & Tema** | ✅ | Navy Blue theme (Dark Mode) |
| 5 | **Struktur Package** | ✅ | `id.antasari.uts_mp_230104040214` |

### 🌟 Fitur Bonus (+30%)

| Fitur Bonus | Status | Deskripsi |
|-------------|--------|-----------|
| **Dark Mode Toggle** | ✅ | Switch real-time dengan persistent storage |
| **Light Mode Theme** | ✅ | Biru & Putih yang elegant |
| **Splash Screen** | ✅ | Animasi iOS-style |
| **Data List Screen** | ✅ | Screen tambahan untuk lihat semua data |
| **iOS-Style UI** | ✅ | Modern minimalist design |
| **Form Validation** | ✅ | Input validation & disabled button |
| **Smooth Animations** | ✅ | Transisi & micro-interactions |

---

## 📱 Cara Menggunakan Aplikasi

### 1️⃣ Pertama Kali Buka App
- App akan menampilkan **Splash Screen** (2 detik)
- Otomatis redirect ke **Profile Form Screen**

### 2️⃣ Isi Data Profil
- Masukkan: Nama Lengkap, Kelas, Hobi
- Klik tombol **"Lanjutkan"** (aktif jika semua field terisi)
- Klik icon **List** di kanan atas untuk melihat data tersimpan

### 3️⃣ Review & Toggle Dark Mode
- Lihat ringkasan data yang diinput
- Toggle **"Mode Gelap"** untuk mengubah tema
- Klik **"Simpan ke Perangkat"**

### 4️⃣ Lihat Data Tersimpan
- Data profil ditampilkan lengkap
- Toggle dark mode juga tersedia di sini
- Klik **"Ubah Data Profil"** untuk edit

### 5️⃣ Persistent Data
- Tutup aplikasi
- Buka lagi → Data dan tema tetap tersimpan!


## 🧪 Testing

### Manual Testing Checklist

- [x] Splash screen muncul dan animasi berjalan
- [x] Form validation bekerja (button disabled jika field kosong)
- [x] Navigasi Form → Summary → Settings berjalan lancar
- [x] Data berhasil tersimpan di SharedPreferences
- [x] Toggle dark mode langsung mengubah tema
- [x] Data tetap ada setelah app ditutup dan dibuka kembali
- [x] Dark mode preference tersimpan
- [x] Semua screen responsive dan UI rapi
- [x] Back button navigation berfungsi dengan benar

---

## 🐛 Known Issues & Solutions

| Issue | Solution |
|-------|----------|
| Gradle sync gagal | Run `File → Invalidate Caches / Restart` |
| Dark mode tidak berubah | Pastikan semua file sudah di-update sesuai versi terbaru |
| Data tidak tersimpan | Cek permission di AndroidManifest.xml |
| Build error Kotlin version | Sync Gradle dan rebuild project |

---

## 📝 License

This project is created for educational purposes as part of UTS Mobile Programming course.
```
Copyright (c) 2024 Muhammad Nur Ihsan
Package: id.antasari.uts_mp_230104040214
```

---

## 📞 Contact

Jika ada pertanyaan atau issue, silakan hubungi:

- **Email**: [your-email@example.com](mailto:your-email@example.com)
- **GitHub**: [@your-username](https://github.com/your-username)
- **LinkedIn**: [Your Name](https://linkedin.com/in/your-profile)

---

<div align="center">

**⭐ Jangan lupa beri Star jika project ini membantu! ⭐**

Made with ❤️ using Jetpack Compose

</div>