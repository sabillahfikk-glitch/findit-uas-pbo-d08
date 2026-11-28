package com.unsil.findit.repository;

import com.unsil.findit.model.entity.Claim;
import com.unsil.findit.model.enums.ClaimStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;

public interface ClaimRepository extends JpaRepository<Claim, Long> {
    @Query("SELECT c FROM Claim c JOIN FETCH c.foundReport JOIN FETCH c.claimant LEFT JOIN FETCH c.reviewer WHERE c.status = :status ORDER BY c.claimDate DESC")
    List<Claim> findByStatus(@Param("status") ClaimStatus status);

    @Query("SELECT c FROM Claim c JOIN FETCH c.foundReport JOIN FETCH c.claimant LEFT JOIN FETCH c.reviewer ORDER BY c.claimDate DESC")
    List<Claim> findAllWithDetails();

    @Query("SELECT c FROM Claim c JOIN FETCH c.foundReport JOIN FETCH c.claimant LEFT JOIN FETCH c.reviewer WHERE c.claimant.id = :claimantId ORDER BY c.claimDate DESC")
    List<Claim> findByClaimantIdOrderByClaimDateDesc(@Param("claimantId") Long claimantId);

    @Query("SELECT c FROM Claim c JOIN FETCH c.foundReport JOIN FETCH c.claimant LEFT JOIN FETCH c.reviewer WHERE c.foundReport.id = :foundReportId ORDER BY c.claimDate DESC")
    List<Claim> findByFoundReportIdOrderByClaimDateDesc(@Param("foundReportId") Long foundReportId);
}
