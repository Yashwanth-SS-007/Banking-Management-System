package com.yash.bank.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;


@Controller
public class HomeController {

    // Home page
    @GetMapping("/")
    public String homePage() {
        return "index";
    }

    // Index page
    @GetMapping("/index")
    public String indexPage() {
        return "index";
    }

    // Login page
    @GetMapping("/login")
    public String loginPage() {
        return "login";
    }

    // Register page
    @GetMapping("/register")
    public String registerPage() {
        return "register";
    }

    // DashBoard
    @GetMapping("/dashboard")
    public String dashboardPage() {
        return "dashboard";
    }
    
    // Deposit page
    @GetMapping("/deposit")
    public String depositMoney() {
    	return "deposit";
    }
    
    // Withdraw
    @GetMapping("/withdraw")
    public String withdrawMoney() {
    	return "withdraw";
    }
    
   // Transfer page
    @GetMapping("/transfer")
    public String transferMoney() {
    	return "transfer";
    }
    
   // Transaction
    @GetMapping("/transaction")
    public String transaction() {
    	return "transaction";
    }
    
   // Manage profile
    @GetMapping("/manageprofile")
    public String manageProfile() {
    	return "manageprofile";
    }
    
    @GetMapping("/logout")
    public String logout() {
    	return "login";
    }
}