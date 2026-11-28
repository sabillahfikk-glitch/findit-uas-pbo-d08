# Draft OOA & OOD — Smart Lost and Found Management System (D08)

> **Status:** Draft rancangan untuk UAS PBO Semester Ganjil 2026/2027.  
> **Sumber ketentuan:** `Soal UAS PBO (2026).pdf`.  
> **Catatan:** Bagian yang ditandai **[Asumsi desain]** adalah keputusan kelompok, bukan ketentuan dari soal UAS. Sesuaikan kembali dengan PDF/ketentuan dosen sebelum dikumpulkan.

## Ringkasan Konfigurasi Project

| Item | Keputusan |
|---|---|
| Tema | D08 — Smart Lost and Found Management System |
| Platform | Web Application **[Asumsi desain]** |
| Bahasa | Java (diutamakan oleh soal) |
| Framework | Spring Boot **[Asumsi desain]** |
| Database | MySQL **[Asumsi desain]** |
| Template UI | Thymeleaf + Bootstrap **[Asumsi desain]** |
| Build tool | Maven **[Asumsi desain]** |
| Anggota kelompok | 3 orang |
| Nama aplikasi | **FindIt — Smart Lost & Found** **[Asumsi desain]** |

---

## BAB II — Object-Oriented Analysis (OOA)

### 2.1 Analisis Permasalahan

Di lingkungan kampus, barang pribadi seperti dompet, kartu identitas, laptop, charger, kunci, dan tas sering hilang atau tertinggal. Pelaporan dan pencarian barang saat ini umumnya dilakukan melalui grup pesan, media sosial, pengumuman manual, atau bertanya langsung ke petugas. Mekanisme ini menimbulkan masalah:

1. **Informasi tersebar** — laporan hilang/ditemukan tidak tersentralisasi.
2. **Sulit mencari laporan lama** — tidak ada pencarian/filter terstruktur.
3. **Pencocokan lambat** — barang ditemukan sulit dihubungkan dengan laporan kehilangan yang relevan.
4. **Verifikasi kepemilikan lemah** — tidak ada alur klaim dan bukti kepemilikan yang tercatat.
5. **Status tidak jelas** — pemilik sulit mengetahui apakah barang sudah ditemukan, diklaim, atau diserahkan.

### 2.2 Tujuan Pengembangan Aplikasi

1. Menyediakan platform web terpusat untuk pelaporan barang hilang dan ditemukan.
2. Mempermudah pencarian barang berdasarkan nama, kategori, lokasi, dan tanggal.
3. Membantu mencocokkan laporan kehilangan dan penemuan secara otomatis.
4. Menyediakan alur klaim kepemilikan yang dapat diverifikasi admin.
5. Memberikan status laporan/barang yang transparan dan terdokumentasi.
6. Menyediakan dashboard ringkasan untuk pemantauan pengelolaan laporan.

### 2.3 Identifikasi Aktor

| Aktor | Deskripsi | Hak akses utama |
|---|---|---|
| **Member** (User terdaftar) | Mahasiswa, dosen, staf, atau pengunjung kampus yang memiliki akun. | Registrasi/login, membuat laporan hilang/ditemukan, mengunggah foto, mencari/filter, melihat hasil matching, mengajukan klaim, melihat notifikasi, melihat status laporan miliknya. |
| **Admin** | Pengelola sistem/petugas lost & found. | Login, mengelola laporan, memverifikasi/menolak klaim, mengubah status barang/laporan, mengelola data pengguna, melihat dashboard/statistik. |

**[Asumsi desain]** Peran `Petugas` digabung ke `Admin` agar desain sederhana dan konsisten. Jika dosen mengharuskan 3 aktor, tambahkan `Petugas` sebagai aktor terpisah dengan hak kelola barang fisik dan serah terima.

### 2.4 Aturan Bisnis

| ID | Aturan Bisnis |
|---|---|
| BR-01 | Pengguna harus memiliki akun dan login untuk membuat laporan atau klaim. |
| BR-02 | Setiap laporan hilang/ditemukan wajib memiliki nama barang, kategori, lokasi, tanggal kejadian, dan deskripsi. |
| BR-03 | Foto barang bersifat opsional tetapi direkomendasikan; format yang diterima: JPG/PNG, ukuran maksimal 2 MB. **[Asumsi desain]** |
| BR-04 | Satu laporan ditemukan dapat memiliki lebih dari satu klaim, tetapi hanya satu klaim yang dapat disetujui. |
| BR-05 | Klaim hanya dapat diajukan untuk laporan ditemukan dengan status `OPEN` atau `MATCHED`. |
| BR-06 | Admin wajib memeriksa bukti kepemilikan sebelum menyetujui/menolak klaim. |
| BR-07 | Saat klaim disetujui, status klaim menjadi `APPROVED`, klaim lain pada laporan yang sama menjadi `REJECTED`, dan status laporan/barang menjadi `RETURNED`. |
| BR-08 | Sistem menjalankan smart matching saat laporan hilang/ditemukan dibuat atau diperbarui; kecocokan dengan skor >= 70% ditampilkan sebagai kandidat. **[Asumsi desain]** |
| BR-09 | Status laporan mengikuti alur yang valid: `OPEN` → `MATCHED` → `CLAIMED` → `RETURNED`/`CLOSED`; admin dapat menutup laporan yang tidak valid. **[Asumsi desain]** |
| BR-10 | Password pengguna tidak disimpan dalam teks asli; harus di-hash. **[Asumsi desain]** |

