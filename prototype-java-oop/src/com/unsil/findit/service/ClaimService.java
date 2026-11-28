package com.unsil.findit.service;

import com.unsil.findit.exception.DuplicateClaimException;
import com.unsil.findit.exception.ResourceNotFoundException;
import com.unsil.findit.exception.ValidationException;
import com.unsil.findit.model.Admin;
import com.unsil.findit.model.Claim;
import com.unsil.findit.model.ClaimStatus;
import com.unsil.findit.model.FoundReport;
import com.unsil.findit.model.Member;
import com.unsil.findit.model.ReportStatus;

public class ClaimService {

    public Claim submitClaim(String claimId, Member member, FoundReport foundReport, String proofDescription) {
        if (foundReport == null) throw new ResourceNotFoundException("Found report tidak ditemukan");
        if (foundReport.getStatus() == ReportStatus.RETURNED || foundReport.getStatus() == ReportStatus.CLOSED) {
            throw new ValidationException("Barang sudah tidak tersedia untuk diklaim");
        }
        for (Claim existing : foundReport.getClaims()) {
            if (existing.getClaimant().getId().equals(member.getId()) && existing.isPending()) {
                throw new DuplicateClaimException("Member sudah memiliki klaim pending untuk laporan ini");
            }
        }
        Claim claim = new Claim(claimId, member, foundReport, proofDescription);
        foundReport.addClaim(claim);
        if (foundReport.getStatus() == ReportStatus.OPEN) {
            foundReport.setStatus(ReportStatus.CLAIMED);
        }
        return claim;
    }

    public void verifyClaim(Admin admin, FoundReport foundReport, String claimId, boolean approved, String note) {
        Claim target = null;
        for (Claim claim : foundReport.getClaims()) {
            if (claim.getId().equals(claimId)) {
                target = claim;
                break;
            }
        }
        if (target == null) throw new ResourceNotFoundException("Claim tidak ditemukan: " + claimId);
        if (!target.isPending()) throw new ValidationException("Claim sudah diproses");

        if (approved) {
            target.approve(admin, note);
            foundReport.setStatus(ReportStatus.RETURNED);
            for (Claim other : foundReport.getClaims()) {
                if (!other.getId().equals(target.getId()) && other.isPending()) {
                    other.reject(admin, "Klaim lain telah disetujui");
                }
            }
        } else {
            target.reject(admin, note);
            boolean hasPending = false;
            for (Claim other : foundReport.getClaims()) {
                if (other.getStatus() == ClaimStatus.PENDING) {
                    hasPending = true;
                    break;
                }
            }
            if (!hasPending) {
                foundReport.setStatus(ReportStatus.MATCHED);
            }
        }
    }
}
