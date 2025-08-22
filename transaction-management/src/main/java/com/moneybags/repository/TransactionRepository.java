package com.moneybags.repository;


import com.moneybags.model.Enums.*;
import com.moneybags.model.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface TransactionRepository extends JpaRepository<Transaction, Long>{



    Transaction findByTransactionId(String transactionId);
    List<Transaction> findByType(TransactionType type);
    List<Transaction> findByStatus(TransactionStatus status);

    @Query("SELECT t FROM Transaction t WHERE t.sourceAccountId = :accountId OR t.destinationAccountId = :accountId")
    List<Transaction> findByAccountId(@Param("accountId") String accountId);

    @Query("SELECT t FROM Transaction t WHERE (t.sourceAccountId = :accountId OR t.destinationAccountId = :accountId) AND t.completedAt BETWEEN :startDate AND :endDate ORDER BY t.completedAt")
    List<Transaction> findAccountStatement(@Param("accountId") String accountId, @Param("startDate") LocalDateTime startDate, @Param("endDate") LocalDateTime endDate, @Param("status") TransactionStatus status);

}


