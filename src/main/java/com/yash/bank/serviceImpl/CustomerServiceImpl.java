package com.yash.bank.serviceImpl;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.yash.bank.model.Customer;
import com.yash.bank.repository.CustomerRepository;
import com.yash.bank.service.CustomerService;

@Service
public class CustomerServiceImpl implements CustomerService {
	
	@Autowired
	private CustomerRepository customerRepository;
	
//	Register customer
	@Override
	public Customer registerCustomer(Customer customer) {
		
		if (customerRepository.existsByEmail(customer.getEmail())) {
			throw new RuntimeException("Email already registered!");
		}
		
		return customerRepository.save(customer);
	}
	
//	Login customer
	@Override
	public Customer loginCustomer(String email, String password) {
		
		Optional<Customer> optionalCustomer = customerRepository.findByEmail(email);
		
		if (optionalCustomer.isPresent()) {
			Customer customer = optionalCustomer.get();
			
			if (customer.getPassword().equals(password)) {
				return customer;
			}
		}
		
		return null;
	}
	
//	Get by email
	@Override
	public Optional<Customer> getCustomerByEmail(String email) {
		return customerRepository.findByEmail(email);
	}
	
//	Check email exists
	@Override
	public boolean existsByEmail(String email) {
		return customerRepository.existsByEmail(email);
	}
	
//	Get by ID
	@Override
	public Customer getCustomerById(Long customerId) {
		return customerRepository.findById(customerId).orElse(null);
	}
	
//	Update customer
	@Override
	public Customer updateCustomer(Customer customer) {
		
		Customer existing = customerRepository.findById(customer.getCustomerId()).orElseThrow();
		
		existing.setFullName(customer.getFullName());
		existing.setEmail(customer.getEmail());
		existing.setPassword(customer.getPassword());
		
		return customerRepository.save(existing);
	}

}
