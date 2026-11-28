package com.unsil.findit.controller;

import com.unsil.findit.model.entity.User;
import com.unsil.findit.model.enums.ClaimStatus;
import com.unsil.findit.model.enums.ReportStatus;
import com.unsil.findit.model.enums.ReportType;
import com.unsil.findit.repository.*;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class DashboardController {

    private final ReportRepository reportRepository;
    private final ClaimRepository claimRepository;
    private final NotificationRepository notificationRepository;
    private final UserRepository userRepository;

    public DashboardController(ReportRepository reportRepository, ClaimRepository claimRepository,
                               NotificationRepository notificationRepository, UserRepository userRepository) {
        this.reportRepository = reportRepository;
        this.claimRepository = claimRepository;
        this.notificationRepository = notificationRepository;
        this.userRepository = userRepository;
    }

    @GetMapping({"/", "/dashboard"})
    public String dashboard(Authentication auth, Model model) {
        boolean isAdmin = auth.getAuthorities().stream().anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"));
        User user = userRepository.findByEmail(auth.getName()).orElseThrow();
        model.addAttribute("isAdmin", isAdmin);
        model.addAttribute("username", user.getName());
        model.addAttribute("email", user.getEmail());
        model.addAttribute("unreadNotifications", notificationRepository.findByUserIdOrderByCreatedAtDesc(user.getId()).stream().filter(n -> !n.isRead()).count());

        if (isAdmin) {
            var reports = reportRepository.findAll();
            model.addAttribute("totalReports", reports.size());
            model.addAttribute("lostCount", reports.stream().filter(r -> r.getReportType() == ReportType.LOST).count());
            model.addAttribute("foundCount", reports.stream().filter(r -> r.getReportType() == ReportType.FOUND).count());
            model.addAttribute("returnedCount", reports.stream().filter(r -> r.getStatus() == ReportStatus.RETURNED).count());
            model.addAttribute("pendingClaims", claimRepository.findByStatus(ClaimStatus.PENDING).size());
            model.addAttribute("recentReports", reports.stream().sorted((a,b) -> b.getCreatedAt().compareTo(a.getCreatedAt())).limit(5).toList());
        } else {
            var myReports = reportRepository.findByReporterId(user.getId());
            var sorted = myReports.stream().sorted((a,b) -> b.getCreatedAt().compareTo(a.getCreatedAt())).toList();
            long open = myReports.stream().filter(r -> r.getStatus() == ReportStatus.OPEN).count();
            long matched = myReports.stream().filter(r -> r.getStatus() == ReportStatus.MATCHED).count();
            long claimed = myReports.stream().filter(r -> r.getStatus() == ReportStatus.CLAIMED).count();
            long returned = myReports.stream().filter(r -> r.getStatus() == ReportStatus.RETURNED).count();
            model.addAttribute("myReports", myReports.size());
            model.addAttribute("myLost", myReports.stream().filter(r -> r.getReportType() == ReportType.LOST).count());
            model.addAttribute("myFound", myReports.stream().filter(r -> r.getReportType() == ReportType.FOUND).count());
            model.addAttribute("myClaims", claimRepository.findByClaimantIdOrderByClaimDateDesc(user.getId()).size());
            model.addAttribute("myOpen", open);
            model.addAttribute("myMatched", matched);
            model.addAttribute("myClaimed", claimed);
            model.addAttribute("myReturned", returned);
            model.addAttribute("recentReports", sorted.stream().limit(4).toList());
        }
        return "dashboard/index";
    }
}
