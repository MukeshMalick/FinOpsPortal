package com.finopsportal.repository;

import com.finopsportal.model.DRReport;
import com.finopsportal.model.Bank;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DRReportRepository extends JpaRepository<DRReport, Long> {
    Page<DRReport> findByBank(Bank bank, Pageable pageable);
}
