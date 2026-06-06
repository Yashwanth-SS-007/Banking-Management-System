package com.yash.bank.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.yash.bank.model.Account;
import com.yash.bank.model.Customer;

@Repository
public interface AccountRepository extends JpaRepository<Account, Long> {
	
//	Find account using account number
	Optional<Account> findByAccountNumber(String accountNumber);
	
//	Check if account number already exists
	boolean existsByAccountNumber(String accountNumber);
	
//	Find account by customer (one Customer --> One Account)
	Optional<Account> findByCustomer(Customer customer);
	
//	Find by IFSC code
	Optional<Account> findByIfscCode(String ifscCode);
}
