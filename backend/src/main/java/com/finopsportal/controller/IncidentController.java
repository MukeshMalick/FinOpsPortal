package com.finopsportal.controller;

import com.finopsportal.dto.IncidentDto;
import com.finopsportal.model.Bank;
import com.finopsportal.model.Incident;
import com.finopsportal.repository.BankRepository;
import com.finopsportal.repository.IncidentRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.*;

import java.time.OffsetDateTime;
import java.util.Optional;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/incidents")
public class IncidentController {

    private final IncidentRepository incidentRepository;
    private final BankRepository bankRepository;

    public IncidentController(IncidentRepository incidentRepository, BankRepository bankRepository) {
        this.incidentRepository = incidentRepository;
        this.bankRepository = bankRepository;
    }

    @PostMapping
    public ResponseEntity<?> create(@RequestBody IncidentDto dto) {
        Incident inc = new Incident();
        inc.setIncidentId(dto.getIncidentId());
        inc.setTitle(dto.getTitle());
        inc.setDescription(dto.getDescription());
        inc.setSeverity(dto.getSeverity());
        inc.setStatus(dto.getStatus() == null ? "Open" : dto.getStatus());
        inc.setCreatedDate(dto.getCreatedDate() == null ? OffsetDateTime.now() : dto.getCreatedDate());
        if (dto.getBankId() != null) {
            Optional<Bank> b = bankRepository.findById(dto.getBankId());
            b.ifPresent(inc::setBank);
        }
        incidentRepository.save(inc);
        return ResponseEntity.ok(inc);
    }

    @GetMapping
    public Page<IncidentDto> list(@RequestParam(required = false) String severity,
                                  @RequestParam(required = false) String status,
                                  @RequestParam(required = false) Long bankId,
                                  Pageable pageable) {
        Page<Incident> incidentsPage;
        if (bankId != null) {
            Optional<Bank> b = bankRepository.findById(bankId);
            incidentsPage = b.map(bank -> incidentRepository.findByBank(bank, pageable)).orElseGet(() -> incidentRepository.findAll(pageable));
        } else if (severity != null) {
            incidentsPage = incidentRepository.findBySeverity(severity, pageable);
        } else if (status != null) {
            incidentsPage = incidentRepository.findByStatus(status, pageable);
        } else {
            incidentsPage = incidentRepository.findAll(pageable);
        }

        return incidentsPage.map(i -> {
            IncidentDto dto = new IncidentDto();
            dto.setIncidentId(i.getIncidentId());
            dto.setTitle(i.getTitle());
            dto.setDescription(i.getDescription());
            dto.setSeverity(i.getSeverity());
            dto.setStatus(i.getStatus());
            dto.setCreatedDate(i.getCreatedDate());
            if (i.getBank() != null) dto.setBankId(i.getBank().getId());
            return dto;
        });
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> get(@PathVariable Long id) {
        return incidentRepository.findById(id).map(i -> ResponseEntity.ok(i)).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody IncidentDto dto) {
        Optional<Incident> oi = incidentRepository.findById(id);
        if (oi.isEmpty()) return ResponseEntity.notFound().build();
        Incident inc = oi.get();
        inc.setTitle(dto.getTitle());
        inc.setDescription(dto.getDescription());
        inc.setSeverity(dto.getSeverity());
        inc.setStatus(dto.getStatus());
        if (dto.getBankId() != null) bankRepository.findById(dto.getBankId()).ifPresent(inc::setBank);
        incidentRepository.save(inc);
        return ResponseEntity.ok(inc);
    }
}
