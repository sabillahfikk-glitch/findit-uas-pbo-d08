package com.unsil.findit.service.impl;

import com.unsil.findit.model.entity.FoundReport;
import com.unsil.findit.model.entity.LostReport;
import com.unsil.findit.model.entity.MatchResult;
import com.unsil.findit.service.MatchingService;
import org.springframework.stereotype.Service;

import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;

@Service
public class MatchingServiceImpl implements MatchingService {

    private static final double THRESHOLD = 0.70;

    @Override
    public double calculateScore(LostReport lost, FoundReport found) {
        double nameScore = similarity(lost.getItemName(), found.getItemName());
        double categoryScore = equalsIgnoreCaseSafe(lost.getCategory(), found.getCategory()) ? 1.0 : 0.0;
        double locationScore = similarity(lost.getLocation(), found.getLocation());
        double dateScore = dateScore(lost, found);
        return (nameScore * 0.35) + (categoryScore * 0.25) + (locationScore * 0.20) + (dateScore * 0.20);
    }

    @Override
    public List<MatchResult> findMatches(LostReport lost, List<FoundReport> foundReports) {
        List<MatchResult> results = new ArrayList<>();
        for (FoundReport found : foundReports) {
            double score = calculateScore(lost, found);
            if (score >= THRESHOLD) {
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
        String[] lt = left.split("\\s+");
        String[] rt = right.split("\\s+");
        int common = 0;
        for (String l : lt) {
            for (String r : rt) {
                if (!l.isEmpty() && l.equals(r)) { common++; break; }
            }
        }
        return common == 0 ? 0.0 : (double) common / Math.max(lt.length, rt.length);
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