### 2.5 Kebutuhan Fungsional

| Kode | Kebutuhan Fungsional | Aktor |
|---|---|---|
| FR-01 | Sistem menyediakan registrasi akun dengan validasi data. | Member |
| FR-02 | Sistem menyediakan login dan logout. | Member, Admin |
| FR-03 | Member dapat membuat laporan barang hilang. | Member |
| FR-04 | Member dapat membuat laporan barang ditemukan. | Member |
| FR-05 | Member dapat mengunggah foto barang pada laporan. | Member |
| FR-06 | Pengguna dapat mencari dan memfilter laporan berdasarkan nama, kategori, lokasi, dan tanggal. | Member, Admin |
| FR-07 | Sistem menghitung dan menampilkan kandidat kecocokan antara laporan hilang dan ditemukan. | Sistem |
| FR-08 | Member dapat mengajukan klaim kepemilikan pada laporan barang ditemukan. | Member |
| FR-09 | Admin dapat memverifikasi, menyetujui, atau menolak klaim. | Admin |
| FR-10 | Admin dapat mengelola status laporan/barang. | Admin |
| FR-11 | Sistem mengirim notifikasi in-app ketika ada kecocokan atau perubahan status klaim. | Sistem |
| FR-12 | Admin dapat melihat dashboard statistik laporan dan klaim. | Admin |

### 2.6 Kebutuhan Nonfungsional

| Kode | Kebutuhan Nonfungsional | Keterangan |
|---|---|---|
| NFR-01 | **Usability** | Antarmuka web mudah digunakan, responsif untuk desktop dan mobile browser. |
| NFR-02 | **Security** | Password di-hash; akses halaman dibatasi berdasarkan role; input divalidasi di sisi server. |
| NFR-03 | **Reliability** | Data laporan, klaim, dan status tersimpan konsisten di database MySQL; error ditangani dengan exception handling. |
| NFR-04 | **Maintainability** | Kode mengikuti struktur MVC/layered architecture dan prinsip OOP agar mudah dikembangkan. **[Asumsi desain]** |
| NFR-05 | **Performance** | Pencarian dan tampilan daftar laporan merespons dalam waktu wajar untuk skala data kampus. **[Asumsi desain]** |

### 2.7 Use Case Diagram

```mermaid
flowchart LR
    Member((Member))
    Admin((Admin))

    subgraph System[FindIt - Smart Lost and Found System]
        UC1([Register])
        UC2([Login / Logout])
        UC3([Create Lost Report])
        UC4([Create Found Report])
        UC5([Upload Item Photo])
        UC6([Search & Filter Reports])
        UC7([View Match Candidates])
        UC8([Submit Claim])
        UC9([View Notifications])
        UC10([Manage Reports])
        UC11([Verify Claim])
        UC12([Manage Users])
        UC13([View Dashboard])
    end

    Member --> UC1
    Member --> UC2
    Member --> UC3
    Member --> UC4
    Member --> UC5
    Member --> UC6
    Member --> UC7
    Member --> UC8
    Member --> UC9

    Admin --> UC2
    Admin --> UC6
    Admin --> UC10
    Admin --> UC11
    Admin --> UC12
    Admin --> UC13

    UC3 -. include .-> UC5
    UC4 -. include .-> UC5
    UC8 -. include .-> UC2
    UC11 -. include .-> UC2
```

### 2.8 Use Case Scenario (Minimal 3)

#### UC-03 — Create Lost Report

| Elemen | Deskripsi |
|---|---|
| Aktor | Member |
| Deskripsi | Member membuat laporan barang hilang. |
| Prasyarat | Member sudah login. |
| Postkondisi sukses | Laporan hilang tersimpan, status `OPEN`, sistem menjalankan smart matching. |
| Alur utama | 1. Member membuka menu "Laporkan Barang Hilang". 2. Sistem menampilkan form laporan. 3. Member mengisi nama barang, kategori, deskripsi, lokasi, tanggal hilang, dan opsional foto. 4. Member menekan "Simpan". 5. Sistem memvalidasi input. 6. Sistem menyimpan laporan. 7. Sistem menjalankan smart matching terhadap laporan ditemukan. 8. Sistem menampilkan hasil simpan dan kandidat kecocokan. |
| Alur alternatif | 5a. Input tidak valid/kosong — sistem menampilkan pesan error dan tidak menyimpan. 5b. File foto melebihi batas/format salah — sistem menolak upload dan meminta file valid. |
| Alur pengecualian | 6a. Koneksi database gagal — sistem menampilkan pesan gagal dan mencatat exception. |

