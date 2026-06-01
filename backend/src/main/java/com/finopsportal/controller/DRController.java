package com.finopsportal.controller;

import com.finopsportal.dto.DRDto;
import com.finopsportal.model.Bank;
import com.finopsportal.model.DRReport;
import com.finopsportal.repository.BankRepository;
import com.finopsportal.repository.DRReportRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/dr")
public class DRController {
    private final DRReportRepository drReportRepository;
    private final BankRepository bankRepository;

    public DRController(DRReportRepository drReportRepository, BankRepository bankRepository) {
        this.drReportRepository = drReportRepository;
        this.bankRepository = bankRepository;
    }

    @PostMapping
    public ResponseEntity<?> create(@RequestBody DRDto dto) {
        DRReport r = new DRReport();
        r.setDrillId(dto.getDrillId());
        r.setSystemName(dto.getSystemName());
        r.setTestDate(dto.getTestDate());
        r.setRto(dto.getRto());
        r.setResult(dto.getResult());
        r.setObservations(dto.getObservations());
        if (dto.getBankId() != null) bankRepository.findById(dto.getBankId()).ifPresent(r::setBank);
        drReportRepository.save(r);
        return ResponseEntity.ok(r);
    }

    @GetMapping
    public Page<DRDto> list(@RequestParam(required = false) Long bankId, Pageable pageable) {
        Page<DRReport> records;
        if (bankId != null) {
            Optional<Bank> b = bankRepository.findById(bankId);
            records = b.map(bank -> drReportRepository.findByBank(bank, pageable)).orElseGet(() -> drReportRepository.findAll(pageable));
        } else {
            records = drReportRepository.findAll(pageable);
        }

        return records.map(r -> {
            DRDto d = new DRDto();
            d.setDrillId(r.getDrillId());
            d.setSystemName(r.getSystemName());
            d.setTestDate(r.getTestDate());
            d.setRto(r.getRto());
            d.setResult(r.getResult());
            d.setObservations(r.getObservations());
            if (r.getBank() != null) d.setBankId(r.getBank().getId());
            return d;
        });
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> get(@PathVariable Long id) {
        return drReportRepository.findById(id).map(r -> ResponseEntity.ok(r)).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody DRDto dto) {
        Optional<DRReport> or = drReportRepository.findById(id);
        if (or.isEmpty()) return ResponseEntity.notFound().build();
        DRReport r = or.get();
        r.setSystemName(dto.getSystemName());
        r.setTestDate(dto.getTestDate());
        r.setRto(dto.getRto());
        r.setResult(dto.getResult());
        r.setObservations(dto.getObservations());
        if (dto.getBankId() != null) bankRepository.findById(dto.getBankId()).ifPresent(r::setBank);
        drReportRepository.save(r);
        return ResponseEntity.ok(r);
    }
}
