package com.fraud.detection.service;

import com.fraud.detection.model.Transaction;
import com.fraud.detection.repository.TransactionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import jakarta.transaction.Transactional;
import java.util.UUID;

@Service
public class FraudProcessor {

    private final TransactionRepository repository;

    @Autowired
    public FraudProcessor(TransactionRepository repository) {
        this.repository = repository;
    }

    @KafkaListener(topics = "fraud-alerts", groupId = "fraud-processor")
    @Transactional
    public void handleFraudAlert(String message) {
        System.out.println("Received fraud alert: " + message);

        if (message != null && message.contains("Fraud detected")) {
            // Предполагаем, что UUID транзакции передаётся в сообщении
            String[] parts = message.split(" ");
            UUID transactionId = UUID.fromString(parts[4]); // заменяем Long на UUID

            Transaction tx = repository.findById(transactionId)
                    .orElseThrow(() -> new RuntimeException("Transaction not found: " + transactionId));

            tx.setStatus(Transaction.Status.SUSPICIOUS);
            repository.save(tx);
        }
    }
}
