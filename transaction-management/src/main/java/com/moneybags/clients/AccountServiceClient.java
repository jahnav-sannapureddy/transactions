package com.moneybags.clients;

import com.moneybags.dto.AccountBalanceRequest;
import com.moneybags.dto.BalanceResponse;
import com.moneybags.dto.MessageResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.math.BigDecimal;

@Service
public class AccountServiceClient {

    private final RestTemplate restTemplate;

    @Autowired
    public AccountServiceClient(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public BalanceResponse getAccountBalance(String accountNumber) {
//        return new BalanceResponse(1L, 10000);
        return restTemplate.getForObject("http://localhost:8083/account-balances/accountNumber/{accountNumber}", BalanceResponse.class, accountNumber);
    }

    public boolean updateAccountBalance(AccountBalanceRequest accountBalanceRequest) {
//        System.out.println("debitAccount called for account " + accountId);
        MessageResponse messageResponse = (MessageResponse) restTemplate.postForObject("http://localhost:8083/account-balances/accountNumber", accountBalanceRequest, MessageResponse.class);
        return true;
    }

//    public boolean creditAccount(String accountId, BigDecimal amount) {
//        System.out.println("creditAccount called for account " + accountId);
////        restTemplate.postForObject("http://localhost:9090account-service/accounts/{accountId}/credit", amount, Object.class, accountId);
//        return true;
//    }

}

//
//@FeignClient(name = "account-service")
//public interface AccountServiceClient {
//
//    @GetMapping("/accounts/{accountId}/balance")
//    BigDecimal getAccountBalance(@PathVariable("accountId") Long accountId);
//
//    @PostMapping("/accounts/{accountId}/debit")
//    void debitAccount(@PathVariable("accountId") Long accountId, @RequestBody BigDecimal amount);
//
//    @PostMapping("/accounts/{accountId}/credit")
//    void creditAccount(@PathVariable("accountId") Long accountId, @RequestBody BigDecimal amount);
//
//    @GetMapping("/accounts/{accountId}")
//    Account getAccountDetails(@PathVariable("accountId") Long accountId);
//}
////
////@FeignClient(name = "statement-service")
//public interface StatementServiceClient {
//
//    @PostMapping("/accounts/{accountId}/statements")
//    void updateAccountStatement(@PathVariable("accountId") Long accountId, @RequestBody Transaction transaction);
//
//    @GetMapping("/accounts/{accountId}/statements")
//    List<Transaction> getAccountStatement(@PathVariable("accountId") Long accountId, @RequestParam("startDate") Date startDate, @RequestParam("endDate") Date endDate);
//}