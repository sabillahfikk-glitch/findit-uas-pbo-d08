# Kerangka Laporan Project UAS PBO

**Judul:** Smart Lost and Found Management System (FindIt)  
**Mata Kuliah:** Pemrograman Berorientasi Objek  
**Kelas:** G  
**Kelompok:** 7  
**Dosen:** Rohmat Gunawan, M.T.  
**Semester:** Ganjil 2026/2027

## Halaman Judul
- Logo/kop universitas *(sesuai format kampus)*
- Judul project
- Nama mata kuliah, dosen, kelas
- Identitas kelompok:

| No | Nama | NIM | Peran/Tugas |
|---:|---|---|---|
| 1 | Taufik Sabillah | 257006111221 | OOA, auth/user, dokumentasi BAB I-II *(usulan)* |
| 2 | Muhamad Rifqi Revanza | 257006111204 | OOD, report CRUD, database *(usulan)* |
| 3 | Salsa Januar Rizky | 257006111194 | Matching/claim, testing, BAB IV-V *(usulan)* |

---

## BAB I — Pendahuluan

### 1.1 Latar Belakang
- Jelaskan masalah barang hilang/ditemukan di lingkungan kampus.
- Jelaskan kelemahan cara manual (grup chat, pengumuman, tanya petugas).
- Jelaskan alasan perlu sistem terpusat dengan matching dan verifikasi klaim.

### 1.2 Rumusan Masalah
Contoh:
1. Bagaimana merancang sistem pelaporan barang hilang dan ditemukan yang terpusat?
2. Bagaimana menerapkan konsep OOP dalam pengembangan aplikasi?
3. Bagaimana sistem membantu pencocokan laporan dan verifikasi klaim kepemilikan?

### 1.3 Tujuan
- Tujuan umum dan tujuan khusus aplikasi.

### 1.4 Batasan Masalah
- Ruang lingkup fitur yang dibuat.
- Asumsi desain (platform, stack, role, aturan matching).

### 1.5 Manfaat
- Manfaat bagi pengguna, admin/petugas, dan pengembangan akademik.

---

## BAB II — Object-Oriented Analysis (OOA)

### 2.1 Analisis Permasalahan
- Deskripsi masalah, kondisi saat ini, kebutuhan solusi.

### 2.2 Tujuan Pengembangan Aplikasi
- Daftar tujuan sistem.

### 2.3 Identifikasi Aktor dan Aturan Bisnis
- Tabel aktor dan hak akses.
- Tabel aturan bisnis (BR-01 dst.).

### 2.4 Kebutuhan Fungsional
- Minimal 8 FR. Gunakan tabel: Kode, Kebutuhan, Aktor.

### 2.5 Kebutuhan Nonfungsional
- Minimal 3 NFR. Gunakan tabel: Kode, Kategori, Keterangan.

### 2.6 Use Case Diagram
- Gambar diagram.
- Narasi singkat tiap use case.

### 2.7 Use Case Scenario
- Minimal 3 skenario. Format: Aktor, Prasyarat, Alur utama, Alur alternatif, Postkondisi.

### 2.8 Identifikasi Objek, Kelas Konseptual, dan Conceptual Class Diagram
- Daftar kandidat objek/kelas.
- Conceptual Class Diagram.
- Penjelasan relasi antar kelas konseptual.

---

## BAB III — Object-Oriented Design (OOD)

### 3.1 Design Class Diagram
- Diagram minimal 6 kelas relevan.
- Tabel atribut, method, visibility, tipe data.

### 3.2 Hubungan Antarkelas
- Jelaskan inheritance, association, aggregation/composition, dependency.
- Jelaskan alasan desain.

### 3.3 Sequence Diagram
- Minimal 3 sequence diagram.
- Tiap diagram diberi narasi alur.

### 3.4 Activity Diagram
- Minimal 2 activity diagram.
- Jelaskan decision point dan alur status.

### 3.5 Perancangan Antarmuka Aplikasi
- Wireframe/mockup/screenshot rancangan.
- Daftar halaman, komponen, dan fungsi.

### 3.6 Perancangan Mekanisme Penyimpanan Data
- ERD.
- Tabel database: nama kolom, tipe, PK/FK, constraint.
- Mekanisme penyimpanan file foto.
- Jelaskan alasan pemilihan MySQL/file storage.

---

## BAB IV — Object-Oriented Programming (OOP)

### 4.1 Lingkungan Implementasi
- Bahasa, IDE, JDK, framework, database, build tool, OS.

### 4.2 Struktur Project
- Tampilkan struktur folder/paket.
- Jelaskan tanggung jawab tiap paket.

### 4.3 Implementasi Konsep OOP
Wajib tunjukkan bukti kode + penjelasan:

| Konsep | Lokasi kode/file | Penjelasan |
|---|---|---|
| Class & Object | | |
| Constructor | | |
| Encapsulation | | |
| Inheritance | | |
| Polymorphism | | |
| Abstraction | | |
| Association | | |
| Aggregation/Composition | | |
| Collection | | |
| Exception Handling | | |

### 4.4 Implementasi Logika Bisnis
- Jelaskan alur Smart Matching, klaim, verifikasi, perubahan status.
- Sertakan potongan kode penting dan penjelasan.

### 4.5 Tampilan Aplikasi
- Screenshot halaman utama, form laporan, pencarian, detail, klaim, dashboard admin.

---

## BAB V — Pengujian dan Pembahasan

### 5.1 Rencana Pengujian
- Minimal 10 skenario. Tabel: No, Skenario, Input, Langkah, Expected, Actual, Status.

### 5.2 Hasil Pengujian
- Bukti screenshot/log per test case.
- Ringkasan jumlah lulus/gagal.

### 5.3 Pembahasan
- Evaluasi fitur yang berhasil.
- Kendala yang ditemukan dan solusi.
- Keterbatasan sistem.

---

## BAB VI — Kesimpulan dan Saran

### 6.1 Kesimpulan
- Ringkas hasil analisis, desain, implementasi, dan pengujian.

### 6.2 Saran
- Saran pengembangan lanjutan (mis. notifikasi email/push, mobile app, ML matching, audit log).

---

## Daftar Pustaka
- Cantumkan referensi dokumentasi Java, Spring Boot, MySQL, buku PBO/UML, dll.

## Lampiran
- Lampiran A: Tautan repository source code.
- Lampiran B: Pembagian tugas anggota kelompok.
- Lampiran C: Bukti pengujian/screenshot tambahan.
- Lampiran D: Link video demo (`03_Link_Video.txt` saat pengumpulan).
