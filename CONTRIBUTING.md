# 🤝 Panduan Kontribusi (Contributing to Quest-Log)

Terima kasih telah meluangkan waktu untuk berkontribusi pada **Quest-Log**! Kami menyambut hangat segala jenis kontribusi, mulai dari pelaporan *bug*, perbaikan, saran fitur baru, hingga peningkatan dokumentasi.

Berikut adalah panduan yang dapat Anda ikuti saat berkontribusi pada proyek ini.

## Bagaimana Cara Berkontribusi?

### 1. Melaporkan Bug (Bug Reports)
Jika Anda menemukan *bug* di aplikasi, bantu kami dengan cara membuka sebuah *issue* di repositori ini. Pastikan untuk mencantumkan hal-hal berikut:
- **Deskripsi Bug**: Jelaskan secara detail apa yang terjadi.
- **Langkah Reproduksi**: Tuliskan langkah-langkah yang diperlukan untuk memicu *bug* tersebut.
- **Ekspektasi vs Realita**: Jelaskan apa yang seharusnya terjadi dan apa yang justru terjadi.
- **Screenshot / Screen Record** (Opsional, sangat membantu).
- **Spesifikasi Perangkat**: Tipe *smartphone* / OS / Versi Android yang digunakan saat *bug* terjadi.

### 2. Mengusulkan Fitur (Feature Requests)
Apakah Anda memiliki ide menarik? Kami ingin mendengarnya!
Buka sebuah *issue* baru dengan label `enhancement` dan jelaskan:
- **Tujuan Fitur**: Masalah apa yang akan diselesaikan oleh fitur ini?
- **Rancangan / Usulan Solusi**: Bagaimana fitur ini akan beroperasi.

### 3. Mengirimkan Pull Request (PR)
Bagi yang ingin langsung menulis kode, ikuti alur kontribusi berikut ini:

1. **Fork Repositori**
   Klik tombol `Fork` di pojok kanan atas halaman repositori ini.

2. **Clone Repositori Fork Anda**
   ```bash
   git clone https://github.com/USERNAME_ANDA/Quest-Log.git
   ```

3. **Buat Branch Baru**
   Buat branch baru dari `main` dengan nama yang deskriptif. Format nama branch yang disarankan:
   - Fitur baru: `feature/nama-fitur`
   - Perbaikan bug: `bugfix/nama-bug`
   - Dokumentasi: `docs/perbaikan-readme`
   ```bash
   git checkout -b feature/tambah-notifikasi
   ```

4. **Kembangkan dan Uji (Develop & Test)**
   - Buat perubahan Anda.
   - Pastikan kode Anda rapi dan jika perlu tambahkan komentar pada fungsi yang rumit.
   - Lakukan tes (jalankan di emulator/device nyata) untuk memastikan perubahan berjalan baik dan tidak merusak fitur lain.

5. **Lakukan Commit**
   Tuliskan pesan commit yang singkat, padat, dan jelas.
   ```bash
   git add .
   git commit -m "feat: Menambahkan notifikasi ketika deadline Quest sudah dekat"
   ```
   > *(Sangat disarankan mengikuti gaya *Conventional Commits* seperti `feat:`, `fix:`, `docs:`, dll.)*

6. **Push ke Fork Anda**
   ```bash
   git push origin feature/tambah-notifikasi
   ```

7. **Buka Pull Request**
   Kembali ke halaman repository *original* (ini) di GitHub. Anda akan melihat tombol untuk melakukan **Compare & pull request**. Berikan penjelasan lengkap tentang apa saja yang telah Anda modifikasi.

## Konvensi Kode (Coding Style)
- Proyek ini menggunakan **Kotlin**. Harap ikuti konvensi standar Kotlin (*Kotlin Style Guide*).
- Hindari penambahan library (dependensi) besar yang tidak esensial. Jika memang membutuhkan library baru, harap diskusikan dahulu melalui Issue.
- Pastikan tidak ada pesan log berlebih (seperti `Log.d` atau `println`) pada *production code* Anda.

Terima kasih karena Anda ikut menjadikan Quest-Log menjadi aplikasi manajemen tugas yang lebih baik! 🚀
