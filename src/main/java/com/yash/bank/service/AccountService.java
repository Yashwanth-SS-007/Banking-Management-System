package com.yash.bank.service;

import java.util.Optional;


import com.yash.bank.model.Account;
import com.yash.bank.model.Customer;


public interface AccountService {
	
//	Create bank account for customers
	Account createAccount(Account account);
	
//	Find by account number
	Optional<Account> getAccountByAccountNumber(String accountNumber);
	
//	Find by customer
	Optional<Account> getAccountByCustomer(Customer customer);
	
//	Deposit money
	Account depositMoney(String accountNumber, Double amount);
	
//	Withdraw money
	Account withdrawMoney(String accountNumber, Double amount);
	
//	Transfer money
	boolean transferMoney(String senderAccountNumber, String receiverAccountNumber, Double amount);
	
//	Check balance
	Double checkBalance(String accountNumber);
}
