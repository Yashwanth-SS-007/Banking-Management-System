package com.yash.bank.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.yash.bank.model.Account;

import com.yash.bank.model.Transaction;

@Repository
public interface TransactionRepository extends JpaRepository<Transaction, Long> {
	
//	Get all transaction for a specific account
	List<Transaction> findByAccount(Account account);
	
//	Get transaction ordered by latest first
	List<Transaction> findByAccountOrderByTransactionDateDesc(Account account);
	
//	Find transaction by transactionType
	List<Transaction> findByTransactionType(String transactionType);

//	Find by sender account number
	List<Transaction> findBySenderAccountNumber(String senderAccountNumber);
	
//	Find by receiver account number
	List<Transaction> findByReceiverAccountNumber(String receiverAccountNumber);
}
