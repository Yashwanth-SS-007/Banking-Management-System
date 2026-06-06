package com.yash.bank.service;

import java.util.Optional;

import com.yash.bank.model.Customer;


public interface CustomerService {
	
//	Register new customer
	Customer registerCustomer(Customer customer);
	
//	Login validation
	Customer loginCustomer(String email, String password);
	
//	Find by email
	Optional<Customer> getCustomerByEmail(String email);
	
//	Check email exists
	boolean existsByEmail(String email);
	
//	Get customer by ID
	Customer getCustomerById(Long customerId);
	
//	Update customer details
	Customer updateCustomer(Customer customer);
}
