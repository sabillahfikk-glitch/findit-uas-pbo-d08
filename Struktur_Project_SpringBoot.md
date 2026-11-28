# Rencana Struktur Project — Spring Boot (FindIt)

Dokumen ini adalah rencana implementasi teknis. **Belum dibuat sebagai project Spring Boot runnable** karena lingkungan saat ini hanya terdeteksi Java 1.8 dan Maven belum terpasang. Spring Boot modern umumnya membutuhkan Java 17+.

## Target Stack (Asumsi Desain)

- Java 17+
- Spring Boot 3.x
- Maven
- Spring Web, Thymeleaf, Spring Data JPA, Validation, Spring Security (opsional tapi direkomendasikan), MySQL Driver
- Bootstrap 5

## Struktur Folder yang Disarankan

```text
findit-lostfound/
├── pom.xml
├── README.md
├── src/
│   ├── main/
│   │   ├── java/com/unsil/findit/
│   │   │   ├── FindItApplication.java
│   │   │   ├── config/
│   │   │   │   ├── SecurityConfig.java
│   │   │   │   └── WebConfig.java
│   │   │   ├── controller/
│   │   │   │   ├── AuthController.java
│   │   │   │   ├── DashboardController.java
│   │   │   │   ├── LostReportController.java
│   │   │   │   ├── FoundReportController.java
│   │   │   │   ├── ClaimController.java
│   │   │   │   ├── AdminClaimController.java
│   │   │   │   └── NotificationController.java
│   │   │   ├── dto/
│   │   │   │   ├── RegisterRequest.java
│   │   │   │   ├── LoginRequest.java
│   │   │   │   ├── ReportRequest.java
│   │   │   │   ├── ClaimRequest.java
│   │   │   │   └── ClaimDecisionRequest.java
│   │   │   ├── exception/
│   │   │   │   ├── ValidationException.java
│   │   │   │   ├── ResourceNotFoundException.java
│   │   │   │   ├── DuplicateClaimException.java
│   │   │   │   └── GlobalExceptionHandler.java
│   │   │   ├── model/
│   │   │   │   ├── entity/
│   │   │   │   │   ├── User.java
│   │   │   │   │   ├── Member.java
│   │   │   │   │   ├── Admin.java
│   │   │   │   │   ├── Report.java
│   │   │   │   │   ├── LostReport.java
│   │   │   │   │   ├── FoundReport.java
│   │   │   │   │   ├── Claim.java
│   │   │   │   │   ├── MatchResult.java
│   │   │   │   │   └── Notification.java
│   │   │   │   └── enums/
│   │   │   │       ├── Role.java
│   │   │   │       ├── ReportStatus.java
│   │   │   │       ├── ClaimStatus.java
│   │   │   │       └── NotificationType.java
│   │   │   ├── repository/
│   │   │   │   ├── UserRepository.java
│   │   │   │   ├── ReportRepository.java
│   │   │   │   ├── LostReportRepository.java
│   │   │   │   ├── FoundReportRepository.java
│   │   │   │   ├── ClaimRepository.java
│   │   │   │   ├── MatchResultRepository.java
│   │   │   │   └── NotificationRepository.java
│   │   │   ├── service/
│   │   │   │   ├── AuthService.java
│   │   │   │   ├── ReportService.java
│   │   │   │   ├── MatchingService.java
│   │   │   │   ├── ClaimService.java
│   │   │   │   ├── NotificationService.java
│   │   │   │   └── FileStorageService.java
│   │   │   └── service/impl/
│   │   │       ├── AuthServiceImpl.java
│   │   │       ├── ReportServiceImpl.java
│   │   │       ├── MatchingServiceImpl.java
│   │   │       ├── ClaimServiceImpl.java
│   │   │       ├── NotificationServiceImpl.java
│   │   │       └── FileStorageServiceImpl.java
│   │   └── resources/
│   │       ├── application.properties
│   │       ├── static/
│   │       │   ├── css/
│   │       │   └── js/
│   │       └── templates/
│   │           ├── auth/
│   │           │   ├── login.html
│   │           │   └── register.html
│   │           ├── dashboard/
│   │           │   ├── member.html
│   │           │   └── admin.html
│   │           ├── reports/
│   │           │   ├── lost-form.html
│   │           │   ├── found-form.html
│   │           │   ├── list.html
│   │           │   └── detail.html
│   │           ├── claims/
│   │           │   ├── form.html
│   │           │   └── admin-review.html
│   │           └── fragments/
│   │               ├── navbar.html
│   │               └── layout.html
│   └── test/
│       └── java/com/unsil/findit/
│           ├── service/
│           │   ├── MatchingServiceTest.java
│           │   └── ClaimServiceTest.java
│           └── controller/
│               └── AuthControllerTest.java
└── uploads/
```

## Pemetaan Konsep OOP ke Implementasi

| Konsep | Implementasi rencana |
|---|---|
| Class/Object | Entity, DTO, service, controller |
| Constructor | Constructor entity/service; builder opsional |
| Encapsulation | Field private + getter/setter/method bisnis |
| Inheritance | `User -> Member/Admin`, `Report -> LostReport/FoundReport` |
| Polymorphism | `displayDashboard()`, `getSummary()`, service berbasis interface |
| Abstraction | Abstract class + interface repository/service |
| Association | Member-Report, Member-Claim, Admin-Claim |
| Aggregation/Composition | FoundReport-Claim; Report lifecycle |
| Collection | `List<MatchResult>`, `List<Claim>`, dll. |
| Exception Handling | Custom exception + `@ControllerAdvice` |

## Prioritas Implementasi (MVP UAS)

1. **Setup & Auth**: project, MySQL config, register/login, role.
2. **Report CRUD**: lost/found report, upload foto, list/detail.
3. **Search & Matching**: filter, MatchingService, simpan MatchResult.
4. **Claim & Verification**: submit claim, admin approve/reject, status update.
5. **Dashboard & Notification**: ringkasan statistik, notifikasi in-app.
6. **Testing & Dokumentasi**: 10+ test case, screenshot, laporan, PPT, video.

## Catatan Lingkungan

Saat draft ini dibuat:
- `java -version` terdeteksi: **Java 1.8.0_513**
- `mvn -v`: **tidak ditemukan**

Untuk implementasi Spring Boot 3.x, siapkan:
- JDK 17 atau 21
- Maven atau Gradle
- MySQL Server

Alternatif jika harus tetap Java 8: gunakan Spring Boot 2.7.x (perlu penyesuaian dependency), tapi pastikan kompatibel dengan kebutuhan dosen/kelompok.
