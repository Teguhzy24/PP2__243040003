# Tugas 2 - Event Handling, Validasi, dan Navigasi

## 1. Identitas Tugas
- Mata Kuliah: Praktikum Pemrograman II
- Nama: Teguh Albab Darun
- NIM: 243040003
- Tugas: Aplikasi Pendaftaran Kegiatan (Java Swing). Satu jendela dengan tiga halaman (Form, Ringkasan, Bantuan) yang berpindah memakai CardLayout.

## 2. Teknologi yang Digunakan
- Bahasa Pemrograman: Java
- GUI: Java Swing
- JDK: Java version "21.0.2"
- IDE: Visual Studio Code

## 3. Deskripsi Aplikasi
Formulir pendaftaran kegiatan berbasis Java Swing. Satu jendela dengan tiga halaman
(Form, Ringkasan, Bantuan) yang berpindah memakai CardLayout. Data diperiksa sebelum
ditampilkan sebagai ringkasan. Data hanya berada di memori, tidak disimpan ke berkas.

## 4. Langkah Build dan Run
1. Pastikan JDK sudah terpasang di komputer.
2. Buka folder proyek menggunakan Visual Studio Code.
3. Pastikan ekstensi Java sudah terpasang.
4. Buka file utama aplikasi Java Pendaftaran Kegiatan (Java Swing). Satu jendela dengan tiga halaman (Form, Ringkasan, Bantuan) yang berpindah memakai CardLayout..
5. Jalankan aplikasi menggunakan tombol Run atau perintah Java yang sesuai dengan struktur proyek.

## 5 Pengujian
Pengujian dilakukan secara manual dengan menjalankan aplikasi dan mencoba berbagai input.

- Data sah (nama, email, umur 15-100, kegiatan dipilih) menampilkan halaman Ringkasan.
- Nama kosong, email tidak sesuai format, umur bukan angka atau di luar 15-100, dan
  kegiatan yang belum dipilih ditolak dengan pesan yang spesifik. Fokus pindah ke isian
  yang salah, isian lain tidak dihapus, dan aplikasi tetap di halaman Form.
- Tombol Kembali mempertahankan isian, dan Ringkasan mengikuti data yang diubah.
- Tombol Reset mengosongkan form.
- Tombol Keluar menampilkan konfirmasi jika ada perubahan yang belum disimpan. Jika
  dibatalkan, aplikasi tetap berjalan.