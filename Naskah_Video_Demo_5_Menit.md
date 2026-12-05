# Naskah Video Demo — FindIt (UAS PBO D08)

**Target durasi:** 5 menit 00 detik (maksimal 5 menit)
**Format:** rekaman layar 1920×1080 + voice-over
**Aplikasi:** FindIt — Smart Lost & Found Management System
**Kelas:** G — Kelompok 7
**Anggota:** Taufik Sabillah (257006111221), Muhamad Rifqi Revanza (257006111204), Salsa Januar Rizky (257006111194)
**Dosen:** Rohmat Gunawan, M.T.

> Naskah ini untuk **video demo**, bukan presentasi tatap muka. Semua waktu sudah dipetakan agar total tidak melewati 5 menit.

---

## 1. Peta Waktu & Shot List

| Waktu | Durasi | Visual | Isi |
|---|---:|---|---|
| 0:00–0:15 | 15 dtk | Slide 1 — Judul | Identitas kelompok dan nama aplikasi |
| 0:15–0:40 | 25 dtk | Slide 2 — Latar Belakang | Masalah, solusi, target pengguna |
| 0:40–1:00 | 20 dtk | Slide 3 — OOA | Aktor, FR/NFR, use case |
| 1:00–1:20 | 20 dtk | Slide 4 — OOD | Class diagram, relasi, sequence/activity |
| 1:20–1:40 | 20 dtk | Slide 5 — Implementasi OOP | 4 pilar + collection + exception |
| 1:40–2:00 | 20 dtk | Slide 6 — Arsitektur | Stack, layer, rumus smart matching |
| 2:00–2:10 | 10 dtk | Slide 7 — Tampilan | Transisi ke demo |
| 2:10–4:15 | 125 dtk | Rekaman aplikasi | Login → laporan → matching → klaim → verifikasi admin → notifikasi |
| 4:15–4:35 | 20 dtk | Slide 8 — Pengujian | 12 skenario, 12 pass |
| 4:35–4:48 | 13 dtk | Slide 9 — Pembagian Tugas | Tugas tiap anggota |
| 4:48–5:00 | 12 dtk | Slide 10 — Kesimpulan | Ringkasan + saran + penutup |

**Total: 300 detik.**

---

## 2. Persiapan Sebelum Rekaman

### 2.1 Jalankan aplikasi

1. Jalankan **MySQL** dari XAMPP.
2. Buka terminal di `findit-web/`.
3. Jalankan:

```bat
set JAVA_HOME=C:\Program Files\Eclipse Adoptium\jdk-21.0.13.10002-hotspot
set PATH=C:\Users\Boy\Tools\apache-maven-3.9.9\bin;%PATH%
mvn spring-boot:run
```

4. Buka `http://localhost:8080/login`.
5. Pastikan akun demo bisa login:
   - Admin: `admin@findit.local` / `admin123`
   - Member: `member@findit.local` / `member123`

### 2.2 Siapkan data demo (wajib, lakukan sebelum merekam)

Tujuannya agar saat rekaman **smart matching langsung menghasilkan skor 100%**.

1. **Daftarkan akun member kedua** di `/register`:
   - Nama: `Penemu Demo`
   - Email: `penemu@findit.local`
   - No. HP: `081200000002`
   - Password: `member123`
2. Login sebagai `penemu@findit.local`.
3. Buat **laporan barang temuan** dengan data berikut:

| Field | Nilai |
|---|---|
| Nama Barang | `Dompet Kulit Hitam` |
| Kategori | `Dompet/Tas` |
| Lokasi Ditemukan | `Perpustakaan Lantai 2` |
| Tanggal Ditemukan | tanggal hari ini |
| Lokasi Penyimpanan | `Pos Satpam Gedung A` |
| Deskripsi | `Dompet kulit hitam berisi kartu mahasiswa dan uang tunai.` |
| Foto | opsional, gunakan foto barang Netral |

