package com.unsil.findit.service;

import com.unsil.findit.model.FoundReport;
import com.unsil.findit.model.LostReport;
import com.unsil.findit.model.MatchResult;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;

public class MatchingService {
    private final double threshold;

    public MatchingService(double threshold) {
        this.threshold = threshold;
    }

    public double calculateScore(LostReport lost, FoundReport found) {
        double nameScore = similarity(lost.getItemName(), found.getItemName());
        double categoryScore = equalsIgnoreCaseSafe(lost.getCategory(), found.getCategory()) ? 1.0 : 0.0;
        double locationScore = similarity(lost.getLocation(), found.getLocation());
        double dateScore = dateScore(lost, found);

        return (nameScore * 0.35) + (categoryScore * 0.25) + (locationScore * 0.20) + (dateScore * 0.20);
    }

    public List<MatchResult> findMatches(LostReport lost, List<FoundReport> foundReports) {
        List<MatchResult> results = new ArrayList<>();
        for (FoundReport found : foundReports) {
            double score = calculateScore(lost, found);
            if (score >= threshold) {
                results.add(new MatchResult(lost, found, score));
            }
        }
        return results;
    }

    private double similarity(String a, String b) {
        if (a == null || b == null) return 0.0;
        String left = a.toLowerCase().trim();
        String right = b.toLowerCase().trim();
        if (left.isEmpty() || right.isEmpty()) return 0.0;
        if (left.equals(right)) return 1.0;
        if (left.contains(right) || right.contains(left)) return 0.8;

        String[] leftTokens = left.split("\\s+");
        String[] rightTokens = right.split("\\s+");
        int common = 0;
        for (String lt : leftTokens) {
            for (String rt : rightTokens) {
                if (lt.equals(rt) && !lt.isEmpty()) {
                    common++;
                    break;
                }
            }
        }
        if (common == 0) return 0.0;
        return (double) common / Math.max(leftTokens.length, rightTokens.length);
    }

    private boolean equalsIgnoreCaseSafe(String a, String b) {
        return a != null && b != null && a.trim().equalsIgnoreCase(b.trim());
    }

    private double dateScore(LostReport lost, FoundReport found) {
        if (lost.getEventDate() == null || found.getEventDate() == null) return 0.0;
        long days = Math.abs(ChronoUnit.DAYS.between(lost.getEventDate(), found.getEventDate()));
        if (days <= 1) return 1.0;
        if (days <= 3) return 0.5;
        if (days <= 7) return 0.25;
        return 0.0;
    }
}
