package com.unsil.findit.repository;

import com.unsil.findit.model.entity.MatchResult;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;

public interface MatchResultRepository extends JpaRepository<MatchResult, Long> {
    @Query("SELECT m FROM MatchResult m JOIN FETCH m.lostReport JOIN FETCH m.foundReport WHERE m.lostReport.id = :lostReportId ORDER BY m.score DESC")
    List<MatchResult> findByLostReportId(@Param("lostReportId") Long lostReportId);

    @Query("SELECT m FROM MatchResult m JOIN FETCH m.lostReport JOIN FETCH m.foundReport WHERE m.foundReport.id = :foundReportId ORDER BY m.score DESC")
    List<MatchResult> findByFoundReportId(@Param("foundReportId") Long foundReportId);

    boolean existsByLostReportIdAndFoundReportId(Long lostReportId, Long foundReportId);
}