4. Simpan, lalu **logout**.

> Data ini sengaja dibuat oleh akun berbeda supaya alur klaim terlihat realistis: satu member menemukan, member lain mengklaim.

### 2.3 Saat merekam, buat laporan hilang dengan data yang sama

| Field | Nilai |
|---|---|
| Nama Barang | `Dompet Kulit Hitam` |
| Kategori | `Dompet/Tas` |
| Lokasi Terakhir Dilihat | `Perpustakaan Lantai 2` |
| Tanggal Hilang | **sama dengan tanggal laporan temuan** |
| Detail Lokasi Terakhir | `Meja baca dekat jendela` |
| Deskripsi | `Dompet kulit hitam, berisi kartu mahasiswa dan uang tunai.` |

Dengan nama, kategori, lokasi, dan tanggal yang sama, skor matching menjadi **100%**.

### 2.4 Checklist sebelum menekan Record

- [ ] Browser zoom 110–125% agar teks terbaca di video.
- [ ] Bookmark bar disembunyikan (`Ctrl+Shift+B`).
- [ ] Tab lain ditutup; notifikasi Windows dimatikan.
- [ ] Data demo sudah ada dan sudah diuji sekali (dry run).
- [ ] Folder `bukti-pengujian/` siap jika perlu fallback screenshot.
- [ ] Microphone diuji 10 detik; tidak ada suara kipas/AC.
- [ ] Rekaman dibuat per segmen, lalu digabung saat editing (lebih aman daripada satu take).

---

## 3. Naskah Lengkap per Segmen

### Segmen 1 — 0:00–0:15 — Slide 1: Judul

**Visual:** Slide judul FindIt, nama kelompok dan anggota.

**Narasi:**

> Assalamualaikum. Kami Kelompok 7 Kelas G, dengan anggota Taufik Sabillah, Muhamad Rifqi Revanza, dan Salsa Januar Rizky. Ini **FindIt**, aplikasi Smart Lost and Found Management System untuk Tema D08.

**Catatan:** Ucapkan perlahan. Jangan buru-buru menyebut tiga nama.

---

### Segmen 2 — 0:15–0:40 — Slide 2: Latar Belakang & Tujuan

**Visual:** Slide “Latar Belakang & Tujuan”.

**Narasi:**

> Barang hilang di kampus sering dilaporkan lewat grup chat dan pengumuman, sehingga informasi tersebar, sulit dicari, dan rawan klaim palsu. **FindIt** menyatukan laporan barang hilang dan temuan dalam satu platform, lengkap dengan pencarian, smart matching, serta klaim yang diverifikasi admin.

**Catatan:** Tekankan kata “tersebar”, “sulit dicari”, dan “klaim palsu”.

---

### Segmen 3 — 0:40–1:00 — Slide 3: Hasil OOA

**Visual:** Slide “Hasil OOA”.

**Narasi:**

> Pada tahap OOA, kami menetapkan dua aktor: **Member** dan **Admin**. Member membuat laporan dan mengajukan klaim; admin memverifikasi klaim dan memantau laporan. Ada 12 kebutuhan fungsional, lima nonfungsional, dan 13 use case. Tiga skenario utama: membuat laporan hilang, mengajukan klaim, dan verifikasi klaim.

**Catatan:** Tunjuk tabel aktor saat menyebut Member/Admin, lalu tabel FR/NFR.

---

### Segmen 4 — 1:00–1:20 — Slide 4: Hasil OOD

**Visual:** Slide “Hasil OOD”.

**Narasi:**

> Hasil OOD dituangkan dalam design class diagram berisi dua belas kelas. Terlihat inheritance antara **User** dengan **Member** dan **Admin**, serta **Report** dengan **LostReport** dan **FoundReport**. Relasinya mencakup association, aggregation, dan dependency ke service. Alurnya kami gambarkan dalam tiga sequence diagram dan dua activity diagram.

