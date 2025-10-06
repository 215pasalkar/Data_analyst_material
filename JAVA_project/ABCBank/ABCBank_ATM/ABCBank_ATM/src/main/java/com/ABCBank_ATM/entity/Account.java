package com.ABCBank_ATM.entity;

import jakarta.persistence.*;

import java.util.Optional;

@Entity
public class Account {

    @Id
    private Long accountNumber;
    private String account_name;
    private Double account_balance;

    // Getters and setters

    public Long getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(Long accountNumber) {
        this.accountNumber = accountNumber;
    }

    public String getAccount_name() {
        return account_name;
    }

    public void setAccount_name(String account_name) {
        this.account_name = account_name;
    }

    public Double getAccount_balance() {
        return account_balance;
    }

    public void setAccount_balance(Double account_balance) {
        this.account_balance = account_balance;
    }
}