#### UC-08 — Submit Claim

| Elemen | Deskripsi |
|---|---|
| Aktor | Member |
| Deskripsi | Member mengajukan klaim kepemilikan atas barang ditemukan. |
| Prasyarat | Member login; laporan ditemukan berstatus `OPEN`/`MATCHED`. |
| Postkondisi sukses | Klaim tersimpan dengan status `PENDING`; admin menerima notifikasi klaim baru. |
| Alur utama | 1. Member membuka detail laporan barang ditemukan. 2. Member menekan "Ajukan Klaim". 3. Sistem menampilkan form bukti kepemilikan. 4. Member mengisi deskripsi bukti/ciri khusus. 5. Member mengirim klaim. 6. Sistem memvalidasi data. 7. Sistem menyimpan klaim berstatus `PENDING`. 8. Sistem memberi notifikasi ke admin dan konfirmasi ke member. |
| Alur alternatif | 2a. Barang sudah `RETURNED`/`CLOSED` — tombol klaim tidak tersedia. 6a. Bukti kosong — sistem meminta input bukti. |
| Alur pengecualian | 7a. Klaim duplikat oleh member yang sama pada laporan yang sama — sistem menolak dan menampilkan pesan. **[Asumsi desain]** |

#### UC-11 — Verify Claim

| Elemen | Deskripsi |
|---|---|
| Aktor | Admin |
| Deskripsi | Admin memverifikasi klaim kepemilikan barang. |
| Prasyarat | Admin login; ada klaim berstatus `PENDING`. |
| Postkondisi sukses | Status klaim diperbarui; status laporan/barang diperbarui; member diberi notifikasi. |
| Alur utama | 1. Admin membuka daftar klaim pending. 2. Admin memilih satu klaim. 3. Sistem menampilkan detail klaim, bukti, dan laporan terkait. 4. Admin memilih "Setujui" atau "Tolak" dan memberi catatan. 5. Sistem memvalidasi keputusan. 6. Sistem memperbarui status klaim. 7. Jika disetujui, sistem mengubah status laporan menjadi `RETURNED` dan menolak klaim lain pada laporan yang sama. 8. Sistem mengirim notifikasi ke member pengaju klaim. |
| Alur alternatif | 4a. Admin menolak klaim — status klaim `REJECTED`, laporan tetap `OPEN`/`MATCHED` kecuali sudah ada klaim lain yang disetujui. |
| Alur pengecualian | 6a. Gagal update database — sistem rollback/melaporkan error dan status tidak berubah parsial. |

### 2.9 Identifikasi Objek dan Kelas Konseptual

| Objek/Kelas Konseptual | Deskripsi | Atribut kunci (awal) |
|---|---|---|
| User | Pengguna sistem. | id, name, email, password, role |
| Member | User biasa pelapor/pencari/pengklaim. | inherited dari User |
| Admin | Pengelola sistem. | inherited dari User |
| Report | Laporan barang (konsep umum). | id, reportType, itemName, category, description, location, eventDate, imagePath, status |
| LostReport | Laporan barang hilang. | lostDate, lastSeenLocation |
| FoundReport | Laporan barang ditemukan. | foundDate, foundLocation, storageLocation |
| Claim | Pengajuan kepemilikan. | id, proofDescription, claimDate, status, reviewNote |
| MatchResult | Hasil pencocokan laporan. | id, lostReport, foundReport, score, createdAt |
| Notification | Notifikasi in-app. | id, message, type, isRead, createdAt |
| AuditLog (opsional) | Jejak aktivitas admin. | id, action, actor, timestamp |

### 2.10 Conceptual Class Diagram

```mermaid
classDiagram
    class User {
        +id
        +name
        +email
        +password
        +role
    }

    class Member
    class Admin

    class Report {
        +id
        +itemName
        +category
        +description
        +location
        +eventDate
        +imagePath
        +status
    }

    class LostReport {
        +lostDate
    }

    class FoundReport {
        +foundDate
        +storageLocation
    }

    class Claim {
        +id
        +proofDescription
        +claimDate
        +status
        +reviewNote
    }

    class MatchResult {
        +id
        +score
        +createdAt
    }

    class Notification {
        +id
        +message
        +isRead
        +createdAt
    }

    User <|-- Member
    User <|-- Admin
    Report <|-- LostReport
    Report <|-- FoundReport

    Member "1" --> "0..*" LostReport : creates
    Member "1" --> "0..*" FoundReport : creates
    Member "1" --> "0..*" Claim : submits
    FoundReport "1" --> "0..*" Claim : has
    LostReport "1" --> "0..*" MatchResult : matched
    FoundReport "1" --> "0..*" MatchResult : matched
    User "1" --> "0..*" Notification : receives
    Admin "1" --> "0..*" Claim : verifies
```

