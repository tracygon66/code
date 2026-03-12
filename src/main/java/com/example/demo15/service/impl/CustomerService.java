package com.example.demo15.service.impl;

import com.example.demo15.model.Customer;
import com.example.demo15.repository.ICustomerRepository;
import com.example.demo15.service.ICustomerService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CustomerService implements ICustomerService {
    private ICustomerRepository customerRepository;

    public CustomerService(ICustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    @Override
    public List<Customer> findAll() throws Exception {
        throw new Exception("a dummy exception");
    }

    @Override
    public Customer findOne(Long id) throws Exception {
        Customer customer = new Customer();
        if (customer.getName() == null) {
            throw new Exception("customer not found!");
        }
        return customer;
    }

    @Override
    public void save(Customer customer) {
        // Luu vao csdl
        customerRepository.save(customer);
    }

    @Override
    public Optional<Customer> findById(int id) {
        return customerRepository.findById((long) id);
    }

    @Override
    public void remove(int id) {
        customerRepository.deleteById((long) id);
    }
}