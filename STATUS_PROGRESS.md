# Status Progress — UAS PBO D08

Update terakhir: implementasi web, UI modern, smoke test, dan packaging draft selesai.

## Selesai

- [x] PDF soal dibaca (teks diekstrak) dan ketentuan dipetakan.
- [x] Draft OOA/OOD dibuat: `OOA_OOD_Rancangan.md`.
- [x] Kerangka laporan BAB I–VI: `Kerangka_Laporan_UAS_PBO.md`.
- [x] Rencana 12 skenario uji: `Rencana_Pengujian.md`.
- [x] Checklist pengumpulan + template `03_Link_Video.txt`.
- [x] Identitas diisi: Kelas G, Kelompok 7 — Taufik Sabillah (257006111221), Muhamad Rifqi Revanza (257006111204), Salsa Januar Rizky (257006111194).
- [x] JDK 21 Temurin terpasang dan `javac` terverifikasi.
- [x] Maven 3.9.9 terpasang di `C:\Users\Boy\Tools\apache-maven-3.9.9`.
- [x] MySQL XAMPP terdeteksi aktif; database `findit_db` dibuat dari `database/schema.sql`.
- [x] `findit-web/src/main/resources/application.properties` dibuat (XAMPP default root/kosong).
- [x] Skeleton `findit-web` diperluas: enums, entity JPA, repository, DTO, exception, MatchingService + impl.
- [x] Auth dasar: Spring Security config, `CustomUserDetailsService`, register/login controller + Thymeleaf, dashboard, dev seeder.
- [x] **Compile check berhasil**: `mvn -q -DskipTests compile` (33 class files).

## Belum / Perlu Dilanjutkan

- [x] Isi kelas/kelompok di dokumen utama.
- [ ] Kunci keputusan desain final dengan kelompok (aktor 2/3, status flow, pembagian tugas final).
- [x] Implementasi fitur web lengkap:
  - [x] Auth/register/login + Spring Security dasar + role-based access
  - [x] CRUD Lost/Found report + upload foto (JPG/PNG, maks 2MB, `app.upload.dir`)
  - [x] Search/filter laporan (keyword, kategori, lokasi, tipe)
  - [x] Smart matching terintegrasi ke alur report (threshold 0.70, notifikasi match)
  - [x] Claim submit + verifikasi admin (approve/reject, status RETURNED, reject klaim lain)
  - [x] Notifikasi in-app (match, claim submitted/approved/rejected)
  - [x] Dashboard member/admin (statistik dasar + laporan terbaru)
  - [x] Template Thymeleaf + Bootstrap (layout fragment, reports/claims/admin/notifications)
  - [x] UI modernisasi (design system CSS, responsif, aksesibilitas dasar)
  - [x] Smoke test E2E browser + bukti screenshot (`bukti-pengujian/`, 12/12 Pass)
- [x] Testing: 12 skenario dieksekusi, bukti tersimpan di `bukti-pengujian/`.
- [x] Draft deliverable dibuat: `01_Laporan_Project.pdf`, `02_Slide_Presentasi.pptx`, `03_Link_Video.txt` (placeholder link), `.rar`.
- [ ] Finalisasi manual kelompok: review laporan/PPT, isi link video demo asli, konfirmasi pembagian tugas final.

## Perintah Berguna

```powershell
# Compile findit-web
cmd /c "set JAVA_HOME=C:\Program Files\Eclipse Adoptium\jdk-21.0.13.10002-hotspot&& set PATH=C:\Users\Boy\Tools\apache-maven-3.9.9\bin;%PATH%&& cd /d C:\Users\Boy\Downloads\Uas PBO\findit-web&& mvn -q -DskipTests compile"

# Run prototype OOP
cd "C:\Users\Boy\Downloads\Uas PBO\prototype-java-oop"
powershell -ExecutionPolicy Bypass -File .\compile-run-jdk21.ps1
```

## Catatan Lingkungan

- `java` default PATH masih JRE 1.8; untuk Maven/Spring Boot gunakan JDK 21 via `JAVA_HOME`.
- Maven belum permanen di PATH user; gunakan path penuh atau `run-maven-jdk21.cmd`.
- `application.properties` berisi config lokal XAMPP (root/kosong) dan sudah di-ignore oleh `.gitignore`.
