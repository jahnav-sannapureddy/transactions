package com.moneybags.controller;

import com.moneybags.dto.StatementResponse;
import com.moneybags.dto.TransactionRequest;
import com.moneybags.exception.InsufficientBalanceException;
import com.moneybags.exception.InvalidTransactionException;
import com.moneybags.model.Enums.*;
import com.moneybags.model.Transaction;
import com.moneybags.service.TransactionService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@CrossOrigin(origins = { "http://localhost:3000", "http://localhost:4200", "http://localhost:8000" })
@RequestMapping("/api/transactions")
public class TransactionController {

    private final TransactionService transactionService;

    @Autowired
    public TransactionController(TransactionService transactionService) {
        this.transactionService = transactionService;
    }

//    @PostMapping("/transfer")
//    public ResponseEntity<?> createTransfer(@Valid @RequestBody TransactionRequest transactionRequest) {
//        try {
//            if(transactionRequest.getType() == TransactionType.TRANSFER || transactionRequest.getType() == TransactionType.PAYMENT) {
//                Transaction savedTransaction = transactionService.createTransaction(transactionRequest);
//                return ResponseEntity.status(HttpStatus.CREATED).body(savedTransaction);
//            }
//            else
//            {
//                return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
//            }
//        } catch (InsufficientBalanceException | InvalidTransactionException e) {
//            return ResponseEntity.badRequest().body(e.getMessage());
//        }
//    }
//
//    @PostMapping
//    public ResponseEntity<?> createCashTransaction(@Valid @RequestBody TransactionRequest transactionRequest) {
//        try {
//            if (transactionRequest.getType() == TransactionType.DEPOSIT || transactionRequest.getType() == TransactionType.WITHDRAW) {
//
//            Transaction savedTransaction = transactionService.createTransaction(transactionRequest);
//            return ResponseEntity.status(HttpStatus.CREATED).body(savedTransaction);
//        }
//        else{
//            return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
//            }
//        } catch (InsufficientBalanceException | InvalidTransactionException e) {
//            return ResponseEntity.badRequest().body(e.getMessage());
//        }
//    }

    @PostMapping
    public ResponseEntity<?> createTransaction(@RequestBody TransactionRequest transactionRequest) {
        try {
            Transaction savedTransaction = transactionService.createTransaction(transactionRequest);
            return ResponseEntity.status(HttpStatus.CREATED).body(savedTransaction);
        } catch (InsufficientBalanceException | InvalidTransactionException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }



    @GetMapping("/{transactionId}")
    public Transaction getTransactionById(@PathVariable String transactionId) {
        return transactionService.getTransactionById(transactionId);
    }

    @GetMapping
    public List<Transaction> getAllTransactions() {
        return transactionService.getAllTransactions();
    }

    @GetMapping("/status/{status}")
    public List<Transaction> getTransactionsByStatus(@PathVariable TransactionStatus status) {
        return transactionService.getTransactionsByStatus(status);
    }

    @GetMapping("/type/{type}")
    public List<Transaction> getTransactionsByType(@PathVariable TransactionType type) {
        return transactionService.getTransactionsByType(type);
    }

    @GetMapping("/account/{accountId}")
    public List<Transaction> getTransactionsByAccountId(@PathVariable String accountId) {
        return transactionService.getTransactionsByAccountId(accountId);
    }

    @GetMapping("/statement")
    public List<StatementResponse> getAccountStatement(@RequestParam String accountId, @RequestParam LocalDate startDate, @RequestParam LocalDate endDate) {
        return transactionService.getAccountStatement(accountId, startDate, endDate);

    }

}