---

## BAB III — Object-Oriented Design (OOD)

### 3.1 Design Class Diagram

Diagram ini adalah rancangan desain (lebih detail dari conceptual). Minimal 6 kelas terpenuhi.

```mermaid
classDiagram
    direction LR

    class User {
        <<abstract>>
        -Long id
        -String name
        -String email
        -String passwordHash
        -Role role
        -LocalDateTime createdAt
        +getId() Long
        +getName() String
        +getEmail() String
        +getRole() Role
        +displayDashboard() String
    }

    class Member {
        -String phoneNumber
        +displayDashboard() String
        +createLostReport(...) LostReport
        +createFoundReport(...) FoundReport
        +submitClaim(...) Claim
    }

    class Admin {
        -String staffCode
        +displayDashboard() String
        +verifyClaim(claimId, decision, note) Claim
        +updateReportStatus(reportId, status) void
    }

    class Report {
        <<abstract>>
        -Long id
        -String itemName
        -String category
        -String description
        -String location
        -LocalDate eventDate
        -String imagePath
        -ReportStatus status
        -LocalDateTime createdAt
        +getSummary() String
        +validate() void
        +updateStatus(status) void
    }

    class LostReport {
        -String lastSeenDetail
        +getSummary() String
        +getReportType() String
    }

    class FoundReport {
        -String storageLocation
        +getSummary() String
        +getReportType() String
    }

    class Claim {
        -Long id
        -String proofDescription
        -ClaimStatus status
        -String reviewNote
        -LocalDateTime claimDate
        -LocalDateTime reviewedAt
        +approve(note) void
        +reject(note) void
        +isPending() boolean
    }

    class MatchResult {
        -Long id
        -double score
        -LocalDateTime createdAt
        +isStrongMatch() boolean
    }

    class Notification {
        -Long id
        -String message
        -NotificationType type
        -boolean isRead
        -LocalDateTime createdAt
        +markAsRead() void
    }

    class MatchingService {
        -double threshold
        +calculateScore(lost, found) double
        +findMatchesForLost(lost) List~MatchResult~
        +findMatchesForFound(found) List~MatchResult~
    }

    class ClaimService {
        +submitClaim(member, foundReport, proof) Claim
        +verifyClaim(admin, claim, decision, note) Claim
    }

    class ReportService {
        +createLostReport(member, dto) LostReport
        +createFoundReport(member, dto) FoundReport
        +searchReports(filter) List~Report~
    }

    User <|-- Member
    User <|-- Admin
    Report <|-- LostReport
    Report <|-- FoundReport

    Member "1" --> "0..*" Report : creates
    FoundReport "1" --> "0..*" Claim : receives
    Member "1" --> "0..*" Claim : submits
    Admin "0..1" --> "0..*" Claim : reviews
    LostReport "1" --> "0..*" MatchResult : has
    FoundReport "1" --> "0..*" MatchResult : has
    User "1" --> "0..*" Notification : receives

    ReportService ..> Report
    ReportService ..> MatchingService
    ClaimService ..> Claim
    ClaimService ..> Notification
    MatchingService ..> LostReport
    MatchingService ..> FoundReport
    MatchingService ..> MatchResult
```

### 3.2 Penjelasan Atribut, Method, Visibility, dan Hubungan

| Kelas | Atribut penting | Method penting | Visibility | Hubungan |
|---|---|---|---|---|
| `User` (abstract) | id, name, email, passwordHash, role | `displayDashboard()` (abstract), getter | Atribut `private`, method `public` | Superclass `Member`, `Admin` |
| `Member` | phoneNumber | `createLostReport()`, `createFoundReport()`, `submitClaim()` | private/public | Inheritance dari `User`; association ke `Report`, `Claim` |
| `Admin` | staffCode | `verifyClaim()`, `updateReportStatus()` | private/public | Inheritance dari `User`; association ke `Claim` |
| `Report` (abstract) | itemName, category, description, location, eventDate, imagePath, status | `validate()`, `updateStatus()`, `getSummary()` | private/protected/public sesuai kebutuhan | Superclass `LostReport`, `FoundReport` |
| `LostReport` | lastSeenDetail | `getSummary()`, `getReportType()` | private/public | Inheritance dari `Report`; association ke `MatchResult` |
| `FoundReport` | storageLocation | `getSummary()`, `getReportType()` | private/public | Inheritance dari `Report`; association ke `Claim`, `MatchResult` |
| `Claim` | proofDescription, status, reviewNote | `approve()`, `reject()`, `isPending()` | private/public | Association ke `Member`, `FoundReport`, `Admin` |
| `MatchResult` | score, createdAt | `isStrongMatch()` | private/public | Association ke `LostReport`, `FoundReport` |
| `Notification` | message, type, isRead | `markAsRead()` | private/public | Association ke `User` |
| `MatchingService` | threshold | `calculateScore()`, `findMatches...()` | private/public | Dependency ke report/match classes |
| `ClaimService` | — | `submitClaim()`, `verifyClaim()` | public | Dependency ke claim/notification |
| `ReportService` | — | `create...Report()`, `searchReports()` | public | Dependency ke report/matching |

