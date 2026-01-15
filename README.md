# Praktikum Mobile Programming - Modul 5: Menyimpan Data Sederhana

Proyek ini adalah hasil pengerjaan **Modul Praktikum #5 Mobile Programming** yang berfokus pada implementasi penyimpanan data sederhana pada Android menggunakan **SharedPreferences** dan **File Handling (Internal Storage)**.

Aplikasi ini dibangun menggunakan **Kotlin** dan **Jetpack Compose** dengan antarmuka Material Design 3.

## 👤 Identitas Mahasiswa

| Nama  | Muna Rahimatul 'Olya |
| :--- | :--- |
| **NIM** | **230104040081** |
| **Kelas** | **TI 23 B** |

## 📱 Fitur Utama

Aplikasi ini memiliki beberapa fitur utama yang terbagi dalam navigasi tab:

### 1. SharedPreferences (Data Saver)
Menyimpan data `Key-Value` sederhana untuk pengaturan pengguna:
- **User Profile**: Input dan simpan Nama & NIM.
- **Pengaturan**: Toggle "Remember Me" dan "Dark Mode".
- **Persistensi**: Data tetap tersimpan meskipun aplikasi ditutup.
- **Validasi**: Validasi input dasar sebelum penyimpanan.
- **Repository Pattern**: Menggunakan pemisahan logika penyimpanan untuk kode yang lebih bersih.

### 2. File Handling (Internal Storage)
Pengelolaan file teks di penyimpanan internal perangkat:
- **CRUD Operations**: Membuat (Create), Membaca (Read), Memperbarui (Update), dan Menghapus (Delete) catatan teks.
- **List File**: Menampilkan daftar file yang tersimpan secara *real-time*.
- **Dialog UI**: Antarmuka dialog pop-up untuk pemilihan file pada aksi *Read* dan *Delete*.
- **Note Management**: Form judul dan isi catatan dengan dukungan "New File" mode.

### 3. UI/UX Modern
- **Jetpack Compose & Material 3**: Desain antarmuka modern yang responsif dan konsisten.
- **Dark Mode Support**: Dukungan tema gelap yang terintegrasi dengan preferensi sistem maupun tombol toggle di aplikasi.
- **Navigation**: Menggunakan `Navigation Compose` dengan Bottom Bar untuk akses mudah ke halaman Home, SharedPrefs, Files, dan About.

## 🛠️ Teknologi yang Digunakan

- **Bahasa**: Kotlin
- **Framework UI**: Jetpack Compose (Material 3)
- **Navigasi**: Navigation Compose
- **Penyimpanan**:
    - `SharedPreferences` (untuk data kecil/settings)
    - `java.io.File` (untuk manajemen file teks internal)
- **IDE**: Android Studio

## 📸 Bukti Penerapan (Screenshots)

Berikut adalah tampilan antarmuka aplikasi dari hasil praktikum:

| Home Screen | SharedPreferences |
|:---:|:---:|
| <img src="evidence/home.jpeg" width="300" /> | <img src="evidence/sharedpreferences.jpeg" width="300" /> |
| **Halaman Utama** | **Form Data & Settings** |

| File Handling | About App |
|:---:|:---:|
| <img src="evidence/filehandling.jpeg" width="300" /> | <img src="evidence/about.jpeg" width="300" /> |
| **Manajemen File (I/O)** | **Informasi Aplikasi** |

---
*Dibuat sebagai tugas Praktikum Mobile Programming - TI 23 B.*