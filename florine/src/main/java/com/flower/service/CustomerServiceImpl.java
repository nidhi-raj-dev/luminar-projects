package com.flower.service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.flower.entity.Customer;
import com.flower.repository.CustomerRepo;

@Service
public class CustomerServiceImpl implements CustomerService{
	
	@Autowired
	private CustomerRepo customerRepo;

	// to get customer table
	@Override
	public List<Customer> getCustomerDetails() {
		List<Customer> customerList = customerRepo.findAll();
		return customerList;
	}

	//to save new customer to table
	@Override
	public void saveCustomerDetails(Customer customer) {
		if(customer.getCustomerId()==null) {
			customerRepo.save(customer);
		}else {
			Customer newCustomer = customerRepo.findById(customer.getCustomerId()).orElseThrow();
			newCustomer.setCustomerName(customer.getCustomerName());
			newCustomer.setCustomerAddress(customer.getCustomerAddress());
			newCustomer.setCustomerMobile(customer.getCustomerMobile());
			customerRepo.save(newCustomer);
		}
		
	}

	//to fetch customer by Id 
	@Override
	public Customer getCustomerById(Integer customerId) {
		Customer customer= customerRepo.findById(customerId).orElseThrow();
		return customer;
	}

	//to delete customer by id
	@Override
	public void deleteCustomerById(Integer customerId) {
		customerRepo.deleteById(customerId);
	}

	//to get customer name from customer id
	@Override
	public Map<Integer, String> getCustomerNameMap() {
		
		Map<Integer, String> customerNameMap = new HashMap<>();
		
		for(Customer customer : customerRepo.findAll())
			customerNameMap.put(customer.getCustomerId(), customer.getCustomerName());
		
		return customerNameMap;
	}

}