**Catatan:** Sebut “dua belas kelas” dengan jelas; ini angka yang dicek dosen.

---

### Segmen 5 — 1:20–1:40 — Slide 5: Implementasi OOP

**Visual:** Slide “Implementasi OOP”. Jika ingin lebih meyakinkan, tampilkan potongan kode `User.java` dan `Report.java` selama 3–4 detik.

**Narasi:**

> Di kode Java, **encapsulation** terlihat dari atribut private dan getter-setter. **Inheritance** dan **abstraction** diterapkan pada abstract class User dan Report. **Polymorphism** muncul lewat method `displayDashboard` dan `getSummary` yang di-override. Kami juga memakai collection, constructor, serta exception handling khusus seperti `ValidationException` dan `DuplicateClaimException`.

**Catatan:** Jangan tampilkan seluruh file; cukup 10–15 baris yang relevan.

---

### Segmen 6 — 1:40–2:00 — Slide 6: Arsitektur & Stack

**Visual:** Slide “Arsitektur & Stack Teknis”.

**Narasi:**

> Aplikasi dibangun dengan Java 17, Spring Boot 3.3.5, Thymeleaf, dan MySQL. Arsitekturnya berlapis: controller, service, repository, lalu entity. Smart matching menghitung skor dari nama 35 persen, kategori 25 persen, lokasi 20 persen, dan tanggal 20 persen. Kandidat muncul jika skor minimal 70 persen.

**Catatan:** Rumus bobot wajib disebut karena ini bagian “logika bisnis”.

---

### Segmen 7 — 2:00–2:10 — Slide 7: Tampilan Aplikasi

**Visual:** Slide “Tampilan Aplikasi”, lalu cepat pindah ke browser.

**Narasi:**

> Berikut tampilan aplikasi. Langsung saya tunjukkan alur utama dari sisi member dan admin.

**Catatan:** Ini jembatan ke demo. Jangan berhenti terlalu lama di slide ini.

---

### Segmen 8 — 2:10–4:15 — Demo Aplikasi

**Visual:** Rekaman layar penuh. Ikuti skrip klik di bagian 4.

**Narasi demo (total ±125 detik):**

> Saya login sebagai member. Setelah masuk, dashboard menampilkan ringkasan laporan saya.
>
> Saya buat laporan kehilangan dompet. Isi nama barang, kategori, lokasi, tanggal, dan deskripsi.
>
> Begitu laporan disimpan, smart matching langsung berjalan. Di detail laporan muncul kandidat kecocokan dengan skor **seratus persen**, dan status berubah menjadi **MATCHED**.
>
> Kandidat ini mengarah ke laporan temuan dari member lain.
>
> Sebagai pemilik, saya ajukan klaim dengan bukti kepemilikan. Status barang berubah menjadi **CLAIMED**, dan admin menerima notifikasi.
>
> Sekarang saya login sebagai admin untuk memverifikasi.
>
> Admin membuka menu Verifikasi Klaim, membaca bukti, lalu menekan **Approve**. Sistem menandai klaim disetujui dan barang berstatus **RETURNED**.
>
> Kembali sebagai member, notifikasi menunjukkan klaim disetujui. Alur dari laporan, matching, klaim, sampai verifikasi selesai.

**Catatan:** Jeda singkat setiap kali halaman berpindah. Jangan mengetik terlalu lama; gunakan cut saat editing.

---

### Segmen 9 — 4:15–4:35 — Slide 8: Hasil Pengujian

**Visual:** Slide “Hasil Pengujian”.

**Narasi:**

> Pengujian dilakukan pada dua belas skenario: registrasi, login, pembuatan laporan, validasi form, upload tidak valid, smart matching, klaim, klaim duplikat, verifikasi admin, dan otorisasi role. Hasilnya **dua belas lulus, nol gagal**. Bukti screenshot tersedia di folder `bukti-pengujian`.

