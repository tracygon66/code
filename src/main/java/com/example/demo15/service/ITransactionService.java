package com.example.demo15.service;

import java.util.Optional;

public interface ITransactionService<T> {

    Iterable<T> findAll();

    void save(T t);

    Optional<T> findById(Long id);

    void remove(Long id);
}

