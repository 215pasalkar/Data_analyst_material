package com.ABCBank_ATM.Repo;

import org.springframework.data.jpa.repository.JpaRepository;

public interface AccountRepository extends JpaRepository<com.ABCBank_ATM.entity.Account, Long> {

    com.ABCBank_ATM.entity.Account findByAccountNumber(Long accountNumber);
}
