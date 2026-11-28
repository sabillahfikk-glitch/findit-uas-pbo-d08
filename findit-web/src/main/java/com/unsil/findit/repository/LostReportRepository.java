package com.unsil.findit.repository;

import com.unsil.findit.model.entity.LostReport;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LostReportRepository extends JpaRepository<LostReport, Long> {
}
