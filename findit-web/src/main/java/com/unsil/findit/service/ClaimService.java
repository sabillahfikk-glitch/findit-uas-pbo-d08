package com.unsil.findit.service;

import com.unsil.findit.model.entity.Claim;

import java.util.List;

public interface ClaimService {
    Claim submitClaim(String email, Long foundReportId, String proofDescription);
    List<Claim> findPendingClaims();
    List<Claim> findAllClaims();
    List<Claim> findMyClaims(String email);
    List<Claim> findClaimsForReport(Long foundReportId);
    void verifyClaim(String adminEmail, Long claimId, boolean approved, String note);
}
