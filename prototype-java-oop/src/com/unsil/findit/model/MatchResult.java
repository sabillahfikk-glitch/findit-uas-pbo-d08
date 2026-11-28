package com.unsil.findit.model;

import java.time.LocalDateTime;

public class MatchResult {
    private final LostReport lostReport;
    private final FoundReport foundReport;
    private final double score;
    private final LocalDateTime createdAt;

    public MatchResult(LostReport lostReport, FoundReport foundReport, double score) {
        this.lostReport = lostReport;
        this.foundReport = foundReport;
        this.score = score;
        this.createdAt = LocalDateTime.now();
    }

    public LostReport getLostReport() { return lostReport; }
    public FoundReport getFoundReport() { return foundReport; }
    public double getScore() { return score; }
    public LocalDateTime getCreatedAt() { return createdAt; }

    public boolean isStrongMatch() {
        return score >= 0.70;
    }
}
