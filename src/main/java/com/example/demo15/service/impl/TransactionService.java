package com.example.demo15.service.impl;

import com.example.demo15.repository.ITransactionRepository;
import com.example.demo15.service.ITransactionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class TransactionService implements ITransactionService {

    @Autowired
    private ITransactionRepository iTransactionRepository;

    @Override
    public Iterable findAll() {
        return null;
    }

    @Override
    public void save(Object o) {

    }

    @Override
    public Optional findById(Long id) {
        return Optional.empty();
    }

    @Override
    public void remove(Long id) {

    }
}
