package com.ABCBank.ABCBank_Branch.Contoller;

import com.ABCBank.ABCBank_Branch.Service.AccountService;
import com.ABCBank.ABCBank_Branch.entity.Account;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/account")
public class AccountController {
    @Autowired
    AccountService service;
    //Create the Account
    @PostMapping("/create")
    public ResponseEntity<Account> createAccount(@RequestBody Account account) {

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
    //Deposit Amount
    @PutMapping("/deposit/{accountNumber}/{amount}")
    public Account depositeAccount(@PathVariable Long accountNumber, @PathVariable Double amount){
        return service.depositAmount(accountNumber, amount);

    }
    //Withdraw amount
    @PutMapping("/withdraw/{accountNumber}/{amount}")
    public ResponseEntity<Object> withdrawAccount(@PathVariable Long accountNumber, @PathVariable Double amount) {
        ResponseEntity<Object> account = service.withdrawAmount(accountNumber, amount);
        return account;
    }
    //Delete Account
    @DeleteMapping("/delete/{accountNumber}")
    public ResponseEntity<String> deleteAccount(@PathVariable Long accountNumber) {
        service.closeAccount(accountNumber);
        return ResponseEntity.status(HttpStatus.ACCEPTED).body("Account Closed");
    }

}
