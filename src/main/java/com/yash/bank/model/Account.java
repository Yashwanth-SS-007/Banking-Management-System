package com.yash.bank.model;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.*;



@Entity
@Table(name = "accounttable")

public class Account {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	
	private Long accountId;
	
	@Column(unique = true, nullable = false)
	private String accountNumber;
	
	@Column(nullable = false)
	private String accountType;
	
	@Column(nullable = false)
	private double balance;
	
	@Column(nullable = false)
	private String branchName;
	
	@Column(nullable = false)
	private String ifscCode;
	
//	Many account can belong to one customer
	@ManyToOne
	@JoinColumn(name = "customerId")
	private Customer customer;
	
//	One account can have many transaction
	@OneToMany(mappedBy = "account", cascade = CascadeType.ALL)
	private List<Transaction> transaction = new ArrayList<>();
	
//	Constructors
	public Account() {
	}
	
	public Account(String accountNumber, String accountType, Double balance,
			String branchName, String ifscCode, Customer customer) {
		
		this.accountNumber = accountNumber;
		this.accountType = accountType;
		this.balance = balance;
		this.branchName = branchName;
		this.ifscCode = ifscCode;
		this.customer = customer;
	}
	
	public Long getAccountId() {
		return accountId;
	}
	public void setAccountId(Long accountId) {
		this.accountId = accountId;
	}
	public String getAccountNumber() {
		return accountNumber;
	}
	public void setAccountNumber(String accountNumber) {
		this.accountNumber = accountNumber;
	}
	public String getAccountType() {
		return accountType;
	}
	public void setAccountType(String accountType) {
		this.accountType = accountType;
	}
	public Double getBalance() {
		return balance;
	}
	public void setBalance(Double balance) {
		this.balance = balance;
	}
	public String getBranchName() {
		return branchName;
	}
	public void setBranchName(String branchName) {
		this.branchName = branchName;
	}
	public String getIfscCode() {
		return ifscCode;
	}
	public void setIfscCode(String ifscCode) {
		this.ifscCode = ifscCode;
	}
	public List<Transaction> getTransaction() {
		return transaction;
	}
	public void setTransaction(List<Transaction> transaction) {
		this.transaction = transaction;
	}
	
	public String getCustomer() {
		return "customer";
	}
	
	public void setCoustomer(Customer customer) {
		this.customer = customer;
	}
}
