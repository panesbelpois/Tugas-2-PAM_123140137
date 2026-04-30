# Tugas 2 Pengembangan Aplikasi Mobile (PAM)

**Nama:** Anisah Octa Rohila  
**NIM:** 123140137  
**Mata Kuliah:** Pengembangan Aplikasi Mobile (RB)

## Deskripsi Tugas

Repositori ini berisi implementasi tugas kuliah mata kuliah Pengembangan Aplikasi Mobile. 
Tugas mencakup pembuatan aplikasi mobile menggunakan teknologi terkait dan dokumentasi yang diperlukan. 

## Struktur Proyek

- `composeApp/` – kode sumber untuk aplikasi Compose Multiplatform (Android dan mungkin iOS).
- `gradle/` – konfigurasi dan wrapper Gradle.

## Cara Menjalankan

1. Pastikan telah menginstal Android Studio dan Gradle 7.
2. Buka proyek di Android Studio atau IDE lain yang mendukung Kotlin Multiplatform.
3. Jalankan modul `composeApp` untuk versi Android.

## Screenshot

Beberapa tampilan aplikasi`:

![Screenshot 1](screenshots/screenshot1.png)

![Screenshot 2](screenshots/screenshot2.png)

## 📊 Rubrik Penilaian

| Komponen | Bobot | Status | Catatan |
|----------|-------|--------|---------|
| Implementasi Flow | 25% | ✅ | Flow bersifat cold, emit dan collect digunakan dengan tepat di Repository dan ViewModel. |
| Penggunaan Operators | 20% | ✅ | Menggunakan `onEach`, `filter`, dan `map` secara langsung berantai di fungsi `observeNews()`. |
| StateFlow Implementation | 20% | ✅ | Memakai `MutableStateFlow` yang terekspos melalui `asStateFlow()` secara read-only. Modifikasi state aman dengan `update`. |
| Coroutines Usage | 20% | ✅ | Terdapat integrasi eksplisit `Dispatchers.Main` untuk pengelolaan state, serta `async(Dispatchers.IO)` dan `.await()` pada task background. |
| Kode dan Dokumentasi | 15% | ✅ | Kode bersih, arsitektur jelas, dan instruksi eksekusi di README sudah mencukupi. |

### ✅ Detail Checklist

#### Flow Implementation (25%)
- [x] Flow builder digunakan dengan benar
- [x] emit() dipanggil di dalam flow builder
- [x] collect() digunakan sebagai terminal operator
- [x] Flow bersifat cold

#### Operators (20%)
- [x] filter() untuk menyaring berita per kategori
- [x] map() untuk transform data ke format tampilan
- [x] onEach() sebagai side effect

#### StateFlow (20%)
- [x] MutableStateFlow menyimpan jumlah berita dibaca
- [x] Di-expose sebagai read-only StateFlow
- [x] State terupdate dengan benar

#### Coroutines (20%)
- [x] async/await untuk fetch detail berita
- [x] Dispatchers digunakan dengan tepat
- [x] Coroutine scope dikelola dengan benar

#### Kode dan Dokumentasi (15%)
- [x] Kode bersih dan mudah dibaca
- [x] README lengkap dengan cara menjalankan

### 🌟 Bonus
- [x] Unit test untuk Flow dan Coroutines
- [x] Error handling dengan .catch dan exception handling