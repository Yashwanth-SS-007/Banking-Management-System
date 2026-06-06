package com.yash.bank.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.yash.bank.model.Customer;

@Repository
public interface CustomerRepository extends JpaRepository<Customer, Long> {
	
//	Find customer by email (used for login)
	Optional<Customer> findByEmail(String email);
	
//	Check if email already exists (used during registration)
	boolean existsByEmail(String email);
	
}
