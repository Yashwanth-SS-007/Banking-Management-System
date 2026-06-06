package com.yash.bank.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.yash.bank.model.Account;
import com.yash.bank.service.AccountService;
import com.yash.bank.service.TransactionService;

import com.yash.bank.model.Transaction;

@Controller
public class TransactionController {
	
	@Autowired
	private TransactionService transactionService;
	
	@Autowired
	private AccountService accountService;
	
//	View all transaction
	@GetMapping("/viewTransactions")
	public String viewTransaction(@RequestParam String accountNumber, Model model) {
		
		Account account = accountService.getAccountByAccountNumber(accountNumber).orElse(null);
		
		if (account == null) {
			model.addAttribute("error", "Account Not Found");
			
			return "transaction";
		}
		
		List<Transaction> transaction = transactionService.getTransactionsByAccount(account);
		
		model.addAttribute("transactions", transaction);
		
		return "transaction";
	}
	
//	Latest transactions
	@GetMapping("/latestTransaction")
	public String latestTransactions(@RequestParam String accountNumber, Model model) {
		
		Account account = accountService.getAccountByAccountNumber(accountNumber).orElse(null);
		
		if (account == null) {
			
			model.addAttribute("Error", "Account Not Found");
			
			return "transaction";
		}
		
		List<Transaction> transactions = transactionService.getTransactionsByAccountSorted(account);
		
		model.addAttribute("transactions", transactions);
		
		return "transaction";
	}
	
//	Deposit history
	@GetMapping("/depositHistory") 
	public String depositHistory(Model model) {
		
		List<Transaction> transactions = transactionService.getTransactionsByType("DEPOSIT");
		
		model.addAttribute("transactions", transactions);
		
		return "transaction";
	}
	
//	Withdraw history
	@GetMapping("/withdrawHistory")
	public String withdrawHistory(Model model) {
		
		List<Transaction> transactions = transactionService.getTransactionsByType("WITHDRAW");
		
		model.addAttribute("transactions", transactions);
		
		return "transaction";
	}
	
//	Transfer history
	@GetMapping("/transferHistory") 
	public String transferHistory(Model model) {
		
		List<Transaction> transactions = transactionService.getTransactionsByType("TRANSFER");
		
		model.addAttribute("transactions", transactions);
		
		return "transaction";
	}
	
//	Sender transaction
	@GetMapping("/senderTransactions")
	public String senderTransactions(@RequestParam String senderAccountNumber, Model model) {
		
		List<Transaction> transactions = transactionService.getTransactionsBySender(senderAccountNumber);
		
		model.addAttribute("transactions", transactions);
		
		return "transaction";
	}
	
//	Receiver transactions
	@GetMapping("/receiverTransactions")
	public String receiverTransactions(@RequestParam String receiverAccountNumber, Model model) {
		
		List<Transaction> trnsactions = transactionService.getTransactionsByReceiver(receiverAccountNumber);
		
		model.addAttribute("transactions", trnsactions);
		
		return "transaction";
	}
}
