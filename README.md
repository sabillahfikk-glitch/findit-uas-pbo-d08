# FindIt — Smart Lost & Found (UAS PBO D08)

Project UAS Pemrograman Berorientasi Objek — Tema **D08: Smart Lost and Found Management System**.

## Identitas
- **Kelas**: G
- **Kelompok**: 7
- **Anggota**:
  1. Taufik Sabillah (257006111221)
  2. Muhamad Rifqi Revanza (257006111204)
  3. Salsa Januar Rizky (257006111194)

## Fitur utama
- Auth (register/login) + role-based access (Member/Admin)
- CRUD laporan Lost/Found + upload foto (JPG/PNG, maks 2MB)
- Search/filter laporan
- Smart matching otomatis (threshold >= 0.70)
- Claim barang temuan + verifikasi admin (approve/reject)
- Notifikasi in-app
- Dashboard member/admin

## Tech Stack
- Java 17, Spring Boot 3.3.5
- Thymeleaf + Bootstrap 5 + custom CSS
- Spring Data JPA, Spring Security, Validation
- MySQL (XAMPP)
- Maven

## Struktur repo
- `findit-web/` — aplikasi web Spring Boot (utama)
- `prototype-java-oop/` — prototype OOP Java murni (bukti konsep)
- `database/schema.sql` — skema MySQL
- `bukti-pengujian/` — screenshot & hasil smoke test (12/12 Pass)
- `01_Laporan_Project.pdf`, `02_Slide_Presentasi.pptx`, `03_Link_Video.txt` — deliverable UAS
- `*.md` — dokumen OOA/OOD, rencana pengujian, checklist

## Cara menjalankan (lokal)
1. Jalankan MySQL XAMPP dan buat DB `findit_db` (atau import `database/schema.sql`).
2. Sesuaikan `findit-web/src/main/resources/application.properties` jika perlu.
3. Jalankan:

```bat
cd findit-web
mvn spring-boot:run
```

> Jika `java`/`mvn` belum di PATH, set `JAVA_HOME` ke JDK 21 dan tambahkan Maven `bin` ke PATH.

4. Buka `http://localhost:8080/login`
5. Akun demo (dev seeder):
   - Admin: `admin@findit.local` / `admin123`
   - Member: `member@findit.local` / `member123`

## Catatan
- `03_Link_Video.txt` masih placeholder sampai link video demo diisi.
- Konfigurasi DB default ditujukan untuk XAMPP lokal; jangan pakai credential production di repo publik.
