package com.finopsportal.controller;

import com.finopsportal.dto.ReleaseDto;
import com.finopsportal.model.Bank;
import com.finopsportal.model.ReleaseRecord;
import com.finopsportal.repository.BankRepository;
import com.finopsportal.repository.ReleaseRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/releases")
public class ReleaseController {
    private final ReleaseRepository releaseRepository;
    private final BankRepository bankRepository;

    public ReleaseController(ReleaseRepository releaseRepository, BankRepository bankRepository) {
        this.releaseRepository = releaseRepository;
        this.bankRepository = bankRepository;
    }

    @PostMapping
    public ResponseEntity<?> create(@RequestBody ReleaseDto dto) {
        ReleaseRecord r = new ReleaseRecord();
        r.setReleaseId(dto.getReleaseId());
        r.setApplicationName(dto.getApplicationName());
        r.setVersion(dto.getVersion());
        r.setDeploymentDate(dto.getDeploymentDate());
        r.setStatus(dto.getStatus());
        if (dto.getBankId() != null) bankRepository.findById(dto.getBankId()).ifPresent(r::setBank);
        releaseRepository.save(r);
        return ResponseEntity.ok(r);
    }

    @GetMapping
    public Page<ReleaseDto> list(@RequestParam(required = false) String applicationName,
                                 @RequestParam(required = false) Long bankId,
                                 Pageable pageable) {
        Page<ReleaseRecord> records;
        if (bankId != null) {
            Optional<Bank> b = bankRepository.findById(bankId);
            records = b.map(bank -> releaseRepository.findByBank(bank, pageable)).orElseGet(() -> releaseRepository.findAll(pageable));
        } else if (applicationName != null) {
            records = releaseRepository.findByApplicationName(applicationName, pageable);
        } else {
            records = releaseRepository.findAll(pageable);
        }

        return records.map(r -> {
            ReleaseDto dto = new ReleaseDto();
            dto.setReleaseId(r.getReleaseId());
            dto.setApplicationName(r.getApplicationName());
            dto.setVersion(r.getVersion());
            dto.setDeploymentDate(r.getDeploymentDate());
            dto.setStatus(r.getStatus());
            if (r.getBank() != null) dto.setBankId(r.getBank().getId());
            return dto;
        });
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> get(@PathVariable Long id) {
        return releaseRepository.findById(id).map(r -> ResponseEntity.ok(r)).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody ReleaseDto dto) {
        Optional<ReleaseRecord> or = releaseRepository.findById(id);
        if (or.isEmpty()) return ResponseEntity.notFound().build();
        ReleaseRecord r = or.get();
        r.setApplicationName(dto.getApplicationName());
        r.setVersion(dto.getVersion());
        r.setDeploymentDate(dto.getDeploymentDate());
        r.setStatus(dto.getStatus());
        if (dto.getBankId() != null) bankRepository.findById(dto.getBankId()).ifPresent(r::setBank);
        releaseRepository.save(r);
        return ResponseEntity.ok(r);
    }
}
