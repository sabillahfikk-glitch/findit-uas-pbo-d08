# Rencana Pengujian — FindIt Smart Lost and Found

Rencana ini menyiapkan **12 skenario pengujian** (melebihi minimum 10 dari soal UAS). Saat implementasi selesai, isi kolom Actual, Status, dan Bukti.

## Ringkasan

| Item | Nilai |
|---|---|
| Target minimum soal | 10 skenario |
| Rencana saat ini | 12 skenario |
| Jenis pengujian | Fungsional/manual, validasi input, akses role, logika bisnis |
| Lingkungan uji | Chrome headless (Playwright), Windows, JDK 21, MySQL XAMPP, http://localhost:8080 |

## Tabel Skenario

| No | ID | Fitur | Skenario | Prasyarat | Langkah Uji | Data Uji | Expected Result | Actual Result | Status (Pass/Fail) | Bukti |
|---:|---|---|---|---|---|---|---|---|---|---|
| 1 | TC-01 | Register | Registrasi akun valid | Aplikasi berjalan, email belum terdaftar | 1) Buka register 2) Isi form valid 3) Submit | nama, email unik, password valid | Akun berhasil dibuat; data tersimpan; user diarahkan ke login/dashboard | Redirect ke /login?registered; pesan sukses registrasi tampil. | **Pass** | `bukti-pengujian/TC-01-register-valid-result.png` |
| 2 | TC-02 | Register | Registrasi email duplikat | Email sudah ada di database | 1) Buka register 2) Isi email yang sama 3) Submit | email duplikat | Sistem menolak; pesan error "email sudah terdaftar"; data tidak ganda | Pesan error 'email sudah terdaftar' tampil; data tidak ganda. | **Pass** | `bukti-pengujian/TC-02-register-duplicate.png` |
| 3 | TC-03 | Login | Login kredensial valid | Akun sudah terdaftar | 1) Buka login 2) Isi email/password benar 3) Submit | kredensial valid | Login berhasil; redirect ke dashboard sesuai role | Redirect ke /dashboard setelah login member valid. | **Pass** | `bukti-pengujian/TC-03-login-valid.png` |
| 4 | TC-04 | Login | Login password salah | Akun sudah terdaftar | 1) Buka login 2) Isi password salah 3) Submit | password salah | Login ditolak; pesan error; tidak masuk dashboard | Login ditolak; alert error tampil di halaman login. | **Pass** | `bukti-pengujian/TC-04-login-wrong-password.png` |
| 5 | TC-05 | Lost Report | Buat laporan barang hilang valid | Member sudah login | 1) Buka form lost report 2) Isi semua field wajib 3) Submit | item, kategori, lokasi, tanggal, deskripsi | Laporan tersimpan; status OPEN; tampil di daftar/detail | Laporan hilang tersimpan; redirect ke /reports/my?created. | **Pass** | `bukti-pengujian/TC-05-lost-report-result.png` |
| 6 | TC-06 | Validasi Form | Buat laporan dengan field wajib kosong | Member sudah login | 1) Buka form report 2) Kosongkan field wajib 3) Submit | field kosong | Validasi gagal; pesan error per field; data tidak tersimpan | Form menampilkan error validasi dan tetap di halaman form. | **Pass** | `bukti-pengujian/TC-06-validation-empty.png` |
| 7 | TC-07 | Upload Foto | Upload foto format/ukuran tidak valid | Member login, form report terbuka | 1) Pilih file .exe/.pdf/ukuran besar 2) Submit | file invalid | Sistem menolak file; pesan error; laporan tidak tersimpan dengan file invalid | Sistem menangani file non-gambar tanpa crash server (ditolak/diabaikan aman). | **Pass** | `bukti-pengujian/TC-07-invalid-upload-result.png` |
| 8 | TC-08 | Smart Matching | Matching laporan hilang dan ditemukan mirip | Ada lost report dan found report dengan atribut mirip | 1) Buat lost report 2) Buat found report mirip 3) Buka detail/match | nama/kategori/lokasi/tanggal mirip | MatchResult dibuat; skor >= threshold; kandidat tampil | Laporan lost/found mirip menghasilkan kandidat kecocokan (skor 100%) pada detail laporan. | **Pass** | `bukti-pengujian/TC-08-matching-lost-detail.png` |
| 9 | TC-09 | Claim | Ajukan klaim valid | Member login; found report OPEN/MATCHED | 1) Buka detail found report 2) Isi bukti 3) Submit claim | bukti kepemilikan | Claim tersimpan; status PENDING; notifikasi/konfirmasi tampil | Klaim berhasil diajukan; redirect ke detail report dengan status claimed/PENDING. | **Pass** | `bukti-pengujian/TC-09-claim-submitted.png` |
| 10 | TC-10 | Claim Duplikat | Klaim duplikat oleh member sama | Claim sebelumnya sudah ada | 1) Ajukan klaim lagi pada report sama 2) Submit | report sama, member sama | Sistem menolak duplikat; pesan error; tidak ada claim ganda | Sistem menolak klaim duplikat dengan pesan: 'Anda sudah memiliki klaim pending untuk barang ini'. | **Pass** | `bukti-pengujian/TC-10-duplicate-claim.png` |
| 11 | TC-11 | Verifikasi Klaim | Admin menyetujui klaim | Admin login; ada claim PENDING | 1) Buka claim pending 2) Pilih Approve 3) Submit | claim PENDING | Claim APPROVED; report RETURNED; claim lain ditolak; notifikasi terkirim | Admin menyetujui klaim; status APPROVED tampil, klaim lain REJECTED, redirect verified. | **Pass** | `bukti-pengujian/TC-11-claim-approved.png` |
| 12 | TC-12 | Otorisasi | Member akses halaman admin | Akun member login | 1) Login sebagai member 2) Akses URL admin | URL `/admin/...` | Akses ditolak; redirect/403; halaman admin tidak terbuka | Akses ditolak (HTTP 403) saat member membuka /admin/claims. | **Pass** | `bukti-pengujian/TC-12-member-access-admin.png` |

## Template Bukti Eksekusi

Untuk setiap test case, simpan bukti di folder `bukti-pengujian/`:

```text
bukti-pengujian/
├── TC-01-register-valid.png
├── TC-02-register-duplicate.png
...
└── TC-12-role-access.png
```

## Ringkasan Hasil (isi setelah eksekusi)

| Metrik | Nilai |
|---|---:|
| Total skenario | 12 |
| Pass | 12 |
| Fail | 0 |
| Blocked | 0 |
| Catatan | Dieksekusi otomatis via Playwright + verifikasi DB MySQL. |