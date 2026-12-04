package com.flower.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.flower.entity.Customer;
import com.flower.service.CustomerService;

@Controller
public class CustomerController {

	@Autowired
	private CustomerService customerService;

	// to get all customer details
	@GetMapping("/customers")
	public String fetchCustomerDetails(Model model) {
		List<Customer> customerList = customerService.getCustomerDetails();
		model.addAttribute("customers", customerList);
		return "customers";
	}

	// to add new Customer
	@GetMapping("/addCustomer")
	public String inputCustomer(Model model) {
		model.addAttribute("customer", new Customer());
		return "add-Customer";
	}

	// to save Customer to table
	@PostMapping("/saveCustomer")
	public String saveCustomer(@ModelAttribute Customer customer) {
		customerService.saveCustomerDetails(customer);
		return "redirect:/customers";
	}

	// to update existing customer
	@GetMapping("/editCustomer/{customerId}")
	public String editCustomerDetails(@PathVariable Integer customerId,Model model) {
		Customer customer = customerService.getCustomerById(customerId);
		model.addAttribute("customer",customer);
		return "add-Customer";
	}
		
	// to update existing customer 
	@GetMapping("/deleteCustomer/{customerId}")
	public String deleteCustomerDetails(@PathVariable Integer customerId) {
		customerService.deleteCustomerById(customerId);
		return "redirect:/customers";
	}
}
