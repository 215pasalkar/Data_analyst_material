package com.ABCBank.ABCBank_Branch.Service;

import com.ABCBank.ABCBank_Branch.entity.Account;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public interface AccountService {
    //crete account
    public Account createAccount(Account account);
    //get account details
    public Account getAccountDetailsByAccountNumber(Long accountNumber);
    //get account list
    public List<Account> getAllAccountDetails();
    //deposit amount
    public Account depositAmount(Long accountNumber,Double amount);
    //withdraw amount
    public ResponseEntity<Object> withdrawAmount(Long accountNumber, Double amount);
    //close account
    public void closeAccount(Long accountNumber);
}
