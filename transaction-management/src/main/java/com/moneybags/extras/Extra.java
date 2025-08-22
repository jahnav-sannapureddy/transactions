package com.moneybags.extras;

import com.moneybags.model.Enums;
import com.moneybags.model.Transaction;
import com.moneybags.service.TransactionServiceImpl;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

public class Extra {
}


// TransactionServiceImpl.java
//@Override
//public Transaction updateTransaction(Transaction transaction) {
//    Transaction existingTransaction = getTransactionById(transaction.getTransactionId());
//    if (existingTransaction != null) {
//        // Update the existing transaction with new values
//        existingTransaction.setTransactionId(transaction.getTransactionId());
//        existingTransaction.setType(transaction.getType());
//        existingTransaction.setSourceAccountId(transaction.getSourceAccountId());
//        existingTransaction.setDestinationAccountId(transaction.getDestinationAccountId());
//        existingTransaction.setAmount(transaction.getAmount());
//        existingTransaction.setCurrency(transaction.getCurrency());
//        existingTransaction.setStatus(transaction.getStatus());
//        existingTransaction.setReferenceId(transaction.getReferenceId());
//        existingTransaction.setInitiatedBy(transaction.getInitiatedBy());
//        existingTransaction.setChannel(transaction.getChannel());
//        existingTransaction.setInitiatedAt(transaction.getInitiatedAt());
//        existingTransaction.setCompletedAt(transaction.getCompletedAt());
//        existingTransaction.setDescription(transaction.getDescription());
//        return transactionRepository.save(existingTransaction);
//    } else {
//        return null; // or throw an exception
//    }
//}

//Create transaction
//Comes under validations
//        Transaction existingTransaction = transactionRepository.findByTransactionId(transaction.getTransactionId());
//        if (existingTransaction != null) {
//            return false;
//        }

//    @Override
//    public List<Transaction> getTransactionsInitiatedBetween(LocalDateTime start, LocalDateTime end) {
//        return transactionRepository.findByInitiatedAtIsBetween(start, end);
//    }
//
//    @Override
//    public List<Transaction> getTransactionsCompletedBetween(LocalDateTime start, LocalDateTime end) {
//        return transactionRepository.findByCompletedAtIsBetween(start, end);
//    }

//@Override
//@Transactional
//public boolean deleteTransaction(String transactionId) {
//    return transactionRepository.deleteByTransactionId(transactionId) != 0;
//}


//
//TransactionService.java
//
//    List<Transaction> getTransactionsInitiatedBetween(LocalDateTime start, LocalDateTime end);
//
//    List<Transaction> getTransactionsCompletedBetween(LocalDateTime start, LocalDateTime end);

//Transaction updateTransaction(Transaction transaction);
//
//@Modifying
//boolean deleteTransaction(String transactionId);


//TransactionController.java

//    @GetMapping("/initiated/{start}/{end}")
//    public List<Transaction> getTransactionsInitiatedBetween(@PathVariable LocalDateTime start, @PathVariable LocalDateTime end) {
//        return transactionService.getTransactionsInitiatedBetween(start, end);
//    }
//
//    @GetMapping("/completed/{start}/{end}")
//    public List<Transaction> getTransactionsCompletedBetween(@PathVariable LocalDateTime start, @PathVariable LocalDateTime end) {
//        return transactionService.getTransactionsCompletedBetween(start, end);
//    }
//
//@PutMapping("/{transactionId}")
//public Transaction updateTransaction(@PathVariable String transactionId, @RequestBody Transaction transaction) {
//    transaction.setTransactionId(transactionId);
//    return transactionService.updateTransaction(transaction);
//}
//
//@DeleteMapping("/{transactionId}")
//public ResponseEntity<String> deleteTransaction(@PathVariable String transactionId) {
//    boolean result = transactionService.deleteTransaction(transactionId);
//    if (result) {
//        return new ResponseEntity<String>(HttpStatusCode.valueOf(200));
//    } else {
//        return new ResponseEntity<String>(HttpStatusCode.valueOf(404));
//    }
//}


//TransactionRepository.java
//@Query("SELECT t FROM Transaction t WHERE (t.sourceAccountId = :accountId OR t.destinationAccountId = :accountId) AND t.status = :status ")
//List<Transaction> findByAccountIdAndStatus(@Param("accountId") String accountId, @Param("status") Enums.TransactionStatus status);
//
//   int deleteByTransactionId(String transactionId);
//List<Transaction> findBySourceAccountId(String sourceAccountId);
//List<Transaction> findByDestinationAccountId(String destinationAccountId);
//List<Transaction> findByInitiatedAtIsBetween(LocalDateTime start,  LocalDateTime end);
//List<Transaction> findByCompletedAtIsBetween(LocalDateTime start,  LocalDateTime end);