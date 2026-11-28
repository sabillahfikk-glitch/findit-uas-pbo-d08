package com.unsil.findit.model;

import com.unsil.findit.exception.ValidationException;
import java.time.LocalDateTime;

public class Claim {
    private final String id;
    private final Member claimant;
    private final FoundReport foundReport;
    private final String proofDescription;
    private final LocalDateTime claimDate;
    private ClaimStatus status;
    private String reviewNote;
    private Admin reviewer;

    public Claim(String id, Member claimant, FoundReport foundReport, String proofDescription) {
        if (claimant == null) throw new ValidationException("Claimant wajib diisi");
        if (foundReport == null) throw new ValidationException("Found report wajib diisi");
        if (proofDescription == null || proofDescription.trim().isEmpty()) {
            throw new ValidationException("Bukti kepemilikan wajib diisi");
        }
        this.id = id;
        this.claimant = claimant;
        this.foundReport = foundReport;
        this.proofDescription = proofDescription;
        this.claimDate = LocalDateTime.now();
        this.status = ClaimStatus.PENDING;
    }

    public String getId() { return id; }
    public Member getClaimant() { return claimant; }
    public FoundReport getFoundReport() { return foundReport; }
    public String getProofDescription() { return proofDescription; }
    public LocalDateTime getClaimDate() { return claimDate; }
    public ClaimStatus getStatus() { return status; }
    public String getReviewNote() { return reviewNote; }
    public Admin getReviewer() { return reviewer; }

    public void approve(Admin admin, String note) {
        this.status = ClaimStatus.APPROVED;
        this.reviewer = admin;
        this.reviewNote = note;
    }

    public void reject(Admin admin, String note) {
        this.status = ClaimStatus.REJECTED;
        this.reviewer = admin;
        this.reviewNote = note;
    }

    public boolean isPending() {
        return status == ClaimStatus.PENDING;
    }
}
