package com.singhfyu.banking.repository;

import com.singhfyu.banking.entity.Transaction;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TransactionRepository extends JpaRepository<Transaction, Long> {
    //public List<Transaction> findByAccount_Id(Long accountId);
    public Page<Transaction> findByAccount_id(long accountId, Pageable pageable);
}
