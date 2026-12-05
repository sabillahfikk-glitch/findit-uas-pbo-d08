# Tata Cara Penggunaan & Pemahaman Proyek FindIt

Dokumen ini menjelaskan cara menjalankan dan menggunakan aplikasi **FindIt (Smart Lost & Found Management System, Tema D08)**, sekaligus menjadi panduan agar **semua anggota kelompok** memahami keseluruhan rancangan dan implementasi.

## 1. Prasyarat

| Komponen | Keterangan |
|---|---|
| JDK | Java 17+ (pengembangan menggunakan JDK 21 Temurin) |
| Maven | Maven 3.9+ |
| Database | MySQL/MariaDB dari XAMPP |
| Browser | Chrome/Edge/Firefox terbaru |

## 2. Cara Menjalankan Aplikasi

1. Jalankan **MySQL** dari XAMPP.
2. Siapkan database `findit_db`. Jika perlu, import `database/schema.sql`.
3. Buka terminal di folder `findit-web/`.
4. Jalankan aplikasi:

   ```bash
   mvn spring-boot:run
   ```

5. Buka browser ke `http://localhost:8080/login`.
6. Gunakan akun demo:

   | Role | Email | Password |
   |---|---|---|
   | Admin | `admin@findit.local` | `admin123` |
   | Member | `member@findit.local` | `member123` |

> Catatan: akun demo dibuat oleh `DataSeeder` untuk lingkungan pengembangan lokal.

## 3. Tata Cara Penggunaan

### 3.1 Sebagai Member

1. **Register/Login**: daftar akun baru di `/register`, atau login dengan akun demo.
2. **Lihat dashboard**: cek ringkasan laporan, status, dan aksi cepat.
3. **Buat laporan hilang**: menu laporan hilang, isi nama barang, kategori, lokasi, tanggal, deskripsi, dan foto (opsional, JPG/PNG maks 2MB).
4. **Buat laporan temuan**: menu laporan temuan, isi data barang yang ditemukan.
5. **Cari laporan**: gunakan filter keyword/kategori/lokasi/tipe di halaman pencarian.
6. **Lihat kandidat kecocokan**: buka detail laporan; sistem menampilkan kandidat match jika skor >= 0,70.
7. **Ajukan klaim**: pada laporan temuan berstatus OPEN/MATCHED, isi bukti kepemilikan lalu kirim klaim.
8. **Pantau notifikasi**: cek notifikasi in-app untuk update matching/klaim.

### 3.2 Sebagai Admin

1. **Login** sebagai admin.
2. **Pantau dashboard**: lihat statistik laporan/klaim.
3. **Kelola laporan**: buka daftar laporan untuk memantau status.
4. **Verifikasi klaim**: buka menu klaim admin, pilih klaim PENDING, beri keputusan **Approve** atau **Reject** serta catatan.
5. **Cek dampak verifikasi**: saat approve, klaim menjadi APPROVED, laporan temuan RETURNED, klaim lain pada laporan yang sama ditolak, dan notifikasi dikirim.

## 4. Peta Pemahaman Rancangan & Implementasi

Setiap anggota wajib bisa menjelaskan keterkaitan antara kebutuhan, desain, kode, dan pengujian.

| Area | Yang harus dipahami | Referensi dokumen/kode |
|---|---|---|
| OOA | Aktor, aturan bisnis, FR/NFR, use case, skenario | `OOA_OOD_Rancangan.md`, Bab II laporan |
| OOD | Class diagram, relasi kelas, sequence/activity, ERD, rancangan UI | `OOA_OOD_Rancangan.md`, Bab III laporan |
| OOP - Model | Inheritance, abstraction, encapsulation, polymorphism | `findit-web/src/main/java/com/unsil/findit/model/entity/` |
| OOP - Service/Repo | Interface, DI, collection, exception handling | `service/`, `service/impl/`, `repository/`, `exception/` |
| Fitur Auth | Login/register, BCrypt, role-based access | `config/SecurityConfig.java`, `controller/AuthController.java` |
| CRUD Laporan | Form, validasi, upload, simpan data | `controller/ReportController.java`, `service/impl/ReportServiceImpl.java` |
| Smart Matching | Bobot skor, ambang 0,70, penyimpanan MatchResult | `service/impl/MatchingServiceImpl.java` |
| Klaim & Verifikasi | Aturan status, duplikat, approve/reject, notifikasi | `service/impl/ClaimServiceImpl.java`, `controller/AdminClaimController.java` |
| Database | Tabel utama dan relasi | `database/schema.sql`, `model/entity/` |
| Pengujian | 12 skenario, bukti, hasil pass/fail | `Rencana_Pengujian.md`, `bukti-pengujian/smoke-results.json` |

## 5. Checklist Wajib Paham (Per Anggota)

Tandai checklist ini sebelum presentasi/pengumpulan. Minimal setiap anggota bisa menjelaskan poin-poin berikut.

### A. Pemahaman Umum
- [ ] Bisa menjelaskan masalah yang diselesaikan FindIt dan batasan sistem.
- [ ] Bisa menjelaskan perbedaan peran Member dan Admin.
- [ ] Bisa menjalankan aplikasi dari awal sampai halaman dashboard.

### B. Pemahaman OOA/OOD
- [ ] Bisa menjelaskan minimal 3 aturan bisnis penting (mis. BR-04, BR-05, BR-07).
- [ ] Bisa menjelaskan alur use case utama: buat laporan, klaim, verifikasi klaim.
- [ ] Bisa menjelaskan relasi kelas utama (inheritance, association, aggregation).

### C. Pemahaman OOP & Kode
- [ ] Bisa menunjuk contoh **encapsulation** (field private + getter/setter/method).
- [ ] Bisa menunjuk contoh **inheritance** (`User`/`Report` dan subclass-nya).
- [ ] Bisa menunjuk contoh **polymorphism** (`getSummary()` atau perilaku override).
- [ ] Bisa menunjuk contoh **abstraction** (abstract class/interface).
- [ ] Bisa menunjuk contoh **collection** (`List<...>`).
- [ ] Bisa menunjuk contoh **exception handling** (custom exception + `GlobalExceptionHandler`).
- [ ] Bisa menjelaskan alur data dari Controller → Service → Repository → Database.

### D. Pemahaman Fitur & Pengujian
- [ ] Bisa mendemokan alur: register/login → buat laporan → matching → klaim → verifikasi admin.
- [ ] Bisa menjelaskan cara kerja smart matching dan ambang skor.
- [ ] Bisa menjelaskan dampak approve/reject klaim terhadap status.
- [ ] Bisa menjelaskan minimal 3 skenario uji dan buktinya.

## 6. Saran Latihan Presentasi

1. **Bagi demo per alur**, bukan per orang membaca slide: satu orang buka alur, yang lain menjelaskan desain/kode di baliknya.
2. **Siapkan 1 pertanyaan teknis per anggota**: misalnya “di mana inheritance diimplementasikan?” atau “kenapa pakai JOIN FETCH?”.
3. **Latihan cross-check**: anggota A menjelaskan bagian yang awalnya dikerjakan anggota B, untuk memastikan semua paham keseluruhan.
4. **Gunakan bukti nyata**: tunjukkan halaman aplikasi, potongan kode, dan hasil uji TC yang relevan.
