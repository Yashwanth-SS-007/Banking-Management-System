package com.yash.bank.service;

import java.util.List;

import com.yash.bank.model.Account;

import com.yash.bank.model.Transaction;

public interface TransactionService {

    // Save transaction
    Transaction saveTransaction(Transaction transaction);

    // Get all transactions for account
    List<Transaction> getTransactionsByAccount(Account account);

    // Latest first
    List<Transaction> getTransactionsByAccountSorted(Account account);

    // By type
    List<Transaction> getTransactionsByType(String transactionType);

    // Sender history
    List<Transaction> getTransactionsBySender(String senderAccountNumber);

    // Receiver history
    List<Transaction> getTransactionsByReceiver(String receiverAccountNumber);
}