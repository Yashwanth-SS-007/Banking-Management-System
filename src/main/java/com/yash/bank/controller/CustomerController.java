package com.yash.bank.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;

import com.yash.bank.model.Customer;
import com.yash.bank.service.CustomerService;

import jakarta.servlet.http.HttpSession;

@Controller
public class CustomerController {

	@Autowired
	private CustomerService customerService;
	
//	Register customer
	@PostMapping("/registerUser")
	public String registerCustomer(Customer customer, Model model) {
		 	System.out.println("========== REGISTER ==========");
		    System.out.println("Full Name = " + customer.getFullName());
		    System.out.println("Email = " + customer.getEmail());
		    System.out.println("Password = " + customer.getPassword());
		
		
		try {
			customerService.registerCustomer(customer);
			model.addAttribute("Success", "Registration Successful. Please Login");
			return "login";
		} catch (Exception e) {
			model.addAttribute("error", e.getMessage());
			return "register";
		}
	}
	
//	Login customer
	@PostMapping("/loginUser")
	public String loginCustomer(Customer customer, Model model, HttpSession session) {
		
		System.out.println("LOGIN HIT");
		System.out.println(customer.getEmail());
		System.out.println(customer.getPassword());
		
		Customer loggedInCustomer = customerService.loginCustomer(customer.getEmail(), customer.getPassword());
		
		if (loggedInCustomer != null) {
			session.setAttribute("loggedInCustomer", loggedInCustomer);
			
			return "redirect:/dashboard";
		}
		model.addAttribute("error", "Invalid Email or Password");
		return "login";
	}
	
//	Manage profile (update)
	@PostMapping("/updateProfile")
	public String updateProfile(Customer customer, HttpSession session, Model model) {
		
		Customer updateCustomer = customerService.updateCustomer(customer);
		
		session.setAttribute("LoggedInCustomer", updateCustomer);
		
		model.addAttribute("success", "Profile Updated Sucessfully");
		
		return "manageprofile";
	}
	
//	Logout customer
	@PostMapping("/logout") 
	public String logout(HttpSession session) {
		session.invalidate();
		return "redirect:/login";
	}
}