**Penerapan konsep OOP yang direncanakan:**

| Konsep | Rencana penerapan |
|---|---|
| Encapsulation | Semua atribut entity/service dibuat `private`; akses lewat getter/setter/method bisnis. |
| Inheritance | `User` → `Member`, `Admin`; `Report` → `LostReport`, `FoundReport`. |
| Polymorphism | `displayDashboard()` berbeda di `Member`/`Admin`; `getSummary()`/`getReportType()` berbeda di `LostReport`/`FoundReport`; service dapat memproses `Report` secara polimorfik. |
| Abstraction | `User` dan `Report` dijadikan abstract class; service/repository interface dapat ditambahkan (`ReportRepository`, `ClaimRepository`) untuk abstraksi akses data. |
| Association | `Member` membuat `Report`; `Member` mengajukan `Claim`. |
| Aggregation/Composition | `FoundReport` memiliki banyak `Claim` (aggregation); `Report` memiliki data foto/path dan status lifecycle yang dikelola dalam konteks laporan (composition secara logis). **[Asumsi desain]** |
| Collection | `List<Report>`, `List<MatchResult>`, `List<Claim>`, `List<Notification>`. |
| Exception Handling | `ValidationException`, `ResourceNotFoundException`, `DuplicateClaimException`, `UnauthorizedAccessException`, `FileStorageException`. |

### 3.3 Sequence Diagram (Minimal 3)

#### SD-01 — Create Lost Report & Smart Matching

```mermaid
sequenceDiagram
    autonumber
    actor M as Member
    participant V as LostReportView
    participant C as LostReportController
    participant S as ReportService
    participant MS as MatchingService
    participant RR as ReportRepository
    participant MR as MatchRepository
    participant DB as MySQL

    M->>V: Isi form laporan hilang + submit
    V->>C: POST /lost-reports
    C->>S: createLostReport(memberId, dto, image)
    S->>S: validate(dto)
    S->>RR: save(LostReport)
    RR->>DB: INSERT lost_reports
    DB-->>RR: saved report
    RR-->>S: LostReport
    S->>MS: findMatchesForLost(LostReport)
    MS->>RR: findOpenFoundReports()
    RR->>DB: SELECT found_reports
    DB-->>RR: found report list
    RR-->>MS: List<FoundReport>
    MS->>MS: calculateScore() per kandidat
    MS->>MR: saveAll(matchResults >= threshold)
    MR->>DB: INSERT matches
    DB-->>MR: saved
    MR-->>MS: List<MatchResult>
    MS-->>S: match results
    S-->>C: LostReport + matches
    C-->>V: redirect/detail + success message
    V-->>M: Tampilkan laporan & kandidat kecocokan
```

#### SD-02 — Submit Claim

```mermaid
sequenceDiagram
    autonumber
    actor M as Member
    participant V as ClaimView
    participant C as ClaimController
    participant CS as ClaimService
    participant CR as ClaimRepository
    participant FR as FoundReportRepository
    participant NR as NotificationRepository
    participant DB as MySQL

    M->>V: Buka detail barang ditemukan
    V->>C: GET /found-reports/{id}
    C-->>V: Detail + tombol klaim
    M->>V: Isi bukti kepemilikan + submit
    V->>C: POST /claims
    C->>CS: submitClaim(memberId, foundReportId, proof)
    CS->>FR: findById(foundReportId)
    FR->>DB: SELECT found_report
    DB-->>FR: FoundReport
    FR-->>CS: FoundReport
    CS->>CS: validate status & duplicate claim
    CS->>CR: save(Claim PENDING)
    CR->>DB: INSERT claims
    DB-->>CR: saved claim
    CR-->>CS: Claim
    CS->>NR: save(Notification to admins)
    NR->>DB: INSERT notifications
    DB-->>NR: saved
    CS-->>C: Claim
    C-->>V: success message
    V-->>M: Klaim terkirim, menunggu verifikasi
```

#### SD-03 — Verify Claim by Admin

