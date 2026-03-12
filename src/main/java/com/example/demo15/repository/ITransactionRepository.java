package com.example.demo15.repository;

import com.example.demo15.model.Customer;
import com.example.demo15.model.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ITransactionRepository extends JpaRepository<Transaction, Long> {
    // Spring tự sinh câu SQL: SELECT * FROM transaction WHERE customer_id = ?
    Iterable<Transaction> findAllByCustomer(Customer customer);
}
