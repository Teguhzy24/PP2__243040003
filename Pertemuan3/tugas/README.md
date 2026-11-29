# Tugas 3 - Input Data dan JTable

## 1. Identitas Tugas
- Mata Kuliah: Praktikum Pemrograman II
- Nama: Teguh Albab Darun
- NIM: 243040003
- Tugas: Aplikasi Inventaris Barang (Java Swing). Form input dan JTable yang datanya dikelola lewat TableModel.

## 2. Teknologi yang Digunakan
- Bahasa Pemrograman: Java
- GUI: Java Swing
- JDK: Java version "21.0.2"
- IDE: Visual Studio Code

## 3. Deskripsi Aplikasi
Aplikasi inventaris barang berbasis Java Swing. Setiap barang memiliki kode unik, nama,
kategori, jumlah, dan harga, dengan nilai persediaan (jumlah x harga) dihitung otomatis.
Objek Barang disimpan dalam List di memori dan disinkronkan ke TableModel. Tersedia
tombol Tambah, Ubah, Hapus (dengan konfirmasi), dan Bersihkan, serta pemilihan baris
tabel untuk mengisi form. Data hanya berada di memori, tidak disimpan ke berkas atau
basis data.

Berkas: `Barang.java` (data barang), `BarangTableModel.java` (TableModel),
`T03.java` (kelas utama).

## 4. Langkah Build dan Run
1. Pastikan JDK sudah terpasang di komputer.
2. Buka folder proyek T03_NIM menggunakan Visual Studio Code.
3. Pastikan ekstensi Java sudah terpasang.
4. Buka terminal (Terminal > New Terminal), lalu kompilasi semua berkas:
   `javac *.java`
5. Jalankan aplikasi: `java T03`
   (atau buka `T03.java` lalu klik Run di atas method `main`).

## 5. Pengujian
Pengujian dilakukan secara manual dengan menjalankan aplikasi dan mencoba berbagai input.

- Saat dibuka, tabel berisi 10 barang contoh dari 3 kategori.
- Tambah dengan data sah menambahkan baris baru, dan nilai persediaan terhitung otomatis.
- Klik baris tabel mengisi form dengan data baris tersebut, juga setelah tabel diurutkan.
- Ubah memperbarui data dan nilai persediaan pada tabel.
- Hapus meminta konfirmasi. Jika Yes, baris dihapus. Jika No, baris tetap ada.
- Kode kosong atau duplikat, jumlah atau harga negatif, dan jumlah atau harga bukan angka
  ditolak dengan pesan yang spesifik. Fokus pindah ke isian yang salah dan tabel tidak
  berubah.
- Ubah atau Hapus tanpa baris terpilih menampilkan pesan "Belum ada baris dipilih".
- Tombol Bersihkan mengosongkan form dan pilihan baris.
- Data tidak bertahan setelah aplikasi ditutup (tabel kembali ke 10 data contoh).