```mermaid
sequenceDiagram
    autonumber
    actor A as Admin
    participant V as AdminClaimView
    participant C as AdminClaimController
    participant CS as ClaimService
    participant CR as ClaimRepository
    participant RR as ReportRepository
    participant NR as NotificationRepository
    participant DB as MySQL

    A->>V: Buka daftar klaim pending
    V->>C: GET /admin/claims?status=PENDING
    C-->>V: Daftar klaim
    A->>V: Pilih klaim + Approve/Reject
    V->>C: POST /admin/claims/{id}/verify
    C->>CS: verifyClaim(adminId, claimId, decision, note)
    CS->>CR: findById(claimId)
    CR->>DB: SELECT claim
    DB-->>CR: Claim
    CR-->>CS: Claim
    CS->>CS: validate pending status
    alt Approved
        CS->>CR: save(claim APPROVED)
        CS->>CR: rejectOtherClaims(foundReportId)
        CS->>RR: update found report status RETURNED
        RR->>DB: UPDATE reports
    else Rejected
        CS->>CR: save(claim REJECTED)
        CR->>DB: UPDATE claims
    end
    CS->>NR: save(Notification to member)
    NR->>DB: INSERT notification
    CS-->>C: updated claim
    C-->>V: success message
    V-->>A: Status klaim terbaru
```

### 3.4 Activity Diagram (Minimal 2)

#### AD-01 — Lost Report Submission & Matching

```mermaid
flowchart TD
    A([Start]) --> B[Member login]
    B --> C[Open lost report form]
    C --> D[Fill item data]
    D --> E[Upload photo optional]
    E --> F{Data valid?}
    F -- No --> G[Show validation error]
    G --> D
    F -- Yes --> H[Save lost report]
    H --> I[Run smart matching]
    I --> J{Strong match found?}
    J -- Yes --> K[Create match records & notifications]
    J -- No --> L[Keep report OPEN]
    K --> M[Show report detail + match candidates]
    L --> M
    M --> N([End])
```

#### AD-02 — Claim Verification

```mermaid
flowchart TD
    A([Start]) --> B[Member submit claim]
    B --> C[System saves claim as PENDING]
    C --> D[Admin opens claim detail]
    D --> E{Proof valid?}
    E -- Yes --> F[Approve selected claim]
    F --> G[Set claim APPROVED]
    G --> H[Reject other claims for same report]
    H --> I[Set found report status RETURNED]
    I --> J[Send notification to claimant]
    E -- No --> K[Reject claim]
    K --> L[Set claim REJECTED]
    L --> M[Send notification to claimant]
    J --> N([End])
    M --> N
```

### 3.5 Perancangan Antarmuka Aplikasi

**[Asumsi desain]** Antarmuka web responsif menggunakan Thymeleaf + Bootstrap. Berikut daftar layar utama.

| Halaman | Pengguna | Komponen utama | Fungsi |
|---|---|---|---|
| Login | Semua | Form email/password, tombol login, link register | Autentikasi |
| Register | Member | Form nama, email, password, konfirmasi password | Pembuatan akun |
| Dashboard Member | Member | Ringkasan laporan saya, klaim saya, notifikasi terbaru | Navigasi cepat |
| Dashboard Admin | Admin | Statistik total laporan, klaim pending, barang returned | Monitoring |
| Form Lost Report | Member | Input nama, kategori, deskripsi, lokasi, tanggal, upload foto | Buat laporan hilang |
| Form Found Report | Member | Input nama, kategori, deskripsi, lokasi, tanggal, lokasi penyimpanan, foto | Buat laporan ditemukan |
| Search & List Reports | Member/Admin | Search bar, filter kategori/lokasi/tanggal/status, kartu/tabel hasil | Pencarian |
| Report Detail | Member/Admin | Detail barang, foto, status, kandidat matching, tombol klaim | Detail & aksi |
| Claim Form | Member | Deskripsi bukti kepemilikan, submit | Ajukan klaim |
| Claim Verification | Admin | Daftar klaim pending, detail bukti, tombol approve/reject, catatan | Verifikasi |
| User Management | Admin | Tabel user, role, status aktif/nonaktif | Kelola pengguna |

**Navigasi sederhana:**

```text
Public: Login/Register
Member: Dashboard | Lost Reports | Found Reports | Search | My Claims | Notifications | Logout
Admin:  Dashboard | Reports | Claims Verification | Users | Search | Logout
```

### 3.6 Perancangan Mekanisme Penyimpanan Data

**[Asumsi desain]** Penyimpanan utama menggunakan MySQL dengan Spring Data JPA/Hibernate. File foto disimpan di direktori server (`uploads/`) dan path-nya disimpan di database.

#### ERD