**Catatan:** Tunjukkan angka 12/12/0/0 di slide.

---

### Segmen 10 — 4:35–4:48 — Slide 9: Pembagian Tugas

**Visual:** Slide “Pembagian Tugas Kelompok”.

**Narasi:**

> Pembagian tugas: **Taufik** menangani OOA, autentikasi, dan dokumen Bab I–II. **Rifqi** menangani OOD, CRUD laporan, dan database. **Salsa** menangani matching, klaim, pengujian, dan Bab IV–V.

**Catatan:** Pastikan pembagian ini sesuai kesepakatan final kelompok.

---

### Segmen 11 — 4:48–5:00 — Slide 10: Kesimpulan

**Visual:** Slide “Kesimpulan & Saran”.

**Narasi:**

> Kesimpulannya, FindIt berhasil menerapkan OOA, OOD, dan OOP pada aplikasi yang berjalan. Saran pengembangan: notifikasi email, audit log, dan deployment cloud. Terima kasih.

**Catatan:** Akhiri dengan layar judul atau logo FindIt. Jangan melebihi 5:00.

---

## 4. Skrip Klik Demo (Rekam Sesuai Urutan Ini)

> **Penting:** Lakukan sekali sebagai latihan (dry run) sebelum merekam. Catat ID laporan yang muncul agar alur cepat.

### 4.1 Login member — 12 detik

1. Buka `http://localhost:8080/login`.
2. Isi `member@findit.local` / `member123`.
3. Klik **Login**.
4. Tampilkan dashboard member ±3 detik.

### 4.2 Buat laporan hilang — 23 detik

1. Klik **Laporkan Barang Hilang**.
2. Isi form (boleh sudah disiapkan, lalu cut saat mengetik):
   - Nama Barang: `Dompet Kulit Hitam`
   - Kategori: `Dompet/Tas`
   - Lokasi Terakhir Dilihat: `Perpustakaan Lantai 2`
   - Tanggal Hilang: **sama dengan tanggal laporan temuan**
   - Detail Lokasi: `Meja baca dekat jendela`
   - Deskripsi: `Dompet kulit hitam, berisi kartu mahasiswa dan uang tunai.`
3. Klik **Simpan Laporan**.
4. Halaman **Laporan Saya** muncul dengan pesan “Laporan berhasil dibuat.”

### 4.3 Tunjukkan smart matching — 20 detik

1. Pada baris laporan baru, klik **Detail**.
2. Tunjukkan status **MATCHED**.
3. Gulir ke panel **Kandidat Kecocokan**.
4. Tunjukkan skor **100%** dan nama `Dompet Kulit Hitam`.
5. Klik nama kandidat untuk membuka laporan temuan.

### 4.4 Ajukan klaim — 25 detik

1. Di halaman detail laporan temuan, klik **Ajukan Klaim**.
2. Isi **Bukti Kepemilikan**:
   > Dompet ini milik saya. Di dalamnya ada kartu mahasiswa atas nama Member Demo dan uang tunai di kantong dalam.
3. Klik **Kirim Klaim**.
4. Tunjukkan alert “Klaim berhasil diajukan. Menunggu verifikasi admin.”
5. Tunjukkan status laporan berubah menjadi **CLAIMED**.

### 4.5 Login admin — 15 detik

1. Klik **Logout**.
2. Login `admin@findit.local` / `admin123`.
3. Dari dashboard admin, klik **Verifikasi Klaim**.

### 4.6 Setujui klaim — 20 detik

1. Temukan baris klaim untuk `Dompet Kulit Hitam` milik `Member Demo`.
2. Isi catatan: `Bukti sesuai. Silakan ambil di Pos Satpam Gedung A.`
3. Klik **Approve**.
4. Tunjukkan alert “Keputusan klaim berhasil disimpan.”
5. Tunjukkan status klaim **APPROVED** dan laporan **RETURNED**.

