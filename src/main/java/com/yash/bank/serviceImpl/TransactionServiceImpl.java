package com.yash.bank.serviceImpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.yash.bank.model.Account;
import com.yash.bank.model.Transaction;
import com.yash.bank.repository.TransactionRepository;
import com.yash.bank.service.TransactionService;

@Service
public class TransactionServiceImpl implements TransactionService {
	
	@Autowired
	private TransactionRepository transactionRepository;
		
//	Save transaction
	@Override
	public Transaction saveTransaction(Transaction transaction) {
		return transactionRepository.save(transaction);
	}
	
//	All Transaction by account
	@Override
	public List<Transaction> getTransactionsByAccount(Account account) {
		return transactionRepository.findByAccount(account);
	}
	
//	Sorted latest first
	@Override
	public List<Transaction> getTransactionsByAccountSorted(Account account) {
		return transactionRepository.findByAccountOrderByTransactionDateDesc(account);
	}
	
//	By type
	@Override
	public List<Transaction> getTransactionsByType(String transactionType) {
		return transactionRepository.findByTransactionType(transactionType);
	}
	
//	Sender history
	@Override
	public List<Transaction> getTransactionsBySender(String senderAccountNumber) {
		return transactionRepository.findBySenderAccountNumber(senderAccountNumber);
	}
	
//	Receiver history
	@Override
	public List<Transaction> getTransactionsByReceiver(String ReceiverAccountNumber) {
		return transactionRepository.findByReceiverAccountNumber(ReceiverAccountNumber);
	}
}
