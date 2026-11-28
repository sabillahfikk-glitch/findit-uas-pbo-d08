package com.unsil.findit.repository;

import com.unsil.findit.model.entity.Report;
import com.unsil.findit.model.enums.ReportStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;
import java.util.Optional;

public interface ReportRepository extends JpaRepository<Report, Long> {
    List<Report> findByStatus(ReportStatus status);

    @Query("SELECT r FROM Report r JOIN FETCH r.reporter WHERE r.reporter.id = :reporterId ORDER BY r.createdAt DESC")
    List<Report> findByReporterId(@Param("reporterId") Long reporterId);

    @Query("SELECT r FROM Report r JOIN FETCH r.reporter ORDER BY r.createdAt DESC")
    List<Report> findAllWithReporter();

    @Query("SELECT r FROM Report r JOIN FETCH r.reporter WHERE r.id = :id")
    Optional<Report> findByIdWithReporter(@Param("id") Long id);
}
