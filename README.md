# Java Project: Program Toko Buah dan Toko Kue

Repositori ini berisi kumpulan proyek yang mendokumentasikan tahapan implementasi materi perkuliahan, dimulai dari dasar logika pemrograman menggunakan studi kasus "Toko Buah", hingga pengembangan proyek mandiri berupa aplikasi GUI dengan studi kasus "Toko Kue".

## 📂 Struktur dan Tahapan Proyek

Repositori ini dibagi menjadi 7 folder utama sesuai dengan urutan materi yang dipelajari:

### Bagian 1: Studi Kasus Toko Buah (Tugas Terpandu)
Pada bagian ini, program dibangun menggunakan antarmuka *Command Line Interface* (CLI) untuk mempraktikkan fundamental Java.
* **[01_CLI_Buah_Dasar](01_CLI_Buah_Dasar/):** Implementasi sekuensial dasar. Program menerima input kode buah, lalu menghitung harga dan diskon untuk satu kali transaksi.
* **[02_CLI_Buah_Looping](02_CLI_Buah_Looping/):** Penambahan fungsi *looping* (perulangan) agar program dapat memproses banyak transaksi berturut-turut (opsi Y/T) dan menghitung total keseluruhan.
* **[03_CLI_Buah_Array](03_CLI_Buah_Array/):** Penggunaan struktur data *Array* untuk menyimpan setiap riwayat transaksi di memori, yang kemudian dicetak secara bersamaan di akhir program.
* **[04_CLI_Buah_String_Parsing](04_CLI_Buah_String_Parsing/):** Implementasi fungsi manipulasi *String* untuk memecah (*parsing*) input kode (misal: `Ag-A` atau `Jr-B`) menjadi kategori ukuran dan harga yang sesuai.
* **[05_CLI_Buah_Database](05_CLI_Buah_Database/):** Transisi pengerjaan ke IDE NetBeans. Program CLI mulai dihubungkan dengan *database* MySQL menggunakan JDBC untuk menampilkan data secara dinamis.

### Bagian 2: Studi Kasus Toko Kue (Tugas Mandiri)
Pada bagian ini, materi diimplementasikan ulang ke dalam tema proyek baru yang dipilih sendiri.
* **[06_CLI_TokoKue](06_CLI_TokoKue/):** Pembuatan ulang program toko menggunakan CLI dengan fitur lengkap: Tambah, Tampil, Edit, Hapus, Cari, dan Riwayat. Kode disusun lebih rapi menggunakan *package* `tokokue`.
* **[07_GUI_TokoKue_Final](07_GUI_TokoKue_Final/):** Bentuk akhir aplikasi menggunakan antarmuka grafis (GUI) Java Swing. Program sudah terhubung sepenuhnya dengan *database* untuk proses manipulasi data kue.

## 📸 Tampilan Aplikasi (GUI Toko Kue)
*(Tambahkan screenshot aplikasi GUI di sini saat dijalankan)*
![Tampilan GUI](07_GUI_TokoKue_Final/src/assets/screenshot_aplikasi.png)

## 🛠️ Teknologi yang Digunakan
* **Bahasa:** Java (JDK 11+)
* **GUI:** Java Swing
* **Database:** MySQL
* **Koneksi:** JDBC Driver (MySQL Connector)
* **IDE:** VS Code & NetBeans IDE 19

## ⚙️ Cara Menjalankan Program
1. *Clone* repositori ini ke komputer lokal.
2. Siapkan *database* MySQL (misalnya melalui XAMPP).
3. Lakukan *import* file `database/tokokue.sql` dan `database/tokobuah.sql` (jika ingin mencoba versi CLI).
4. Untuk menjalankan versi final, buka folder `07_GUI_TokoKue_Final` menggunakan NetBeans.
5. Pastikan *library* JDBC MySQL sudah ditambahkan ke dalam *project*.
6. Jalankan file utama (`TokoKueGUI.java`).