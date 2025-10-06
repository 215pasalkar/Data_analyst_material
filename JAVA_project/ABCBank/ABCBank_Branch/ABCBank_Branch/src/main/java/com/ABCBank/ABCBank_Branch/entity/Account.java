package com.ABCBank.ABCBank_Branch.entity;

import jakarta.persistence.*;

@Entity
@Table
public class Account {
    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private Long account_number;
    @Column(name = "AccountName")
    private String account_holder_name;
    @Column
    private Double account_balance;


//Default constructor
    public Account() {
    }
//Constructor with parameters
    public Account(String account_holder_name, Double account_balance) {

        this.account_holder_name = account_holder_name;
        this.account_balance = account_balance;
    }
//Getter and Setter methods
    //Get Account
    public Long getAccount_number() {
        return account_number;
    }
    //Set Account
    public void setAccount_number(Long account_number) {
        this.account_number = account_number;
    }
    //Get account Holder Name
    public String getAccount_holder_name() {
        return account_holder_name;
    }
    //Set account Holder Name
    public void setAccount_holder_name(String account_holder_name) {
        this.account_holder_name = account_holder_name;
    }
    //Get Account Balance
    public Double getAccount_balance() {
        return account_balance;
    }
    //Set Account Balance
    public void setAccount_balance(Double account_balance) {
        this.account_balance = account_balance;
    }
//To_string methods
    @Override
    public String toString() {
        return "Account{" +
                "account_number=" + account_number +
                ", account_holder_name='" + account_holder_name + '\'' +
                ", account_balance=" + account_balance +
                '}';
    }

}