### 4.7 Tunjukkan notifikasi member — 10 detik

1. Klik **Logout**, login kembali sebagai `member@findit.local`.
2. Buka menu **Notifikasi**.
3. Tunjukkan pesan klaim disetujui.
4. (Opsional) buka detail laporan dan tunjukkan status **RETURNED**.

**Total demo: ±125 detik.**

---

## 5. Narasi Bersih untuk Teleprompter

> Assalamualaikum. Kami Kelompok 7 Kelas G, dengan anggota Taufik Sabillah, Muhamad Rifqi Revanza, dan Salsa Januar Rizky. Ini FindIt, aplikasi Smart Lost and Found Management System untuk Tema D08.
>
> Barang hilang di kampus sering dilaporkan lewat grup chat dan pengumuman, sehingga informasi tersebar, sulit dicari, dan rawan klaim palsu. FindIt menyatukan laporan barang hilang dan temuan dalam satu platform, lengkap dengan pencarian, smart matching, serta klaim yang diverifikasi admin.
>
> Pada tahap OOA, kami menetapkan dua aktor: Member dan Admin. Member membuat laporan dan mengajukan klaim; admin memverifikasi klaim dan memantau laporan. Ada 12 kebutuhan fungsional, lima nonfungsional, dan 13 use case. Tiga skenario utama: membuat laporan hilang, mengajukan klaim, dan verifikasi klaim.
>
> Hasil OOD dituangkan dalam design class diagram berisi dua belas kelas. Terlihat inheritance antara User dengan Member dan Admin, serta Report dengan LostReport dan FoundReport. Relasinya mencakup association, aggregation, dan dependency ke service. Alurnya kami gambarkan dalam tiga sequence diagram dan dua activity diagram.
>
> Di kode Java, encapsulation terlihat dari atribut private dan getter-setter. Inheritance dan abstraction diterapkan pada abstract class User dan Report. Polymorphism muncul lewat method displayDashboard dan getSummary yang di-override. Kami juga memakai collection, constructor, serta exception handling khusus seperti ValidationException dan DuplicateClaimException.
>
> Aplikasi dibangun dengan Java 17, Spring Boot 3.3.5, Thymeleaf, dan MySQL. Arsitekturnya berlapis: controller, service, repository, lalu entity. Smart matching menghitung skor dari nama 35 persen, kategori 25 persen, lokasi 20 persen, dan tanggal 20 persen. Kandidat muncul jika skor minimal 70 persen.
>
> Berikut tampilan aplikasi. Langsung saya tunjukkan alur utama dari sisi member dan admin.
>
> Saya login sebagai member. Setelah masuk, dashboard menampilkan ringkasan laporan saya. Saya buat laporan kehilangan dompet. Isi nama barang, kategori, lokasi, tanggal, dan deskripsi. Begitu laporan disimpan, smart matching langsung berjalan. Di detail laporan muncul kandidat kecocokan dengan skor seratus persen, dan status berubah menjadi MATCHED. Kandidat ini mengarah ke laporan temuan dari member lain. Sebagai pemilik, saya ajukan klaim dengan bukti kepemilikan. Status barang berubah menjadi CLAIMED, dan admin menerima notifikasi.
>
> Sekarang saya login sebagai admin untuk memverifikasi. Admin membuka menu Verifikasi Klaim, membaca bukti, lalu menekan Approve. Sistem menandai klaim disetujui dan barang berstatus RETURNED. Kembali sebagai member, notifikasi menunjukkan klaim disetujui. Alur dari laporan, matching, klaim, sampai verifikasi selesai.
>
> Pengujian dilakukan pada dua belas skenario: registrasi, login, pembuatan laporan, validasi form, upload tidak valid, smart matching, klaim, klaim duplikat, verifikasi admin, dan otorisasi role. Hasilnya dua belas lulus, nol gagal. Bukti screenshot tersedia di folder bukti-pengujian.
>
> Pembagian tugas: Taufik menangani OOA, autentikasi, dan dokumen Bab I–II. Rifqi menangani OOD, CRUD laporan, dan database. Salsa menangani matching, klaim, pengujian, dan Bab IV–V.
>
> Kesimpulannya, FindIt berhasil menerapkan OOA, OOD, dan OOP pada aplikasi yang berjalan. Saran pengembangan: notifikasi email, audit log, dan deployment cloud. Terima kasih.

