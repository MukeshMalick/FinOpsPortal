package com.finopsportal.repository;

import com.finopsportal.model.Incident;
import com.finopsportal.model.Bank;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface IncidentRepository extends JpaRepository<Incident, Long> {
    Page<Incident> findBySeverity(String severity, Pageable pageable);
    Page<Incident> findByStatus(String status, Pageable pageable);
    Page<Incident> findByBank(Bank bank, Pageable pageable);
}
