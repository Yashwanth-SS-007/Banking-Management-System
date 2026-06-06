package com.yash.bank.model;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "transaction")

public class Transaction {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	
	private Long transactionId;
	
	@Column(nullable = false)
	private String transactionType;
	
	@Column(nullable = false)
	private Double amount;
	
	@Column(nullable = false)
	private LocalDateTime transactionDate;
	
	private String senderAccountNumber;
	private String receiverAccountNumber;
	private String remarks;
	
//	Many transactions belong to one account
	@ManyToOne
	@JoinColumn(name = "accountId")
	private Account account;
	
//	Constructors
	public Transaction() {
		this.transactionDate = LocalDateTime.now();
	}
	
	public Transaction(String transactionType, Double amount,
			String senderAccountNumber,
			String receiverAccountNumber,
			String remarks,
			Account account) {
		
		this.transactionType = transactionType;
		this.amount = amount;
		this.senderAccountNumber = senderAccountNumber;
		this.receiverAccountNumber = receiverAccountNumber;
		this.remarks = remarks;
		this.account = account;
		this.transactionDate = LocalDateTime.now();
	}
	
	public Long getTransactionId() {
		return transactionId;
	}
	public void setTransactionId(Long transactionId) {
		this.transactionId = transactionId;
	}
	public String transactionType() {
		return transactionType;
	}
	public void setTransactionType(String transactionType) {
		this.transactionType = transactionType;
	}
	public Double getAmount() {
		return amount;
	}
	public void setAmount(Double amount) {
		this.amount = amount;
	}
	public LocalDateTime getTransactionDate() {
		return transactionDate;
	}
	public void setTransactionDate(LocalDateTime transactionDate) {
		this.transactionDate = transactionDate;
	}
	public String getSenderAccountNumber() {
		return senderAccountNumber;
	}
	public void setSenderAccountNumber(String senderAccountNumber) {
		this.senderAccountNumber = senderAccountNumber;
	}
	
	public String receiverAccountNumber() {
		return receiverAccountNumber;
	}
	public void setReceiverAccountNumber(String receiverAccountNumber) {
		this.receiverAccountNumber = receiverAccountNumber;
	}
	public String getRemarks() {
		return remarks;
	}
	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}
	public Account getAccount() {
		return account;
	}
	public void setAccount(Account account) {
		this.account = account;
	}
}
