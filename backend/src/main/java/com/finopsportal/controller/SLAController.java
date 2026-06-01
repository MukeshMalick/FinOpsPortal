package com.finopsportal.controller;

import com.finopsportal.dto.SLADto;
import com.finopsportal.model.Bank;
import com.finopsportal.model.SLAReport;
import com.finopsportal.repository.BankRepository;
import com.finopsportal.repository.SLAReportRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/sla")
public class SLAController {
    private final SLAReportRepository slaRepository;
    private final BankRepository bankRepository;

    public SLAController(SLAReportRepository slaRepository, BankRepository bankRepository) {
        this.slaRepository = slaRepository;
        this.bankRepository = bankRepository;
    }

    @PostMapping
    public ResponseEntity<?> create(@RequestBody SLADto dto) {
        SLAReport r = new SLAReport();
        r.setServiceName(dto.getServiceName());
        r.setSlaTarget(dto.getSlaTarget());
        r.setActualPerformance(dto.getActualPerformance());
        r.setBreach(dto.isBreach());
        r.setMonth(dto.getMonth());
        if (dto.getBankId() != null) bankRepository.findById(dto.getBankId()).ifPresent(r::setBank);
        slaRepository.save(r);
        return ResponseEntity.ok(r);
    }

    @GetMapping
    public Page<SLADto> list(@RequestParam(required = false) Long bankId, Pageable pageable) {
        Page<SLAReport> records;
        if (bankId != null) {
            Optional<Bank> b = bankRepository.findById(bankId);
            records = b.map(bank -> slaRepository.findByBank(bank, pageable)).orElseGet(() -> slaRepository.findAll(pageable));
        } else {
            records = slaRepository.findAll(pageable);
        }

        return records.map(r -> {
            SLADto d = new SLADto();
            d.setServiceName(r.getServiceName());
            d.setSlaTarget(r.getSlaTarget());
            d.setActualPerformance(r.getActualPerformance());
            d.setBreach(r.isBreach());
            d.setMonth(r.getMonth());
            if (r.getBank() != null) d.setBankId(r.getBank().getId());
            return d;
        });
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> get(@PathVariable Long id) {
        return slaRepository.findById(id).map(r -> ResponseEntity.ok(r)).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody SLADto dto) {
        Optional<SLAReport> or = slaRepository.findById(id);
        if (or.isEmpty()) return ResponseEntity.notFound().build();
        SLAReport r = or.get();
        r.setServiceName(dto.getServiceName());
        r.setSlaTarget(dto.getSlaTarget());
        r.setActualPerformance(dto.getActualPerformance());
        r.setBreach(dto.isBreach());
        r.setMonth(dto.getMonth());
        if (dto.getBankId() != null) bankRepository.findById(dto.getBankId()).ifPresent(r::setBank);
        slaRepository.save(r);
        return ResponseEntity.ok(r);
    }
}
