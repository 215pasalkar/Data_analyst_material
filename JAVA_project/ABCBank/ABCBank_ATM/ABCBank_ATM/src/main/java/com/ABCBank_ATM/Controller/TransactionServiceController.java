package com.ABCBank_ATM.Controller;

import com.ABCBank_ATM.entity.Transaction;
import com.ABCBank_ATM.Service.TransactionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/transactions")

public class TransactionServiceController {

    @Autowired
    private TransactionService transactionService;

    // Endpoint to withdraw money
    @PostMapping("/withdraw/{accountNumber}")
    public Transaction withdraw(@PathVariable Long accountNumber, @RequestParam Double amount) {
        return transactionService.withdraw(accountNumber, amount);
    }

    // Endpoint to check balance
    @GetMapping("/balance/{accountNumber}")
    public Double checkBalance(@PathVariable Long accountNumber) {
        return transactionService.checkBalance(accountNumber);
    }
}

