package com.ABCBank_ATM.Controller;


import com.ABCBank_ATM.Service.AccountService;
import com.ABCBank_ATM.entity.Account;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/account")
public class AccountServiceController {
    @Autowired
    AccountService service;
    //Create the Account
    @PostMapping("/create")
    public ResponseEntity<Account> creatAccount(@RequestBody Account account) {

        Account createAccount =  service.createAccount(account);

        return ResponseEntity.status(HttpStatus.CREATED).body(createAccount);
    }
    //Get account
    @GetMapping("/{accountNumber}")
    public Account getAccountByAccountNumber(@PathVariable Long accountNumber){
        Account account = service.getAccountDetailsByAccountNumber(accountNumber);
        return account;

    }
    //Get All Account
    @GetMapping("/getallaccounts")
    public List<Account> getAllAccountDetails(){
        List<Account> allAccountDetails = service.getAllAccountDetails();
        return allAccountDetails;
    }
}
