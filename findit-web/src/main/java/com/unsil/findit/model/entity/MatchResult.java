package com.unsil.findit.model.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "match_results")
public class MatchResult {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "lost_report_id", nullable = false)
    private LostReport lostReport;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "found_report_id", nullable = false)
    private FoundReport foundReport;

    @Column(nullable = false)
    private Double score;

    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt = LocalDateTime.now();

    protected MatchResult() {}

    public MatchResult(LostReport lostReport, FoundReport foundReport, Double score) {
        this.lostReport = lostReport;
        this.foundReport = foundReport;
        this.score = score;
    }

    public Long getId() { return id; }
    public LostReport getLostReport() { return lostReport; }
    public FoundReport getFoundReport() { return foundReport; }
    public Double getScore() { return score; }
    public LocalDateTime getCreatedAt() { return createdAt; }
}
