package com.unsil.findit;

import com.unsil.findit.exception.DuplicateClaimException;
import com.unsil.findit.exception.ValidationException;
import com.unsil.findit.model.Admin;
import com.unsil.findit.model.Claim;
import com.unsil.findit.model.FoundReport;
import com.unsil.findit.model.LostReport;
import com.unsil.findit.model.MatchResult;
import com.unsil.findit.model.Member;
import com.unsil.findit.model.Report;
import com.unsil.findit.model.User;
import com.unsil.findit.service.ClaimService;
import com.unsil.findit.service.MatchingService;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== FindIt Prototype - OOP Demo ===\n");

        // Object creation + constructor
        Member member1 = new Member("U1", "Alya", "alya@unsil.ac.id", "hashed_pw_1", "08123456789");
        Member member2 = new Member("U2", "Bima", "bima@unsil.ac.id", "hashed_pw_2", "08129876543");
        Admin admin = new Admin("A1", "Pak Admin", "admin@unsil.ac.id", "hashed_pw_admin", "ADM-01");

        // Polymorphism via User reference
        List<User> users = new ArrayList<>();
        users.add(member1);
        users.add(member2);
        users.add(admin);
        for (User user : users) {
            System.out.println(user.displayDashboard());
        }

        System.out.println("\n-- Create Reports --");
        LostReport lost = new LostReport(
                "L1", member1, "Dompet Hitam", "Dompet",
                "Dompet kulit hitam berisi KTM", "Perpustakaan",
                LocalDate.of(2026, 11, 20), "lost-dompet.jpg", "Meja baca lantai 2"
        );
        FoundReport found = new FoundReport(
                "F1", member2, "Dompet Kulit Hitam", "Dompet",
                "Dompet hitam ditemukan dekat meja", "Perpustakaan",
                LocalDate.of(2026, 11, 20), "found-dompet.jpg", "Pos Satpam"
        );

        // Polymorphism via Report reference
        List<Report> reports = new ArrayList<>();
        reports.add(lost);
        reports.add(found);
        for (Report report : reports) {
            System.out.println(report.getSummary());
        }

        System.out.println("\n-- Matching --");
        MatchingService matchingService = new MatchingService(0.70);
        List<FoundReport> foundReports = new ArrayList<>();
        foundReports.add(found);
        List<MatchResult> matches = matchingService.findMatches(lost, foundReports);
        for (MatchResult match : matches) {
            System.out.printf("Match: %s <-> %s | score=%.2f | strong=%s%n",
                    match.getLostReport().getItemName(),
                    match.getFoundReport().getItemName(),
                    match.getScore(),
                    match.isStrongMatch());
            if (match.isStrongMatch()) {
                match.getLostReport().setStatus(com.unsil.findit.model.ReportStatus.MATCHED);
                match.getFoundReport().setStatus(com.unsil.findit.model.ReportStatus.MATCHED);
            }
        }

        System.out.println("\n-- Claim Flow --");
        ClaimService claimService = new ClaimService();
        Claim claim = claimService.submitClaim("C1", member1, found, "Ada KTM atas nama Alya dan kartu perpustakaan");
        System.out.println("Claim dibuat: " + claim.getId() + " status=" + claim.getStatus());

        // Exception handling demo: duplicate claim
        try {
            claimService.submitClaim("C2", member1, found, "Klaim duplikat");
        } catch (DuplicateClaimException e) {
            System.out.println("Expected error: " + e.getMessage());
        }

        // Admin verifies claim
        claimService.verifyClaim(admin, found, claim.getId(), true, "Bukti sesuai");
        System.out.println("Claim status: " + claim.getStatus());
        System.out.println("Found report status: " + found.getStatus());

        // Exception handling demo: validation
        try {
            new LostReport("L2", member1, "", "Dompet", "desc", "Kantin", LocalDate.now(), null, "");
        } catch (ValidationException e) {
            System.out.println("Expected validation error: " + e.getMessage());
        }

        System.out.println("\n-- Final Report Status --");
        for (Report report : reports) {
            System.out.println(report.getSummary());
        }

        System.out.println("\nDemo selesai. Prototype ini menunjukkan konsep OOP inti untuk UAS.");
    }
}
