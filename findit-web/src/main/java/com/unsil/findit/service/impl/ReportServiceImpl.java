package com.unsil.findit.service.impl;

import com.unsil.findit.dto.ReportRequest;
import com.unsil.findit.exception.ResourceNotFoundException;
import com.unsil.findit.exception.ValidationException;
import com.unsil.findit.model.entity.*;
import com.unsil.findit.model.enums.NotificationType;
import com.unsil.findit.model.enums.ReportStatus;
import com.unsil.findit.model.enums.ReportType;
import com.unsil.findit.repository.*;
import com.unsil.findit.service.FileStorageService;
import com.unsil.findit.service.MatchingService;
import com.unsil.findit.service.ReportService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ReportServiceImpl implements ReportService {

    private final UserRepository userRepository;
    private final ReportRepository reportRepository;
    private final LostReportRepository lostReportRepository;
    private final FoundReportRepository foundReportRepository;
    private final MatchResultRepository matchResultRepository;
    private final NotificationRepository notificationRepository;
    private final FileStorageService fileStorageService;
    private final MatchingService matchingService;

    public ReportServiceImpl(UserRepository userRepository, ReportRepository reportRepository,
                             LostReportRepository lostReportRepository, FoundReportRepository foundReportRepository,
                             MatchResultRepository matchResultRepository, NotificationRepository notificationRepository,
                             FileStorageService fileStorageService, MatchingService matchingService) {
        this.userRepository = userRepository;
        this.reportRepository = reportRepository;
        this.lostReportRepository = lostReportRepository;
        this.foundReportRepository = foundReportRepository;
        this.matchResultRepository = matchResultRepository;
        this.notificationRepository = notificationRepository;
        this.fileStorageService = fileStorageService;
        this.matchingService = matchingService;
    }

    private Member getMember(String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User tidak ditemukan"));
        if (!(user instanceof Member member)) {
            throw new ValidationException("Hanya member yang dapat membuat laporan");
        }
        return member;
    }

    @Override
    @Transactional
    public LostReport createLostReport(String email, ReportRequest request, MultipartFile image) {
        Member member = getMember(email);
        String imagePath = fileStorageService.store(image);
        LostReport report = new LostReport(member, request.getItemName(), request.getCategory(), request.getDescription(),
                request.getLocation(), request.getEventDate(), imagePath, request.getLastSeenDetail());
        LostReport saved = lostReportRepository.save(report);
        runMatchingForLost(saved);
        return saved;
    }

    @Override
    @Transactional
    public FoundReport createFoundReport(String email, ReportRequest request, MultipartFile image) {
        Member member = getMember(email);
        String imagePath = fileStorageService.store(image);
        FoundReport report = new FoundReport(member, request.getItemName(), request.getCategory(), request.getDescription(),
                request.getLocation(), request.getEventDate(), imagePath, request.getStorageLocation());
        FoundReport saved = foundReportRepository.save(report);
        runMatchingForFound(saved);
        return saved;
    }

    private void runMatchingForLost(LostReport lost) {
        List<FoundReport> candidates = foundReportRepository.findAll().stream()
                .filter(f -> f.getStatus() == ReportStatus.OPEN || f.getStatus() == ReportStatus.MATCHED)
                .collect(Collectors.toList());
        List<MatchResult> matches = matchingService.findMatches(lost, candidates);
        boolean anyNew = false;
        for (MatchResult m : matches) {
            if (matchResultRepository.existsByLostReportIdAndFoundReportId(m.getLostReport().getId(), m.getFoundReport().getId())) continue;
            matchResultRepository.save(m);
            anyNew = true;
            notifyMatch(m.getLostReport(), m.getFoundReport(), m.getScore());
            FoundReport f = m.getFoundReport();
            if (f.getStatus() == ReportStatus.OPEN) {
                f.setStatus(ReportStatus.MATCHED);
                foundReportRepository.save(f);
            }
        }
        if (anyNew && lost.getStatus() == ReportStatus.OPEN) {
            lost.setStatus(ReportStatus.MATCHED);
            lostReportRepository.save(lost);
        }
    }

    private void runMatchingForFound(FoundReport found) {
        List<LostReport> lostReports = lostReportRepository.findAll().stream()
                .filter(l -> l.getStatus() == ReportStatus.OPEN || l.getStatus() == ReportStatus.MATCHED)
                .collect(Collectors.toList());
        boolean anyNew = false;
        for (LostReport lost : lostReports) {
            double score = matchingService.calculateScore(lost, found);
            if (score < 0.70) continue;
            if (matchResultRepository.existsByLostReportIdAndFoundReportId(lost.getId(), found.getId())) continue;
            matchResultRepository.save(new MatchResult(lost, found, score));
            notifyMatch(lost, found, score);
            anyNew = true;
            if (lost.getStatus() == ReportStatus.OPEN) {
                lost.setStatus(ReportStatus.MATCHED);
                lostReportRepository.save(lost);
            }
        }
        if (anyNew && found.getStatus() == ReportStatus.OPEN) {
            found.setStatus(ReportStatus.MATCHED);
            foundReportRepository.save(found);
        }
    }

    private void notifyMatch(LostReport lost, FoundReport found, double score) {
        String pct = String.format("%.0f%%", score * 100);
        notificationRepository.save(new Notification(lost.getReporter(), NotificationType.MATCH_FOUND,
                "Kecocokan " + pct + " untuk laporan hilang \"" + lost.getItemName() + "\" dengan temuan \"" + found.getItemName() + "\"."));
        if (!lost.getReporter().getId().equals(found.getReporter().getId())) {
            notificationRepository.save(new Notification(found.getReporter(), NotificationType.MATCH_FOUND,
                    "Kecocokan " + pct + " untuk laporan temuan \"" + found.getItemName() + "\" dengan kehilangan \"" + lost.getItemName() + "\"."));
        }
    }

    @Override
    @Transactional(readOnly = true)
    public List<Report> findAll(String keyword, String category, String location, String type) {
        return reportRepository.findAllWithReporter().stream()
                .filter(r -> keyword == null || keyword.isBlank() || containsIgnoreCase(r.getItemName(), keyword) || containsIgnoreCase(r.getDescription(), keyword))
                .filter(r -> category == null || category.isBlank() || equalsIgnoreCase(r.getCategory(), category))
                .filter(r -> location == null || location.isBlank() || containsIgnoreCase(r.getLocation(), location))
                .filter(r -> type == null || type.isBlank() || (r.getReportType() != null && r.getReportType().name().equalsIgnoreCase(type)))
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<Report> findMyReports(String email) {
        User user = userRepository.findByEmail(email).orElseThrow(() -> new ResourceNotFoundException("User tidak ditemukan"));
        return reportRepository.findByReporterId(user.getId());
    }

    @Override
    @Transactional(readOnly = true)
    public Report findById(Long id) {
        return reportRepository.findByIdWithReporter(id).orElseThrow(() -> new ResourceNotFoundException("Laporan tidak ditemukan"));
    }

    @Override
    @Transactional(readOnly = true)
    public List<MatchResult> getMatchesForReport(Long reportId) {
        Report report = findById(reportId);
        if (report instanceof LostReport) return matchResultRepository.findByLostReportId(reportId);
        if (report instanceof FoundReport) return matchResultRepository.findByFoundReportId(reportId);
        return List.of();
    }

    private boolean containsIgnoreCase(String value, String q) {
        return value != null && value.toLowerCase().contains(q.toLowerCase().trim());
    }
    private boolean equalsIgnoreCase(String a, String b) {
        return a != null && a.equalsIgnoreCase(b.trim());
    }
}
