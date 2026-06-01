package com.finopsportal.repository;

import com.finopsportal.model.SLAReport;
import com.finopsportal.model.Bank;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SLAReportRepository extends JpaRepository<SLAReport, Long> {
    Page<SLAReport> findByBank(Bank bank, Pageable pageable);
}
