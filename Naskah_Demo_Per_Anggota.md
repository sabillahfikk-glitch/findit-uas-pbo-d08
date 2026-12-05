# Naskah Demo Aplikasi FindIt (Awal sampai Akhir)

**Aplikasi:** FindIt - Smart Lost & Found Management System (UAS PBO D08)  
**Kelas/Tim:** Kelas G - Kelompok 7  
**Anggota:**
- Taufik Sabillah (257006111221)
- Muhamad Rifqi Revanza (257006111204)
- Salsa Januar Rizky (257006111194)

Dokumen ini berisi alur demo end-to-end dan naskah pembagian per anggota.

---

## 1. Persiapan Sebelum Demo (wajib)

Lakukan ini sebelum mulai presentasi/rekaman agar demo lancar.

1. Nyalakan **MySQL** (XAMPP).
2. Pastikan database `findit_db` sudah ada.
3. Buka terminal di folder proyek `C:\Users\Boy\Downloads\Uas PBO`.
4. Jalankan aplikasi:
   ```bat
   run-maven-jdk21.cmd -f findit-web\pom.xml spring-boot:run
   ```
   (Alternatif dari folder `findit-web`: `..\run-maven-jdk21.cmd spring-boot:run`)
5. Buka browser: `http://localhost:8080/login`.
6. Siapkan akun demo:
   - Admin: `admin@findit.local` / `admin123`
   - Member: `member@findit.local` / `member123`

### Data yang harus sudah disiapkan (agar matching langsung muncul)
Login sebagai akun member kedua (buat dulu kalau belum ada), lalu buat 1 laporan **temuan**:

- Akun penemu (contoh): `penemu@findit.local` / `member123`
- Nama Barang: `Dompet Kulit Hitam`
- Kategori: `Dompet/Tas`
- Lokasi Ditemukan: `Perpustakaan Lantai 2`
- Tanggal Ditemukan: (tanggal yang sama dengan yang nanti dipakai saat demo)
- Lokasi Penyimpanan: `Pos Satpam Gedung A`
- Deskripsi: `Dompet kulit hitam berisi kartu mahasiswa dan uang tunai.`

Lalu logout. Data ini dipakai agar saat demo laporan hilang dibuat, skor matching langsung tinggi (100%).

---

## 2. Alur Demo End-to-End (ringkas)

| Urutan | Aksi | Hasil yang ditunjukkan |
|---:|---|---|
| 1 | Jalankan MySQL + aplikasi + buka `/login` | Aplikasi berjalan lokal |
| 2 | Login sebagai member | Dashboard member, role-based access |
| 3 | Buat laporan barang hilang (Dompet Kulit Hitam) | Laporan tersimpan (status OPEN lalu MATCHED) |
| 4 | Buka detail laporan | Smart matching menampilkan kandidat (skor 100%) |
| 5 | Ajukan klaim pada laporan temuan | Klaim tersimpan (PENDING), status CLAIMED |
| 6 | Logout, login sebagai admin | Dashboard admin |
| 7 | Buka Verifikasi Klaim, approve klaim | Klaim APPROVED, laporan RETURNED |
| 8 | Logout, login member, cek notifikasi | Notifikasi klaim disetujui |
| 9 | Tutup demo | Ringkasan OOP + hasil uji + kesimpulan |

---

## 3. Naskah Per Anggota

## A. Taufik Sabillah (Pembukaan + Setup + Masalah/Solusi + Laporan Hilang)

**Durasi kira-kira:** 1 menit 40 detik  
**Fokus:** pembukaan, konteks masalah, menjalankan aplikasi, demo awal (login & buat laporan hilang).

### Aksi layar (yang Taufik lakukan)
1. Tampilkan terminal/folder proyek.
2. Tunjukkan perintah menjalankan aplikasi (atau aplikasi yang sudah running).
3. Buka `http://localhost:8080/login`.
4. Login sebagai `member@findit.local` / `member123`.
5. Buka menu **Laporkan Barang Hilang**.
6. Isi form laporan hilang lalu submit.
7. Buka halaman **Laporan Saya** / detail laporan.

### Naskah ucapan Taufik
> "Assalamualaikum wr. wb. Perkenalkan, saya Taufik Sabillah dari Kelompok 7 Kelas G. Bersama saya ada Muhamad Rifqi Revanza dan Salsa Januar Rizky. Pada video/demo ini kami akan menunjukkan aplikasi kami, yaitu **FindIt - Smart Lost and Found Management System** untuk Tema D08 UAS Pemrograman Berorientasi Objek."

