package com.ABCBank_ATM.Repo;


import com.ABCBank_ATM.entity.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {
}
