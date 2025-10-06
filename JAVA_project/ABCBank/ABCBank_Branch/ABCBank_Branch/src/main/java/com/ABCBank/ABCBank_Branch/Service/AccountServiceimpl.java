package com.ABCBank.ABCBank_Branch.Service;

import com.ABCBank.ABCBank_Branch.entity.Account;
import com.ABCBank.ABCBank_Branch.repo.AccountRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AccountServiceimpl implements AccountService {

    @Autowired
    private AccountRepository accountRepository;

    // Create an account
    @Override
    @CacheEvict (value = "accounts", allEntries = true)
    public Account createAccount(Account account) {
        return accountRepository.save(account);  // Save the account to the repository
    }

    // Get account details by account number
    @Override
    @Cacheable (value = "accounts", key = "#accountNumber")
    public Account getAccountDetailsByAccountNumber(Long accountNumber) {
        Optional<Account> account = accountRepository.findById(accountNumber); // Find account by ID
        return account.orElse(null); // Return account or null if not found
    }

    // Get all account details
    @Override
    public List<Account> getAllAccountDetails() {
        return accountRepository.findAll();  // Retrieve all accounts
    }

    // Deposit amount into the account
    @Override
    @CachePut(value = "accounts", key = "#accountNumber")
    public Account depositAmount(Long accountNumber, Double amount) {
        Optional<Account> optionalAccount = accountRepository.findById(accountNumber);
        if (optionalAccount.isPresent()) {
            Account account = optionalAccount.get();
            account.setAccount_balance(account.getAccount_balance() + amount);  // Update balance
            return accountRepository.save(account);  // Save updated account
        }
        return null;  // Return null if account not found
    }

    // Withdraw amount from the account
    @Override
    @CachePut(value = "accounts", key = "#accountNumber")
    public ResponseEntity<Object> withdrawAmount(Long accountNumber, Double amount) {
        Optional<Account> optionalAccount = accountRepository.findById(accountNumber);
        if (optionalAccount.isPresent()) {
            Account account = optionalAccount.get();
            if (account.getAccount_balance() >= amount) {
                account.setAccount_balance(account.getAccount_balance() - amount);  // Deduct amount
                accountRepository.save(account);  // Save updated account
                return ResponseEntity.ok("Withdrawal successful");
            } else {
                return ResponseEntity.status(400).body("Insufficient balance");
            }
        }
        return ResponseEntity.status(404).body("Account not found");
    }

    // Close the account
    @Override
    @CacheEvict(value = "accounts",key = "#accountNumber")
    public void closeAccount(Long accountNumber) {
        Optional<Account> optionalAccount = accountRepository.findById(accountNumber);
        if (optionalAccount.isPresent()) {
            accountRepository.delete(optionalAccount.get());  // Delete the account
        }
    }
}