---

## 6. Opsi Pembagian Suara

Satu narrator paling aman untuk konsistensi. Jika kelompok ingin semua anggota tampil, gunakan pembagian ini:

| Segmen | Suara |
|---|---|
| 1–4 (0:00–1:20) | Taufik |
| 5–7 (1:20–2:10) | Rifqi |
| 8 (2:10–4:15) | Salsa |
| 9–11 (4:15–5:00) | Salsa |

Ketiga nama tetap muncul di slide judul dan slide pembagian tugas.

---

## 7. Tips Rekaman & Editing

1. **Rekam per segmen.** Jika salah, ulangi satu segmen saja.
2. **Gunakan cut saat mengetik.** Ketik perlahan di awal, lalu potong bagian yang terlalu lama.
3. **Zoom browser 110–125%.** Pastikan teks form dan status terbaca di video 1080p.
4. **Sorot kursor.** Aktifkan penyorotan klik di OBS atau tambahkan efek zoom saat editing.
5. **Jangan tampilkan data pribadi.** Gunakan akun demo dan data fiktif.
6. **Audio lebih penting daripada visual.** Rekam narasi terpisah jika ruangan bising, lalu sinkronkan.
7. **Tambahkan subtitle Indonesia.** Ini membantu dosen menilai tanpa harus menaikkan volume.
8. **Cek durasi akhir.** Harus ≤ 5:00. Jika lebih, potong bagian demo yang mengetik, bukan bagian penjelasan OOP.
9. **Ekspor MP4 H.264, 1080p, 30 fps.**
10. **Upload ke YouTube/Google Drive dengan akses publik**, lalu isi tautannya di `03_Link_Video.txt`.

---

## 8. Jika Demo Gagal Saat Rekaman

| Masalah | Solusi cepat |
|---|---|
| Matching tidak muncul | Pastikan nama, kategori, lokasi, dan tanggal laporan hilang sama dengan laporan temuan; buat ulang laporan hilang. |
| Skor di bawah 100% | Tanggal berbeda. Samakan tanggal, atau buat ulang laporan temuan dengan tanggal yang sama. |
| Klaim ditolak sistem | Pastikan laporan temuan berstatus OPEN/MATCHED, bukan RETURNED/CLOSED; gunakan akun member yang berbeda dari penemu. |
| Halaman admin tidak bisa dibuka | Login sebagai admin, bukan member. Member akan mendapat 403 (ini justru bukti otorisasi). |
| Aplikasi error saat upload | Rekam tanpa foto; upload bersifat opsional. |
| Waktu habis | Gunakan screenshot dari `bukti-pengujian/` untuk segmen demo, lalu narasikan alurnya. |

---

## 9. Checklist Akhir Sebelum Upload

- [ ] Durasi video ≤ 5 menit.
- [ ] Identitas kelompok dan judul project muncul.
- [ ] Masalah dan solusi dijelaskan.
- [ ] Konsep PBO dijelaskan dengan contoh kode/kelas.
- [ ] Demo fitur utama berjalan: laporan, matching, klaim, verifikasi admin, notifikasi.
- [ ] Hasil pengujian 12/12 disebutkan.
- [ ] Pembagian tugas disebutkan.
- [ ] Kesimpulan dan saran ada.
- [ ] Audio jelas, tidak ada data pribadi.
- [ ] Link video sudah diisi di `03_Link_Video.txt` dan bisa dibuka tanpa login.
