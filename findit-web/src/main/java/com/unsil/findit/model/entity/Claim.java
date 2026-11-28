package com.unsil.findit.model.entity;

import com.unsil.findit.model.enums.ClaimStatus;
import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "claims")
public class Claim {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "found_report_id", nullable = false)
    private FoundReport foundReport;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "claimant_id", nullable = false)
    private Member claimant;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "reviewer_id")
    private Admin reviewer;

    @Column(name = "proof_description", nullable = false, columnDefinition = "TEXT")
    private String proofDescription;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    private ClaimStatus status = ClaimStatus.PENDING;

    @Column(name = "review_note", columnDefinition = "TEXT")
    private String reviewNote;

    @Column(name = "claim_date", nullable = false)
    private LocalDateTime claimDate = LocalDateTime.now();

    @Column(name = "reviewed_at")
    private LocalDateTime reviewedAt;

    protected Claim() {}

    public Claim(FoundReport foundReport, Member claimant, String proofDescription) {
        this.foundReport = foundReport;
        this.claimant = claimant;
        this.proofDescription = proofDescription;
    }

    public Long getId() { return id; }
    public FoundReport getFoundReport() { return foundReport; }
    public Member getClaimant() { return claimant; }
    public Admin getReviewer() { return reviewer; }
    public String getProofDescription() { return proofDescription; }
    public ClaimStatus getStatus() { return status; }
    public String getReviewNote() { return reviewNote; }
    public LocalDateTime getClaimDate() { return claimDate; }
    public LocalDateTime getReviewedAt() { return reviewedAt; }

    public void approve(Admin reviewer, String note) {
        this.status = ClaimStatus.APPROVED;
        this.reviewer = reviewer;
        this.reviewNote = note;
        this.reviewedAt = LocalDateTime.now();
    }

    public void reject(Admin reviewer, String note) {
        this.status = ClaimStatus.REJECTED;
        this.reviewer = reviewer;
        this.reviewNote = note;
        this.reviewedAt = LocalDateTime.now();
    }
}
