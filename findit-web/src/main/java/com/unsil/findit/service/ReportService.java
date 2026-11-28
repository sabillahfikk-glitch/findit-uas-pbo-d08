package com.unsil.findit.service;

import com.unsil.findit.dto.ReportRequest;
import com.unsil.findit.model.entity.FoundReport;
import com.unsil.findit.model.entity.LostReport;
import com.unsil.findit.model.entity.MatchResult;
import com.unsil.findit.model.entity.Report;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public interface ReportService {
    LostReport createLostReport(String email, ReportRequest request, MultipartFile image);
    FoundReport createFoundReport(String email, ReportRequest request, MultipartFile image);
    List<Report> findAll(String keyword, String category, String location, String type);
    List<Report> findMyReports(String email);
    Report findById(Long id);
    List<MatchResult> getMatchesForReport(Long reportId);
}
