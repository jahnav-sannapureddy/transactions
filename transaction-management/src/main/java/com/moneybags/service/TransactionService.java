package com.moneybags.service;

import com.moneybags.dto.StatementResponse;
import com.moneybags.dto.TransactionRequest;
import com.moneybags.exception.InsufficientBalanceException;
import com.moneybags.exception.InvalidTransactionException;
import com.moneybags.model.Enums;
import com.moneybags.model.Transaction;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

public interface TransactionService {

    public Transaction createTransaction(TransactionRequest transactionRequest) throws InsufficientBalanceException, InvalidTransactionException;

    Transaction getTransactionById(String transactionId);

    List<Transaction> getAllTransactions();

    List<Transaction> getTransactionsByAccountId(String accountId);

    List<Transaction> getTransactionsByStatus(Enums.TransactionStatus status);

    List<Transaction> getTransactionsByType(Enums.TransactionType type);

    List<StatementResponse> getAccountStatement(String accountId, LocalDate startDate, LocalDate endDate);
}
