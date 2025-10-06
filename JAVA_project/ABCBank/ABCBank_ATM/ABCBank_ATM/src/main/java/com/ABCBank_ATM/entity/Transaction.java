package com.ABCBank_ATM.entity;

import jakarta.persistence.*;

@Entity
public class Transaction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)  // Auto-generate the ID (Auto-increment)
    private Long transactionId;  // Primary Key
    private Long accountNumber;
    private Double amount;
    private String status; // "Success" or "Insufficient Funds"
    private String transactionType; // "Withdraw" or others

    // Getters and setters

    // Getters and setters

    public Long getTransactionId() {
        return transactionId;
    }

    public void setTransactionId(Long transactionId) {
        this.transactionId = transactionId;
    }

    public Long getUserId() {
        return accountNumber;
    }

    public void setUserId(Long userId) {
        this.accountNumber = userId;
    }

    public Double getAmount() {
        return amount;
    }

    public void setAmount(Double amount) {
        this.amount = amount;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void setTransactionType(String withdraw) {
    }
}
