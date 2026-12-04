package com.flower.service;

import java.util.List;
import java.util.Map;

import com.flower.entity.Customer;

public interface CustomerService {

	List<Customer> getCustomerDetails();

	void saveCustomerDetails(Customer customer);

	Customer getCustomerById(Integer customerId);

	void deleteCustomerById(Integer customerId);

	Map<Integer, String> getCustomerNameMap();

}
