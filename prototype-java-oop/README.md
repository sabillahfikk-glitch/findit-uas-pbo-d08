# Prototype Java OOP — FindIt (D08)

Prototype console sederhana untuk **mendemonstrasikan konsep PBO wajib** dari soal UAS. Ini **bukan** aplikasi web final; tujuan utamanya menunjukkan class/object, constructor, encapsulation, inheritance, polymorphism, abstraction, association/aggregation-composition, collection, exception handling, dan logika matching sederhana.

## Kenapa prototype ini dibuat?

Lingkungan lokal saat pembuatan draft:
- Java terdeteksi: 1.8.0_513
- Maven: belum terpasang

Karena itu, dibuat prototype Java murni yang bisa dikompilasi dengan `javac` tanpa dependency eksternal.

## Struktur

```text
prototype-java-oop/
├── README.md
└── src/com/unsil/findit/
    ├── Main.java
    ├── exception/
    │   ├── DuplicateClaimException.java
    │   ├── ResourceNotFoundException.java
    │   └── ValidationException.java
    ├── model/
    │   ├── Admin.java
    │   ├── Claim.java
    │   ├── ClaimStatus.java
    │   ├── FoundReport.java
    │   ├── LostReport.java
    │   ├── MatchResult.java
    │   ├── Member.java
    │   ├── Report.java
    │   ├── ReportStatus.java
    │   └── User.java
    └── service/
        ├── ClaimService.java
        └── MatchingService.java
```

## Compile & Run (Windows PowerShell)

Dari folder `prototype-java-oop`:

```powershell
javac -d out (Get-ChildItem -Recurse -Filter *.java | ForEach-Object { $_.FullName })
java -cp out com.unsil.findit.Main
```

## Pemetaan Konsep PBO

| Konsep | Bukti |
|---|---|
| Class & Object | Semua file model/service, objek dibuat di `Main` |
| Constructor | Constructor di `User`, `Member`, `Admin`, `Report`, `LostReport`, `FoundReport`, `Claim`, `MatchResult` |
| Encapsulation | Field `private`; akses via getter/method bisnis |
| Inheritance | `User -> Member/Admin`, `Report -> LostReport/FoundReport` |
| Polymorphism | `displayDashboard()`, `getSummary()` di-override; `List<Report>` diproses polimorfik |
| Abstraction | `User` dan `Report` adalah `abstract class` |
| Association | Member membuat report/claim; Admin memverifikasi claim |
| Aggregation/Composition | `FoundReport` menyimpan `List<Claim>` (aggregation sederhana) |
| Collection | `ArrayList<Report>`, `ArrayList<Claim>`, `ArrayList<MatchResult>` |
| Exception Handling | `ValidationException`, `DuplicateClaimException`, `ResourceNotFoundException`; `try/catch` di `Main` |
| Logika bisnis | `MatchingService.calculateScore()` dan `ClaimService` |

## Batasan

- Tidak ada database MySQL; data in-memory.
- Tidak ada UI web; output console.
- Matching sederhana berbasis aturan, bukan ML.
- Gunakan ini sebagai bahan bukti konsep OOP/draft teknis, lalu kembangkan ke versi web sesuai rancangan OOD.
