# Keputusan Desain & Identitas Kelompok

Dokumen ini untuk dikunci bersama anggota kelompok sebelum implementasi besar.

## Identitas

| Item | Isi |
|---|---|
| Kelas | G |
| Kelompok | 7 |
| Tema | D08 - Smart Lost and Found Management System |
| Nama aplikasi | FindIt - Smart Lost & Found |

## Anggota Kelompok

| No | Nama | NIM | Peran/Tugas (usulan) |
|---:|---|---|---|
| 1 | Taufik Sabillah | 257006111221 | Anggota 1 - OOA, auth/user, dokumentasi BAB I-II |
| 2 | Muhamad Rifqi Revanza | 257006111204 | Anggota 2 - OOD, report CRUD, database |
| 3 | Salsa Januar Rizky | 257006111194 | Anggota 3 - Matching/claim, testing, BAB IV-V |

> Pembagian tugas masih usulan; sesuaikan jika kelompok sepakat pembagian lain.

## Keputusan Desain

| Keputusan | Pilihan | Status |
|---|---|---|
| Aktor | 2 aktor: Member, Admin (Petugas digabung ke Admin) | DIUSULKAN - kunci sebelum coding |
| Platform | Web Application (Java, Spring Boot, Thymeleaf, Bootstrap) | DIUSULKAN |
| Database | MySQL (XAMPP sudah tersedia di mesin pengembangan) | DIUSULKAN |
| Status Report | OPEN, MATCHED, CLAIMED, RETURNED, CLOSED | DIUSULKAN |
| Status Claim | PENDING, APPROVED, REJECTED | DIUSULKAN |
| Smart Matching threshold | >= 0.70 | DIUSULKAN (asumsi desain) |
| Bobot matching | Nama 35%, Kategori 25%, Lokasi 20%, Tanggal 20% | DIUSULKAN (asumsi desain) |
| Upload foto | JPG/PNG, maks 2MB | DIUSULKAN (asumsi desain) |

## Checklist Kunci Desain

- [x] Nama/NIM anggota diisi
- [x] Kelas dan kelompok diisi (Kelas G, Kelompok 7)
- [ ] Semua anggota setuju aktor & hak akses
- [ ] Semua anggota setuju alur status
- [ ] Semua anggota setuju skema database
- [ ] Pembagian tugas dikunci
