package com.finopsportal.repository;

import com.finopsportal.model.ReleaseRecord;
import com.finopsportal.model.Bank;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ReleaseRepository extends JpaRepository<ReleaseRecord, Long> {
    Page<ReleaseRecord> findByApplicationName(String applicationName, Pageable pageable);
    Page<ReleaseRecord> findByBank(Bank bank, Pageable pageable);
}