```mermaid
erDiagram
    USERS ||--o{ REPORTS : creates
    USERS ||--o{ CLAIMS : submits
    USERS ||--o{ CLAIMS : reviews
    USERS ||--o{ NOTIFICATIONS : receives
    REPORTS ||--o{ CLAIMS : "claimed by"
    LOST_REPORT_DETAILS ||--|| REPORTS : extends
    FOUND_REPORT_DETAILS ||--|| REPORTS : extends
    REPORTS ||--o{ MATCH_RESULTS : "lost side"
    REPORTS ||--o{ MATCH_RESULTS : "found side"

    USERS {
        bigint id PK
        varchar name
        varchar email UK
        varchar password_hash
        varchar role
        varchar phone_number
        varchar staff_code
        datetime created_at
    }

    REPORTS {
        bigint id PK
        bigint reporter_id FK
        varchar report_type
        varchar item_name
        varchar category
        text description
        varchar location
        date event_date
        varchar image_path
        varchar status
        datetime created_at
        datetime updated_at
    }

    LOST_REPORT_DETAILS {
        bigint report_id PK,FK
        varchar last_seen_detail
    }

    FOUND_REPORT_DETAILS {
        bigint report_id PK,FK
        varchar storage_location
    }

    CLAIMS {
        bigint id PK
        bigint found_report_id FK
        bigint claimant_id FK
        bigint reviewer_id FK
        text proof_description
        varchar status
        text review_note
        datetime claim_date
        datetime reviewed_at
    }

    MATCH_RESULTS {
        bigint id PK
        bigint lost_report_id FK
        bigint found_report_id FK
        double score
        datetime created_at
    }

    NOTIFICATIONS {
        bigint id PK
        bigint user_id FK
        varchar type
        varchar message
        boolean is_read
        datetime created_at
    }
```

#### Contoh Skema SQL (awal)

```sql
CREATE TABLE users (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(120) NOT NULL UNIQUE,
    password_hash VARCHAR(255) NOT NULL,
    role ENUM('MEMBER', 'ADMIN') NOT NULL,
    phone_number VARCHAR(30),
    staff_code VARCHAR(30),
    created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE reports (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    reporter_id BIGINT NOT NULL,
    report_type ENUM('LOST', 'FOUND') NOT NULL,
    item_name VARCHAR(120) NOT NULL,
    category VARCHAR(60) NOT NULL,
    description TEXT NOT NULL,
    location VARCHAR(150) NOT NULL,
    event_date DATE NOT NULL,
    image_path VARCHAR(255),
    status ENUM('OPEN', 'MATCHED', 'CLAIMED', 'RETURNED', 'CLOSED') NOT NULL DEFAULT 'OPEN',
    created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    CONSTRAINT fk_reports_user FOREIGN KEY (reporter_id) REFERENCES users(id)
);

CREATE TABLE lost_report_details (
    report_id BIGINT PRIMARY KEY,
    last_seen_detail VARCHAR(255),
    CONSTRAINT fk_lost_report FOREIGN KEY (report_id) REFERENCES reports(id) ON DELETE CASCADE
);

CREATE TABLE found_report_details (
    report_id BIGINT PRIMARY KEY,
    storage_location VARCHAR(150),
    CONSTRAINT fk_found_report FOREIGN KEY (report_id) REFERENCES reports(id) ON DELETE CASCADE
);

CREATE TABLE claims (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    found_report_id BIGINT NOT NULL,
    claimant_id BIGINT NOT NULL,
    reviewer_id BIGINT,
    proof_description TEXT NOT NULL,
    status ENUM('PENDING', 'APPROVED', 'REJECTED') NOT NULL DEFAULT 'PENDING',
    review_note TEXT,
    claim_date DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    reviewed_at DATETIME,
    CONSTRAINT fk_claim_report FOREIGN KEY (found_report_id) REFERENCES reports(id),
    CONSTRAINT fk_claim_claimant FOREIGN KEY (claimant_id) REFERENCES users(id),
    CONSTRAINT fk_claim_reviewer FOREIGN KEY (reviewer_id) REFERENCES users(id)
);

CREATE TABLE match_results (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    lost_report_id BIGINT NOT NULL,
    found_report_id BIGINT NOT NULL,
    score DOUBLE NOT NULL,
    created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_match_lost FOREIGN KEY (lost_report_id) REFERENCES reports(id),
    CONSTRAINT fk_match_found FOREIGN KEY (found_report_id) REFERENCES reports(id)
);

CREATE TABLE notifications (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id BIGINT NOT NULL,
    type VARCHAR(50) NOT NULL,
    message VARCHAR(255) NOT NULL,
    is_read BOOLEAN NOT NULL DEFAULT FALSE,
    created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_notification_user FOREIGN KEY (user_id) REFERENCES users(id)
);
```

**Catatan desain penyimpanan:**
- Pendekatan tabel `reports` + tabel detail (`lost_report_details`, `found_report_details`) mendukung inheritance di level data. Alternatif: satu tabel dengan kolom nullable, atau tabel terpisah per jenis laporan. Pilihan ini harus konsisten dengan implementasi JPA.
- Foto disimpan sebagai file; database hanya menyimpan `image_path`.
- Untuk skala UAS, indeks dasar pada `reporter_id`, `report_type`, `status`, `category`, `event_date` disarankan.

### 3.7 Rencana Smart Matching (Logika Bisnis)

