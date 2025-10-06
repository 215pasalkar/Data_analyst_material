package com.ABCBank_ATM.Service;

import com.ABCBank_ATM.Repo.AccountRepository;
import com.ABCBank_ATM.entity.Account;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public abstract class AccountService {

    private final AccountRepository accountRepository;

    @Autowired
    public AccountService(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }

    //crete account
    public abstract Account createAccount(Account account);
    //get account details
    public abstract Account getAccountDetailsByAccountNumber(Long accountNumber);
    //get account list
    public abstract List<Account> getAllAccountDetails();


}