> "Latar belakang proyek ini adalah masalah barang hilang di lingkungan kampus. Biasanya laporan hilang dan temuan tersebar di grup chat atau pengumuman manual, jadi sulit dicari, sulit dicocokkan, dan proses klaimnya tidak jelas. FindIt hadir sebagai platform web terpusat untuk mencatat laporan hilang/temuan, mencari barang, mencocokkan laporan secara otomatis, dan memverifikasi klaim kepemilikan."

> "Sekarang saya jalankan aplikasinya secara lokal. MySQL dari XAMPP sudah aktif, lalu aplikasi Spring Boot dijalankan dengan perintah `run-maven-jdk21.cmd -f findit-web\\pom.xml spring-boot:run`. Setelah aplikasi berjalan, saya buka `http://localhost:8080/login`."

> "Saya login sebagai member. Setelah login, sistem menampilkan dashboard member. Ini menunjukkan pembagian hak akses berbasis role antara Member dan Admin."

> "Sekarang saya membuat laporan barang hilang. Saya isi nama barang 'Dompet Kulit Hitam', kategori 'Dompet/Tas', lokasi 'Perpustakaan Lantai 2', tanggal kejadian, dan deskripsi. Lalu saya simpan."

> "Laporan berhasil dibuat dan tersimpan di sistem. Selanjutnya Rifqi akan menjelaskan desain OOP dan menunjukkan hasil smart matching dari laporan ini."

### Poin penjelasan yang harus Taufik sebutkan
- Masalah: info tersebar, sulit dicari, verifikasi klaim lemah.
- Solusi: platform terpusat + matching + verifikasi admin.
- Aktor utama: Member dan Admin.
- Demo dimulai dari aplikasi lokal yang benar-benar berjalan.

---

## B. Muhamad Rifqi Revanza (OOD/OOP + Smart Matching)

**Durasi kira-kira:** 1 menit 30 detik  
**Fokus:** menjelaskan desain/konsep OOP, arsitektur, dan menampilkan smart matching.

### Aksi layar (yang Rifqi lakukan)
1. Buka detail laporan hilang yang baru dibuat.
2. Tunjukkan bagian **Kandidat Kecocokan / Smart Matching** (skor 100%).
3. Klik kandidat untuk membuka detail laporan temuan.
4. (Opsional, 10-15 detik) tampilkan potongan kode singkat: `User.java`/`Report.java` atau struktur folder `model`, `service`, `repository`.

### Naskah ucapan Rifqi
> "Terima kasih, Taufik. Saya Muhamad Rifqi Revanza. Saya akan menjelaskan bagian desain OOP dan fitur smart matching."

> "Dari sisi OOA dan OOD, kami merancang sistem dengan dua aktor utama, Member dan Admin, serta kebutuhan fungsional seperti registrasi/login, CRUD laporan, pencarian, smart matching, klaim, dan verifikasi admin. Di design class diagram kami menggunakan 12 kelas inti, dengan relasi inheritance, association, aggregation, dan dependency."

> "Pada implementasinya kami memakai Java 17 dengan Spring Boot. Struktur kodenya berlapis: controller, service, repository, lalu entity/model. Ini memudahkan pemisahan tanggung jawab."

> "Konsep OOP yang kami terapkan: **encapsulation** dengan field private dan getter/setter; **inheritance** pada `User` ke `Member` dan `Admin`, serta `Report` ke `LostReport` dan `FoundReport`; **abstraction** lewat abstract class; dan **polymorphism** lewat method override seperti `getSummary()` atau `displayDashboard()`. Kami juga memakai collection, exception handling, dan validasi input."

> "Sekarang kita lihat fitur smart matching. Saat laporan hilang dibuat, sistem membandingkan dengan laporan temuan berdasarkan nama, kategori, lokasi, dan tanggal. Bobot skornya: nama 35%, kategori 25%, lokasi 20%, dan tanggal 20%. Jika skor memenuhi ambang batas, kandidat ditampilkan."

> "Pada layar ini terlihat kandidat kecocokan dengan skor 100% untuk barang 'Dompet Kulit Hitam'. Status laporan berubah menjadi MATCHED. Artinya sistem berhasil membantu menemukan pasangan laporan yang paling relevan. Selanjutnya Salsa akan melanjutkan proses klaim sampai verifikasi admin."

### Poin penjelasan yang harus Rifqi sebutkan
- Layer: Controller -> Service -> Repository -> Database.
- 4 pilar OOP + contoh kelasnya.
- Matching berjalan otomatis dan berbasis skor/bobot.
- Ambang batas kandidat (skor >= 70%) dan contoh hasil 100%.

---

## C. Salsa Januar Rizky (Klaim + Verifikasi Admin + Notifikasi + Penutup)

