package com.fraud.detection.controller;

import com.fraud.detection.model.Transaction;
import com.fraud.detection.repository.TransactionRepository;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDateTime;

@RestController
@RequestMapping("/transactions")
public class TransactionController {

    private final TransactionRepository repository;

    public TransactionController(TransactionRepository repository) {
        this.repository = repository;
    }

    @PostMapping
    public Transaction createTransaction(@RequestBody Transaction transaction) {
        transaction.setStatus(Transaction.Status.NEW);
        transaction.setTimestamp(LocalDateTime.now());
        return repository.save(transaction);
    }
}
