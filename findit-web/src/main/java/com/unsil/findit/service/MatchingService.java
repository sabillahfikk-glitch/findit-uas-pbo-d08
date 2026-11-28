package com.unsil.findit.service;

import com.unsil.findit.model.entity.FoundReport;
import com.unsil.findit.model.entity.LostReport;
import com.unsil.findit.model.entity.MatchResult;
import java.util.List;

public interface MatchingService {
    double calculateScore(LostReport lost, FoundReport found);
    List<MatchResult> findMatches(LostReport lost, List<FoundReport> foundReports);
}
