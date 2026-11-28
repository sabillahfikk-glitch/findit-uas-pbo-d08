package com.unsil.findit.repository;

import com.unsil.findit.model.entity.FoundReport;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FoundReportRepository extends JpaRepository<FoundReport, Long> {
}
