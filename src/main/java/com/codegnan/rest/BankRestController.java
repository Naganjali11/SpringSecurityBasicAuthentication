package com.codegnan.rest;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class BankRestController {
	@GetMapping("/balance")
public String balance() {
	return "your account balance is 6700.90 INR";
	}
	@GetMapping("/transfer")
public String balanceTransfer() {
	return "your amount transfer sucessful";
}
	@GetMapping("/login-check")
public String login() {
	return "your Login Success";
	}
	@GetMapping("/contact")
public String contactInfo() {
	return "Contact us:: abc@bank.com";
	}
}
