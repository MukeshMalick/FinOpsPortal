package com.finopsportal.controller;

import com.finopsportal.model.Bank;
import com.finopsportal.repository.BankRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/banks")
public class BankController {
    private final BankRepository bankRepository;

    public BankController(BankRepository bankRepository) {
        this.bankRepository = bankRepository;
    }

    @PostMapping
    public ResponseEntity<?> create(@RequestBody Bank bank) {
        Bank b = bankRepository.save(bank);
        return ResponseEntity.ok(b);
    }

    @GetMapping
    public List<Bank> list() { return bankRepository.findAll(); }
}
