package com.example.demo15.service;

import com.example.demo15.model.Customer;

import java.util.List;
import java.util.Optional;

public interface ICustomerService {
    List<Customer> findAll() throws Exception;
    Customer findOne(Long id) throws Exception;

    void save(Customer customer);

    Optional<Customer> findById(int id);

    void remove(int id);
}
