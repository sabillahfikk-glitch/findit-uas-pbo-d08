package com.unsil.findit.service.impl;

import com.unsil.findit.exception.DuplicateClaimException;
import com.unsil.findit.exception.ResourceNotFoundException;
import com.unsil.findit.exception.ValidationException;
import com.unsil.findit.model.entity.*;
import com.unsil.findit.model.enums.ClaimStatus;
import com.unsil.findit.model.enums.NotificationType;
import com.unsil.findit.model.enums.ReportStatus;
import com.unsil.findit.repository.ClaimRepository;
import com.unsil.findit.repository.FoundReportRepository;
import com.unsil.findit.repository.NotificationRepository;
import com.unsil.findit.repository.UserRepository;
import com.unsil.findit.service.ClaimService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Comparator;
import java.util.List;

@Service
public class ClaimServiceImpl implements ClaimService {

    private final ClaimRepository claimRepository;
    private final FoundReportRepository foundReportRepository;
    private final UserRepository userRepository;
    private final NotificationRepository notificationRepository;

    public ClaimServiceImpl(ClaimRepository claimRepository, FoundReportRepository foundReportRepository,
                            UserRepository userRepository, NotificationRepository notificationRepository) {
        this.claimRepository = claimRepository;
        this.foundReportRepository = foundReportRepository;
        this.userRepository = userRepository;
        this.notificationRepository = notificationRepository;
    }

    @Override
    @Transactional
    public Claim submitClaim(String email, Long foundReportId, String proofDescription) {
        User user = userRepository.findByEmail(email).orElseThrow(() -> new ResourceNotFoundException("User tidak ditemukan"));
        if (!(user instanceof Member member)) throw new ValidationException("Hanya member yang dapat mengajukan klaim");
        FoundReport report = foundReportRepository.findById(foundReportId).orElseThrow(() -> new ResourceNotFoundException("Laporan ditemukan tidak ada"));
        if (report.getStatus() == ReportStatus.RETURNED || report.getStatus() == ReportStatus.CLOSED) {
            throw new ValidationException("Barang sudah tidak tersedia untuk diklaim");
        }
        boolean duplicate = claimRepository.findByFoundReportIdOrderByClaimDateDesc(foundReportId).stream().anyMatch(c ->
                c.getClaimant().getId().equals(member.getId()) && c.getStatus() == ClaimStatus.PENDING);
        if (duplicate) throw new DuplicateClaimException("Anda sudah memiliki klaim pending untuk barang ini");

        Claim claim = new Claim(report, member, proofDescription);
        Claim saved = claimRepository.save(claim);
        if (report.getStatus() == ReportStatus.OPEN || report.getStatus() == ReportStatus.MATCHED) {
            report.setStatus(ReportStatus.CLAIMED);
            foundReportRepository.save(report);
        }
        notificationRepository.save(new Notification(report.getReporter(), NotificationType.CLAIM_SUBMITTED,
                "Klaim baru diajukan untuk barang temuan \"" + report.getItemName() + "\". Silakan tunggu verifikasi admin."));
        return saved;
    }

    @Override
    @Transactional(readOnly = true)
    public List<Claim> findPendingClaims() {
        return claimRepository.findByStatus(ClaimStatus.PENDING).stream()
                .sorted(Comparator.comparing(Claim::getClaimDate).reversed()).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<Claim> findAllClaims() {
        return claimRepository.findAllWithDetails();
    }

    @Override
    @Transactional(readOnly = true)
    public List<Claim> findMyClaims(String email) {
        User user = userRepository.findByEmail(email).orElseThrow(() -> new ResourceNotFoundException("User tidak ditemukan"));
        return claimRepository.findByClaimantIdOrderByClaimDateDesc(user.getId());
    }

    @Override
    @Transactional(readOnly = true)
    public List<Claim> findClaimsForReport(Long foundReportId) {
        return claimRepository.findByFoundReportIdOrderByClaimDateDesc(foundReportId);
    }

    @Override
    @Transactional
    public void verifyClaim(String adminEmail, Long claimId, boolean approved, String note) {
        User user = userRepository.findByEmail(adminEmail).orElseThrow(() -> new ResourceNotFoundException("Admin tidak ditemukan"));
        if (!(user instanceof Admin admin)) throw new ValidationException("Hanya admin yang dapat verifikasi");
        Claim claim = claimRepository.findById(claimId).orElseThrow(() -> new ResourceNotFoundException("Klaim tidak ditemukan"));
        if (claim.getStatus() != ClaimStatus.PENDING) throw new ValidationException("Klaim sudah diproses");

        FoundReport report = claim.getFoundReport();
        if (approved) {
            claim.approve(admin, note);
            report.setStatus(ReportStatus.RETURNED);
            notificationRepository.save(new Notification(claim.getClaimant(), NotificationType.CLAIM_APPROVED,
                    "Klaim Anda untuk \"" + report.getItemName() + "\" disetujui. " + (note != null ? note : "")));
            for (Claim other : claimRepository.findByFoundReportIdOrderByClaimDateDesc(report.getId())) {
                if (!other.getId().equals(claim.getId()) && other.getStatus() == ClaimStatus.PENDING) {
                    other.reject(admin, "Klaim lain telah disetujui");
                    claimRepository.save(other);
                    notificationRepository.save(new Notification(other.getClaimant(), NotificationType.CLAIM_REJECTED,
                            "Klaim Anda untuk \"" + report.getItemName() + "\" ditolak karena klaim lain disetujui."));
                }
            }
        } else {
            claim.reject(admin, note);
            notificationRepository.save(new Notification(claim.getClaimant(), NotificationType.CLAIM_REJECTED,
                    "Klaim Anda untuk \"" + report.getItemName() + "\" ditolak. " + (note != null ? note : "")));
            boolean hasPending = claimRepository.findByFoundReportIdOrderByClaimDateDesc(report.getId()).stream()
                    .anyMatch(c -> c.getStatus() == ClaimStatus.PENDING && !c.getId().equals(claim.getId()));
            if (!hasPending && report.getStatus() == ReportStatus.CLAIMED) {
                report.setStatus(ReportStatus.MATCHED);
            }
        }
        claimRepository.save(claim);
        foundReportRepository.save(report);
    }
}
