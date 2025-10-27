# Sistem Pengaduan Masyarakat (Versi Setelah Refactoring)

## Deskripsi
Program ini merupakan versi **setelah refactoring** dari sistem pengaduan masyarakat sederhana berbasis **Java Console**.  
Aplikasi ini memungkinkan pengguna untuk:
- Mengajukan laporan pengaduan.
- Melihat daftar laporan beserta statusnya.

Refactoring dilakukan untuk meningkatkan **struktur kode**, **readability**, dan **pemisahan tanggung jawab antar kelas**.

---

### Penjelasan File
- **DataUmum.java**  
  Berisi atribut umum (`nama`, `isi`) yang digunakan oleh kelas `Laporan`.
- **Laporan (inner class)**  
  Menyimpan data laporan yang terdiri dari nama pelapor, isi laporan, dan status laporan.
- **PengaduanMasyarakat.java**  
  Kelas utama yang menjalankan logika program (menu interaktif, input user, dan pengelolaan data laporan).

---

## Fitur Program

| No | Fitur | Deskripsi |
|----|--------|-----------|
| 1 | Ajukan Laporan | Pengguna dapat menambahkan laporan baru dengan nama dan isi laporan. |
| 2 | Cek Daftar Laporan | Menampilkan semua laporan yang telah dibuat beserta statusnya. |
| 3 | Keluar | Menutup program. |

---

## Refactoring yang Dilakukan
1. **Ekstraksi superclass (`DataUmum`)**  
   → Untuk menampung atribut umum (`nama`, `isi`) agar mudah digunakan kembali.

2. **Enkapsulasi atribut (`private` + getter/setter)**  
   → Melindungi data dan menjaga prinsip OOP.

3. **Pemisahan metode (modularisasi)**  
   → Fungsi utama dibagi ke dalam metode kecil:
    - `tampilkanMenu()`
    - `ajukanLaporan()`
    - `cekStatusLaporan()`

4. **Penggunaan konstanta (`public static final int BARU`)**  
   → Menghindari penggunaan “magic number”.

5. **Validasi dan pesan user-friendly**  
   → Menambahkan notifikasi saat daftar laporan kosong.

6. **Struktur kode lebih rapi dan mudah diperluas**  
   → Memudahkan pengembangan fitur baru (misalnya ubah status laporan).

---

## Cara Menjalankan Program

1. Buka terminal di folder proyek.
2. Jalankan perintah berikut:

```bash
javac After/*.java
java After.PengaduanMasyarakat
```

## Contoh Output
=== Sistem Pengaduan Masyarakat ===
1. Ajukan Laporan
2. Cek Daftar Laporan
3. Keluar
Pilih menu: 1
Masukkan nama anda: Azzam
Masukkan isi laporan: Jalan rusak di depan rumah
Laporan berhasil diajukan!

=== Sistem Pengaduan Masyarakat ===
1. Ajukan Laporan
2. Cek Daftar Laporan
3. Keluar
Pilih menu: 2

=== Daftar Laporan ===
[0] Nama: Azzam | Isi: Jalan rusak di depan rumah | Status: 0
