# Design: Masukkan Diagram & Screenshot ke Laporan PDF

## Intent
Soal UAS PBO 2026 mensyaratkan diagram (Use Case, Conceptual Class, Design Class, 3 Sequence, 2 Activity, ERD) dan tampilan aplikasi di BAB IV. Laporan saat ini hanya memuat narasi/tabel dan 1 gambar (logo). Tujuan perubahan ini: memasukkan diagram asli dan screenshot bukti ke `01_Laporan_Project.pdf` tanpa mengubah tema D08, identitas kelompok, atau isi laporan lainnya.

## Approaches
- **A (dipilih):** Render 9 blok Mermaid yang sudah ada di `OOA_OOD_Rancangan.md` menjadi PNG dengan `mermaid-cli` lewat `npx` (sementara, bukan dependency proyek), lalu sisipkan sebagai gambar berskala dengan caption di bagian terkait. Screenshot existing dari `bukti-pengujian/` disisipkan di BAB IV.
- **B:** Menggambar ulang diagram manual dengan SVG/ReportLab. Ditolak: tidak mengikuti source Mermaid, rawainkonsisten, dan lebih lama.
- **C:** Membiarkan tabel ringkasan saja. Ditolak: ini yang menjadi gap saat pengecekan syarat.

## Parts
- Ekstrak 9 blok Mermaid sesuai urutan: UC diagram, Conceptual Class, Design Class, SD-01, SD-02, SD-03, AD-01, AD-02, ERD.
- Render ke `AppData/Local/Temp/opencode/diagrams/*.png`.
- Modifikasi generator PDF: helper `figure(path, caption)` yang menskalakan gambar ke maksimal 16 cm lebar dan 9 cm tinggi agar tidak melewati frame A4.
- Penempatan: Gambar 2.1/2.2 di BAB II; Gambar 3.1–3.7 di BAB III; Gambar 4.1–4.6 (screenshot) di BAB IV subsection baru `4.5 Tampilan Aplikasi`; kendala implementasi menjadi `4.6`.
- Screenshot yang dipilih: login/register, dashboard member, dashboard admin, form laporan, detail + matching, form klaim, verifikasi admin.
- Regenerate PDF, salin ke `C:\Users\Boy\Downloads\01_Laporan_Project.pdf`, rebuild arsip, verifikasi jumlah gambar dan teks.

## Constraints
- A4, margin 2,5 cm; hindari `LayoutError` dengan batas tinggi gambar.
- Tanpa dependency baru di `pom.xml`/`package.json`.
- Tidak mengubah file source aplikasi, PPTX, atau `03_Link_Video.txt` dalam scope ini.

## Non-goals
- Membuat link video asli, mengubah ekstensi arsip jadi RAR asli, atau menyamakan penomoran UC — dilakukan setelah ini bila disetujui.