**Durasi kira-kira:** 1 menit 50 detik  
**Fokus:** klaim barang, verifikasi admin, notifikasi, pengujian, kesimpulan.

### Aksi layar (yang Salsa lakukan)
1. Dari detail laporan temuan, klik **Ajukan Klaim**.
2. Isi bukti kepemilikan dan submit.
3. Tunjukkan status CLAIMED / klaim PENDING.
4. Logout, login sebagai admin (`admin@findit.local` / `admin123`).
5. Buka menu **Verifikasi Klaim**.
6. Isi catatan admin lalu klik **Approve**.
7. Tunjukkan status APPROVED / RETURNED.
8. Logout, login kembali sebagai member.
9. Buka **Notifikasi** dan tunjukkan pesan klaim disetujui.
10. (Opsional) tampilkan slide/halaman ringkasan hasil pengujian.

### Naskah ucapan Salsa
> "Terima kasih, Rifqi. Saya Salsa Januar Rizky. Saya akan melanjutkan demo dari proses klaim sampai verifikasi admin."

> "Setelah kandidat kecocokan ditemukan, member sebagai pemilik dapat mengajukan klaim. Saya isi bukti kepemilikan, misalnya ciri dompet dan isi di dalamnya, lalu klik kirim. Klaim berhasil dibuat dengan status PENDING, dan status laporan menjadi CLAIMED."

> "Sekarang saya logout lalu masuk sebagai admin. Admin punya hak akses berbeda, yaitu memverifikasi klaim dan memantau laporan. Di menu Verifikasi Klaim, admin bisa melihat data klaim dan bukti yang diajukan."

> "Saya isi catatan verifikasi lalu menekan Approve. Setelah disetujui, sistem mengubah status klaim menjadi APPROVED, laporan temuan menjadi RETURNED, dan klaim lain pada laporan yang sama akan ditolak. Ini menjaga aturan bisnis agar satu barang tidak disetujui ke lebih dari satu klaim."

> "Sekarang saya login kembali sebagai member dan membuka notifikasi. Terlihat notifikasi bahwa klaim disetujui. Dengan ini, alur lengkap FindIt sudah berjalan: laporan dibuat, dicocokkan otomatis, diklaim, diverifikasi admin, lalu pemilik menerima notifikasi."

> "Untuk pengujian, kami menyiapkan 12 skenario uji, mencakup registrasi, login, validasi form, upload tidak valid, smart matching, klaim duplikat, verifikasi admin, dan kontrol akses role. Hasilnya 12 skenario lulus (Pass)."

> "Kesimpulannya, FindIt sudah memenuhi kebutuhan utama Tema D08 dan menerapkan konsep OOP seperti encapsulation, inheritance, abstraction, polymorphism, exception handling, dan collection. Saran pengembangan ke depan adalah notifikasi email, audit log, dan deployment online. Terima kasih, wassalamualaikum wr. wb."

### Poin penjelasan yang harus Salsa sebutkan
- Alur klaim: submit bukti -> PENDING -> admin verifikasi.
- Aturan bisnis: hanya 1 klaim disetujui; claim lain ditolak.
- Dampak approve: claim APPROVED, report RETURNED, notifikasi terkirim.
- Hasil pengujian: 12/12 Pass.
- Penutup: kesimpulan + saran pengembangan.

---

## 4. Checklist Singkat Sebelum Tampil

- [ ] MySQL aktif dan `findit_db` siap.
- [ ] Aplikasi sudah jalan di `http://localhost:8080/login`.
- [ ] Akun admin & member bisa login.
- [ ] Data laporan temuan (penemu demo) sudah disiapkan.
- [ ] Tanggal laporan hilang saat demo disamakan agar skor matching 100%.
- [ ] Browser zoom 110-125% agar teks terbaca.
- [ ] Siapkan fallback screenshot `bukti-pengujian/` jika demo error.

## 5. Jika Terjadi Masalah Saat Demo

| Masalah | Solusi cepat |
|---|---|
| Port 8080 sudah dipakai | Cek proses: `netstat -ano | findstr :8080`, lalu hentikan PID lama atau jalankan di port lain. |
| `mvn` tidak dikenali | Jalankan lewat `run-maven-jdk21.cmd` dari folder proyek. |
| DB tidak konek | Pastikan MySQL XAMPP aktif dan kredensial `application.properties` benar. |
| Matching tidak muncul | Samakan nama/kategori/lokasi/tanggal laporan hilang dengan laporan temuan. |
| Aksi admin gagal dibuka saat login member | Itu benar (akses dibatasi role/403) — jelaskan sebagai bukti security. |
