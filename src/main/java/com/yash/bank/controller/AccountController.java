package com.yash.bank.controller;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.yash.bank.model.Account;
import com.yash.bank.model.Customer;
import com.yash.bank.service.AccountService;

import jakarta.servlet.http.HttpSession;

@Controller
public class AccountController {
	
	@Autowired 
	private AccountService accountService;
	
//	Create account
	
	@PostMapping("/createAccount")
	public String createAccount(Account account,
			HttpSession session,
			Model model) {
		
		try {
			Customer customer = (Customer) session.getAttribute("loggedInCustomer");
			
			if (customer == null) {
				return "redirect:/login";
			}
			
			account.setCoustomer(customer);
			accountService.createAccount(account);
			
			model.addAttribute("Success", "Account Created Successfully");
			
			return "dashboard";
		} catch (Exception e) {
			model.addAttribute("error", e.getMessage());
			
			return "dashboard";
		}
	}
	
//	Deposit money
	
	@PostMapping("/deposit")
	public String depositMoney(
			@RequestParam String accountNumber, 
			@RequestParam Double amount,
			Model model) {
		
		try {
			Account account = 
					accountService.depositMoney(
							accountNumber, 
							amount);
			
			model.addAttribute("account", account);
			model.addAttribute("success", "Amount Deposited Successfully");
			
		} catch (Exception e) {
			
			model.addAttribute("error", e.getMessage());
		}
		
		return "deposit";
	}
	
//	Withdraw money
	
	@PostMapping("/withdraw")
	
	public String withdrawMoney(
			@RequestParam String accountNumber,
			@RequestParam Double amount,
			Model model) {
		
		try {
			Account account = 
					accountService.withdrawMoney(
							accountNumber, 
							amount);
			model.addAttribute("account", account);
			model.addAttribute("success",
					"Withdrwal Successfully");
			
		} catch (Exception e) {
			
			model.addAttribute("error", e.getMessage());
		}
		
		return "withdraw";
	}

//	Transfer money
	
	@PostMapping("/transfer")
	public String transferMoney(
			@RequestParam String senderAccountNumber,
			@RequestParam String receiverAccountNumber,
			@RequestParam Double amount,
			Model model) {
		
		try {
			accountService.transferMoney(
					senderAccountNumber, 
					receiverAccountNumber, 
					amount);
			
			model.addAttribute("success", 
					"Transfer Successfully");
			
		} catch (Exception e) {
			
			model.addAttribute("error", e.getMessage());
		}
		
		return "transfer";
	}
	
//	Check balance
	
	@PostMapping("/checkBalance")
	public String checkBalance(
			@RequestParam String accountNumber,
			Model model) {
		
		try {
			
			Double balance = 
					accountService.checkBalance(accountNumber);
			
			model.addAttribute("balance", balance);
			
		} catch (Exception e) {
			
			model.addAttribute("error", e.getMessage());
		}
		
		return "dashboard";
	}
	
//	Search account 
	
	@PostMapping("/searchAccount")
	public String searchAccount(
			@RequestParam String accountNumber,
			Model model) {
		
		Optional<Account> account = 
				accountService.getAccountByAccountNumber(accountNumber);
		
		if (account.isPresent()) {
			
			model.addAttribute("account", account.get());
			
		} else {
			
			model.addAttribute(
					"error",
					"Account Not Found");
		}
		
		return "dashboard";
	}
	
}
