<div align="center">
  
# ⚔️ Quest-Log

**Quest-Log** adalah aplikasi manajemen tugas (To-Do List) berbasis Android yang mengimplementasikan metode **Matriks Eisenhower (Eisenhower Matrix)**. Aplikasi ini dirancang untuk membantu Anda mengelola, mengategorikan, dan menyelesaikan "Quest" (tugas harian) Anda dengan tingkat prioritas yang terstruktur.

[![Kotlin](https://img.shields.io/badge/Kotlin-B125EA?style=for-the-badge&logo=kotlin&logoColor=white)](https://kotlinlang.org/)
[![Android](https://img.shields.io/badge/Android-3DDC84?style=for-the-badge&logo=android&logoColor=white)](https://developer.android.com/)
[![License: MIT](https://img.shields.io/badge/License-MIT-yellow.svg?style=for-the-badge)](https://opensource.org/licenses/MIT)

</div>

---

## ✨ Fitur Utama

- 📝 **Pencatatan Quest**: Tambahkan tugas baru lengkap dengan Judul dan *Deadline* (Tenggat Waktu).
- 🎯 **Sistem Prioritas (Matriks Eisenhower)**: Kategorikan Quest Anda ke dalam 4 kuadran:
  - 🔴 **Q1 (Penting & Mendesak)** - *Do First!*
  - 🟡 **Q2 (Penting & Tidak Mendesak)** - *Schedule it.*
  - 🔵 **Q3 (Tidak Penting & Mendesak)** - *Delegate / Limit it.*
  - ⚪ **Q4 (Tidak Penting & Tidak Mendesak)** - *Eliminate.*
- 🧠 **Pengurutan Cerdas (Smart Sorting)**: Quest secara otomatis diurutkan dari prioritas tertinggi (Q1 hingga Q4). Jika terdapat kesamaan prioritas, sistem akan memprioritaskan tenggat waktu (*deadline*) yang paling dekat menggunakan *Priority Queue* dan *Custom Comparator*.
- 💾 **Penyimpanan Lokal (Persistent Storage)**: Semua Quest yang Anda catat tidak akan hilang saat aplikasi ditutup berkat integrasi `SharedPreferences` dan `Gson`.
- 🗑️ **Hapus Quest**: Selesaikan misi Anda dan hapus dari daftar (Log) cukup dengan satu tombol.
- 🎨 **Antarmuka Interaktif**: Desain intuitif menggunakan `RecyclerView` untuk menampilkan daftar tugas dengan lancar.

## 🛠️ Teknologi yang Digunakan

Proyek ini dibangun menggunakan teknologi dan library Android modern:
- **Bahasa**: [Kotlin](https://kotlinlang.org/)
- **Arsitektur UI**: Android View System (XML Layouts)
- **Komponen Utama**:
  - `RecyclerView` (Menampilkan list Quest yang efisien)
  - `PriorityQueue` (Algoritma pengurutan cerdas antrean Quest)
  - `SharedPreferences` (Penyimpanan data lokal sederhana)
  - `Gson` (Serialisasi dan deserialisasi objek Kotlin ke JSON)
- **Minimum SDK**: 24 (Android 7.0 Nougat)
- **Target SDK**: 36

## 📸 Tangkapan Layar (Screenshots)

> *(Tambahkan tangkapan layar aplikasi Anda di sini. Anda dapat menyimpan gambar di folder `/assets` atau mengunggahnya langsung ke GitHub).*

| Halaman Utama | Tambah Quest | Daftar Prioritas |
| :---: | :---: | :---: |
| `<Gambar 1>` | `<Gambar 2>` | `<Gambar 3>` |

## 🚀 Cara Menjalankan Proyek Secara Lokal

Jika Anda ingin mencoba menjalankan atau memodifikasi kode dari aplikasi ini, ikuti langkah-langkah berikut:

1. **Clone repository ini:**
   ```bash
   git clone https://github.com/NoobU-git/Quest-Log.git
   ```
2. **Buka proyek menggunakan Android Studio.**
3. Tunggu hingga proses *Sync Gradle* selesai.
4. **Jalankan Aplikasi:**
   Hubungkan perangkat Android fisik atau gunakan Emulator, lalu klik tombol ▶️ **Run** (atau `Shift + F10`) di Android Studio.

## 📂 Struktur Kode Penting

- `MainActivity.kt`: Menangani logika antarmuka utama (menambah quest, inisialisasi list, dan menyimpan/memuat data).
- `Quest.kt`: *Data class* yang merepresentasikan model dari sebuah tugas.
- `QuestAdapter.kt`: Adapter yang menjembatani data daftar Quest dengan tampilan pada `RecyclerView`.
- `QuestComparator.kt`: Logika algoritma kustom yang mengklasifikasikan skor prioritas berdasarkan Matriks Eisenhower lalu membandingkan *deadline*.

## 🤝 Kontribusi (Contributing)

Kontribusi sangat diterima! Jika Anda menemukan *bug*, memiliki saran fitur tambahan, atau ingin melakukan optimasi:
1. *Fork* repository ini.
2. Buat *branch* fitur Anda (`git checkout -b feature/FiturKerenAnda`).
3. Lakukan *commit* perubahan Anda (`git commit -m 'Menambahkan Fitur Keren'`).
4. *Push* ke branch tersebut (`git push origin feature/FiturKerenAnda`).
5. Buka sebuah **Pull Request**.

## 📄 Lisensi

Proyek ini didistribusikan di bawah lisensi MIT. Lihat file `LICENSE` (jika ada) untuk informasi lebih lanjut.

---
<div align="center">
  Dibuat dengan ❤️ oleh <a href="https://github.com/NoobU-git">NoobU</a>
</div>