**[Asumsi desain]** Matching berbasis aturan/skor, bukan machine learning.

| Kriteria | Bobot | Cara hitung awal |
|---|---:|---|
| Kemiripan nama barang | 35% | String similarity sederhana (contains/token overlap) |
| Kategori sama | 25% | 1 jika sama, 0 jika beda |
| Lokasi mirip/sama | 20% | 1 sama, 0.5 mirip, 0 beda **[Asumsi desain]** |
| Kedekatan tanggal | 20% | 1 jika <=1 hari, 0.5 jika <=3 hari, 0.25 jika <=7 hari, 0 jika lebih **[Asumsi desain]** |

Rumus:

```text
Score = (nameScore * 0.35) + (categoryScore * 0.25) + (locationScore * 0.20) + (dateScore * 0.20)
Match candidate if Score >= 0.70
```

---

## BAB IV — Rencana Implementasi OOP (Ringkas)

> Bagian ini untuk persiapan implementasi; detail final masuk laporan saat kode selesai.

### 4.1 Struktur Paket yang Disarankan

```text
src/main/java/com/unsil/findit/
├── controller/
├── service/
├── service/impl/
├── repository/
├── model/
│   ├── entity/
│   └── enums/
├── dto/
├── exception/
├── config/
└── FindItApplication.java
```

### 4.2 Rencana Pengujian (Minimal 10)

| No | Skenario | Input/Kondisi | Hasil yang diharapkan |
|---:|---|---|---|
| TC-01 | Register valid | Data akun lengkap dan email unik | Akun dibuat, redirect/login berhasil |
| TC-02 | Register email duplikat | Email sudah terdaftar | Sistem menolak, pesan error |
| TC-03 | Login valid | Email & password benar | Berhasil masuk ke dashboard sesuai role |
| TC-04 | Login invalid | Password salah | Login ditolak |
| TC-05 | Buat laporan hilang valid | Form lengkap | Laporan tersimpan, status OPEN |
| TC-06 | Buat laporan hilang invalid | Field wajib kosong | Validasi gagal, data tidak tersimpan |
| TC-07 | Upload foto invalid | Format/ukuran salah | Upload ditolak, pesan error |
| TC-08 | Matching kuat | Lost & found sangat mirip | MatchResult tersimpan, skor >= threshold |
| TC-09 | Ajukan klaim valid | Bukti diisi, laporan OPEN/MATCHED | Claim tersimpan dengan status PENDING |
| TC-10 | Klaim duplikat | Member sama klaim laporan sama lagi | Ditolak oleh validasi/service |
| TC-11 | Admin approve klaim | Klaim PENDING disetujui | Claim APPROVED, laporan RETURNED, klaim lain REJECTED |
| TC-12 | Akses halaman admin oleh member | Member buka URL admin | Akses ditolak/redirect |

---

## Pembagian Tugas 3 Anggota (Usulan)

| Anggota | Fokus | Deliverable utama |
|---|---|---|
| Anggota 1 | OOA, auth/user, dokumentasi BAB I-II | Analisis masalah, use case, skenario, login/register, manajemen role |
| Anggota 2 | OOD, report CRUD, database | Class diagram, ERD, skema MySQL, fitur lost/found report, search/filter |
| Anggota 3 | Matching/claim, testing, BAB IV-V | MatchingService, claim flow, notifikasi, test case, bukti pengujian |

**Catatan:** Semua anggota wajib memahami keseluruhan desain dan konsep OOP karena dapat ditanya saat presentasi.

---

## Checklist Kepatuhan Terhadap Soal UAS

- [x] Tema D08 dipilih.
- [x] OOA, OOD, OOP direncanakan.
- [x] Java sebagai bahasa OOP.
- [x] Encapsulation, Inheritance, Polymorphism, Abstraction dipetakan.
- [x] OOA: masalah & tujuan, aktor & aturan bisnis, >=8 FR, >=3 NFR, Use Case Diagram, >=3 Use Case Scenario, objek/kelas konseptual, Conceptual Class Diagram.
- [x] OOD: Design Class Diagram >=6 kelas, atribut/method/visibility/hubungan, >=3 Sequence Diagram, >=2 Activity Diagram, desain antarmuka, mekanisme penyimpanan data.
- [ ] OOP: implementasi kode runnable (belum).
- [ ] Constructor, Collection, Exception Handling, Association/Aggregation/Composition di kode (belum).
- [ ] Logika bisnis/matching berjalan di kode (belum).
- [ ] >=10 skenario pengujian dieksekusi dengan bukti (belum).
- [ ] Laporan PDF BAB I-VI + lampiran repo/pembagian tugas (belum).
- [ ] PPT 10-15 slide (belum).
- [ ] Video demo maks 5 menit + `03_Link_Video.txt` (belum).
- [ ] Format folder `.rar` sesuai penamaan (belum).
