# Setup Tools Windows (untuk implementasi web FindIt)

Dokumen ini untuk menyiapkan lingkungan **implementasi web** (`findit-web/`). Prototype Java OOP (`prototype-java-oop/`) hanya butuh JDK/Javac.

## Status Cek Lingkungan (saat disiapkan)

- Terdeteksi: `java` (JRE 1.8.0_513), `winget`
- Belum terdeteksi: `javac`, `mvn`, `mysql`, `docker`
- **Sedang diinstall (background):** `EclipseAdoptium.Temurin.21.JDK` via winget (jika sesi install belum selesai).

## 1. Install JDK 21

```powershell
winget install --id EclipseAdoptium.Temurin.21.JDK --exact --accept-source-agreements --accept-package-agreements
```

Verifikasi setelah install (buka terminal baru):

```powershell
java -version
javac -version
```

## 2. Install Maven

Winget tidak selalu menyediakan paket Maven resmi. Opsi manual:

1. Download Apache Maven Binary Zip dari https://maven.apache.org/download.cgi
2. Ekstrak ke `C:\Tools\apache-maven`
3. Tambahkan ke PATH:
   - `C:\Tools\apache-maven\bin`
4. Set `JAVA_HOME` ke folder JDK 21, contoh:
   - `C:\Program Files\Eclipse Adoptium\jdk-21...`

Verifikasi:

```powershell
mvn -v
```

## 3. Install MySQL

```powershell
winget install --id Oracle.MySQL --exact --accept-source-agreements --accept-package-agreements
```

Alternatif yang lebih ramah pemula: MySQL Installer / XAMPP / Docker MySQL. Pastikan ada MySQL Server berjalan dan buat DB:

```sql
CREATE DATABASE findit_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
```

## 4. Jalankan Skeleton Web

```powershell
cd "C:\Users\Boy\Downloads\Uas PBO\findit-web"
Copy-Item src/main/resources/application.properties.example src/main/resources/application.properties
# edit application.properties: username/password MySQL
mvn spring-boot:run
```

Buka `http://localhost:8080`.

## 5. Jika Hanya Ingin Demo Konsep OOP

Setelah `javac` tersedia:

```powershell
cd "C:\Users\Boy\Downloads\Uas PBO\prototype-java-oop"
powershell -ExecutionPolicy Bypass -File .\compile-run.ps1
```

## Catatan Keamanan/Praktik

- Jangan hardcode password DB di repo; gunakan `application.properties` lokal (sudah di-ignore).
- Jangan commit `uploads/`, `target/`, file IDE.
- Pastikan semua anggota bisa menjalankan project dengan langkah yang sama.
