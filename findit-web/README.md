# FindIt Web — UAS PBO D08 (Kelas G, Kelompok 7)

Aplikasi web **Smart Lost and Found Management System** (FindIt) untuk UAS PBO.

## Anggota Kelompok
- Taufik Sabillah (257006111221)
- Muhamad Rifqi Revanza (257006111204)
- Salsa Januar Rizky (257006111194)

## Stack
- Java 17, Spring Boot 3.3.5, Maven
- Thymeleaf + Bootstrap 5
- Spring Security, Spring Data JPA, Validation
- MySQL (XAMPP)

## Prasyarat
- JDK 21 (atau 17+) terpasang
- Maven 3.9+
- MySQL/XAMPP aktif

## Cara Menjalankan

1. Pastikan MySQL aktif dan database tersedia. Jika belum:
   ```sql
   -- jalankan file database/schema.sql dari folder induk
   ```
   Atau biarkan `spring.jpa.hibernate.ddl-auto=update` membuat/memperbarui tabel.

2. Salin config lokal:
   ```powershell
   Copy-Item src/main/resources/application.properties.example src/main/resources/application.properties
   ```
   Sesuaikan username/password MySQL jika perlu.

3. Compile:
   ```powershell
   cmd /c "set JAVA_HOME=C:\Program Files\Eclipse Adoptium\jdk-21.0.13.10002-hotspot&& set PATH=C:\Users\Boy\Tools\apache-maven-3.9.9\bin;%PATH%&& cd /d C:\Users\Boy\Downloads\Uas PBO\findit-web&& mvn -q -DskipTests compile"
   ```

4. Run:
   ```powershell
   cmd /c "set JAVA_HOME=C:\Program Files\Eclipse Adoptium\jdk-21.0.13.10002-hotspot&& set PATH=C:\Users\Boy\Tools\apache-maven-3.9.9\bin;%PATH%&& cd /d C:\Users\Boy\Downloads\Uas PBO\findit-web&& mvn spring-boot:run"
   ```

5. Buka `http://localhost:8080/login`.

## Akun Seed (dev)
- Admin: `admin@findit.local` / `admin123`
- Member: `member@findit.local` / `member123`

> Ganti/hapus seeder untuk produksi.

## Status Implementasi Saat Ini
- [x] Struktur project + dependency
- [x] Entity JPA & repository dasar
- [x] Security config + login/register + role-based redirect
- [x] Dashboard dasar
- [x] Data seeder dev
- [x] Compile OK
- [ ] CRUD lost/found report + upload foto
- [ ] Search/filter
- [ ] Smart matching terintegrasi
- [ ] Claim & verifikasi admin
- [ ] Notifikasi
- [ ] UI lengkap Bootstrap
- [ ] Testing >=10 skenario + bukti

## Konsep OOP yang Ditargetkan
Encapsulation, Inheritance (`User`/`Member`/`Admin`, `Report`/`LostReport`/`FoundReport`), Polymorphism (`displayDashboard`, `getSummary`), Abstraction (abstract class + service interface), Constructor, Collection, Exception Handling, Association/Aggregation/Composition.