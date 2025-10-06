package com.ABCBank_ATM.Service;

import com.ABCBank_ATM.entity.Transaction;
import com.ABCBank_ATM.Repo.TransactionRepository;
import com.ABCBank_ATM.Repo.AccountRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class TransactionService {

    @Autowired
    private TransactionRepository transactionRepository;

    @Autowired
    private AccountRepository accountRepository;


    // Method to withdraw money
    public Transaction withdraw(Long account_number, Double amount) {
        com.ABCBank_ATM.entity.Account account = accountRepository.findByAccountNumber(account_number);

        if (account != null && account.getAccount_balance() >= amount) {
            // Perform withdrawal
            account.setAccount_balance(account.getAccount_balance() - amount);
            accountRepository.save(account);

            // Create a transaction record
            Transaction transaction = new Transaction();
            transaction.setUserId(account_number);
            transaction.setAmount(amount);
            transaction.setStatus("Success");
            transaction.setTransactionType("Withdraw");
            return transactionRepository.save(transaction);
        } else {
            // Insufficient funds, return a failed transaction
            Transaction transaction = new Transaction();
            transaction.setUserId(account_number);
            transaction.setAmount(amount);
            transaction.setStatus("Insufficient Funds");
            transaction.setTransactionType("Withdraw");
            return transactionRepository.save(transaction);
        }
    }

    // Method to check balance
    public Double checkBalance(Long account_number) {
        com.ABCBank_ATM.entity.Account account = accountRepository.findByAccountNumber(account_number);
        return account != null ? account.getAccount_balance() : 0.0;
    }
}

