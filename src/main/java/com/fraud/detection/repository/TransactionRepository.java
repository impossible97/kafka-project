package com.fraud.detection.repository;

import com.fraud.detection.model.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Repository
public interface TransactionRepository extends JpaRepository<Transaction, UUID> {

    @Modifying
    @Transactional
    @Query("UPDATE Transaction t SET t.status = 'SUSPICIOUS' WHERE t.id = :id")
    void markSuspicious(@Param("id") UUID id);
}

