package com.example.demo15.formatter;

import com.example.demo15.model.Transaction;
import com.example.demo15.service.ITransactionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.format.Formatter;
import org.springframework.stereotype.Component;

import java.text.ParseException;
import java.util.Locale;
import java.util.Optional;


@Component
public class TransactionFormatter implements Formatter<Transaction> {

    private final ITransactionService transactionService;

    @Autowired
    public TransactionFormatter(ITransactionService transactionService) {
        this.transactionService = transactionService;

    }

    @Override
    public Transaction parse(String text, Locale locale) {
    Optional<Transaction> transactionOptional = transactionService.findById(Long.parseLong(text));
        return transactionOptional.orElse(null);

    }

    @Override
    public String print(Transaction object, Locale locale) {
        return "[" + object.getId() + ", " +object.getName() + "]";
    }
}
