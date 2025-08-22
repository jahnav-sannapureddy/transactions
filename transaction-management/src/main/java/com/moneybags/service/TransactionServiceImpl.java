package com.moneybags.service;

import com.moneybags.clients.AccountServiceClient;
import com.moneybags.dto.AccountBalanceRequest;
import com.moneybags.dto.StatementResponse;
import com.moneybags.dto.TransactionRequest;
import com.moneybags.exception.InsufficientBalanceException;
import com.moneybags.exception.InvalidTransactionException;
import com.moneybags.exception.InvalidTransactionStatusException;
import com.moneybags.model.Enums.*;
import com.moneybags.model.Transaction;
import com.moneybags.repository.TransactionRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestParam;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class TransactionServiceImpl implements TransactionService {

    private final TransactionRepository transactionRepository;
    private final AccountServiceClient accountServiceClient;

    @Autowired
    public TransactionServiceImpl(TransactionRepository transactionRepository, AccountServiceClient accountServiceClient) {
        this.transactionRepository = transactionRepository;
        this.accountServiceClient = accountServiceClient;
    }

    @Override
    public Transaction createTransaction(TransactionRequest transactionRequest) throws InsufficientBalanceException, InvalidTransactionException {

        String sourceAccountId = transactionRequest.getSourceAccountId();
        String destinationAccountId = transactionRequest.getDestinationAccountId();

        if (sourceAccountId.equals(destinationAccountId)) {
            throw new InvalidTransactionException("Source and Destination account ids are the same!");
        }

//        BigDecimal sourceAccountBalance = BigDecimal.valueOf(accountServiceClient.getAccountBalance(transactionRequest.getSourceAccountId()).getBalance());
//        if (sourceAccountBalance.compareTo(transactionRequest.getAmount()) < 0) {
//            throw new InsufficientBalanceException("Insufficient balance in source account!");
//        }
        if(transactionRequest.getType() != TransactionType.DEPOSIT) {
            BigDecimal sourceAccountBalance = BigDecimal.valueOf(accountServiceClient.getAccountBalance(transactionRequest.getSourceAccountId()).getBalance());
            if (sourceAccountBalance.compareTo(transactionRequest.getAmount()) < 0) {
                throw new InsufficientBalanceException("Insufficient balance in source account!");
            }
        }


        Transaction transaction = new Transaction();
        transaction.setTransactionId(generateTransactionId());
        transaction.setType(transactionRequest.getType());
        transaction.setSourceAccountId(transactionRequest.getSourceAccountId());
        transaction.setDestinationAccountId(transactionRequest.getDestinationAccountId());
        transaction.setAmount(transactionRequest.getAmount());
        transaction.setCurrency(transactionRequest.getCurrency());
        transaction.setReferenceId(transactionRequest.getType().name()+transactionRequest.getInitiatedAt().toString());
        transaction.setInitiatedAt(transactionRequest.getInitiatedAt());
        transaction.setInitiatedBy(transactionRequest.getInitiatedBy());
        transaction.setDescription(transactionRequest.getDescription());
        transaction.setChannel(transactionRequest.getChannel());

        transaction.setStatus(TransactionStatus.CREATED);
        Transaction savedTransaction = transactionRepository.save(transaction);

        processTransaction(transaction);
        return savedTransaction;
    }

    private void processTransaction(Transaction transaction) {
        boolean debitSuccess = false, creditSuccess = false;
        AccountBalanceRequest debitRequest = new AccountBalanceRequest(transaction.getSourceAccountId(), transaction.getAmount(), "DEBIT");
        AccountBalanceRequest creditRequest = new AccountBalanceRequest(transaction.getDestinationAccountId(), transaction.getAmount(), "CREDIT");

        if(transaction.getType().equals(TransactionType.WITHDRAW)) {
            accountServiceClient.updateAccountBalance(debitRequest);
            transaction.setStatus(TransactionStatus.PROCESSED);
        }
        else if(transaction.getType().equals(TransactionType.DEPOSIT)) {
            accountServiceClient.updateAccountBalance(creditRequest);
            transaction.setStatus(TransactionStatus.PROCESSED);
        }
        else if(transaction.getType().equals(TransactionType.TRANSFER)) {
            try {
                debitSuccess = accountServiceClient.updateAccountBalance(debitRequest);
                creditSuccess = accountServiceClient.updateAccountBalance(creditRequest);
                transaction.setStatus(TransactionStatus.PROCESSED);
            } catch (Exception e) {
                if(debitSuccess && !creditSuccess) {
                    AccountBalanceRequest reverseDebit = new AccountBalanceRequest(transaction.getSourceAccountId(), transaction.getAmount().negate(), "DEBIT");
                    accountServiceClient.updateAccountBalance(reverseDebit);
                }
                transaction.setStatus(TransactionStatus.FAILED);
            }
        }

        transaction.setCompletedAt(LocalDateTime.now());
        transactionRepository.save(transaction);
    }

    private String generateTransactionId() {
        String transactionId;
        do {
            transactionId = "TXN_" + UUID.randomUUID().toString().replace("-", "").substring(0, 12);
        }
        while (transactionRepository.findByTransactionId(transactionId) != null);
        return transactionId;
    }

    @Override
    public List<StatementResponse> getAccountStatement(String accountId, LocalDate startDate, LocalDate endDate) {
        List<Transaction> transactions = transactionRepository.findAccountStatement(accountId, startDate.atStartOfDay(), endDate.atTime(23, 59, 59), TransactionStatus.PROCESSED);

        return transactions.stream()
                .map(transaction -> mapTransactionToStatementResponse(transaction, accountId))
                .collect(Collectors.toList());

    }

    private StatementResponse mapTransactionToStatementResponse(Transaction transaction, String accountId) {
        StatementResponse statementResponse = new StatementResponse();
        statementResponse.setReferenceId(transaction.getReferenceId());
        statementResponse.setDescription(transaction.getDescription());
        statementResponse.setInitiatedAt(transaction.getInitiatedAt());
        statementResponse.setCompletedAt(transaction.getCompletedAt());

        if (transaction.getSourceAccountId().equals(accountId)) {
            statementResponse.setAccountId(transaction.getSourceAccountId());
            statementResponse.setDrCr("D");
            statementResponse.setAmount(transaction.getAmount().toString());
        } else if (transaction.getDestinationAccountId().equals(accountId)) {
            statementResponse.setAccountId(transaction.getDestinationAccountId());
            statementResponse.setDrCr("C");
            statementResponse.setAmount(transaction.getAmount().toString());
        }

        return statementResponse;
    }

    @Override
    public Transaction getTransactionById(String transactionId) {
        return transactionRepository.findByTransactionId(transactionId);
    }

    @Override
    public List<Transaction> getAllTransactions() {
        return transactionRepository.findAll();
    }

    @Override
    public List<Transaction> getTransactionsByAccountId(String accountId) {
        return transactionRepository.findByAccountId(accountId);
    }

    @Override
    public List<Transaction> getTransactionsByStatus(TransactionStatus status) {
        return transactionRepository.findByStatus(status);
    }

    @Override
    public List<Transaction> getTransactionsByType(TransactionType type) {
        return transactionRepository.findByType(type);
    }

}
