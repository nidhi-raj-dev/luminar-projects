package com.flower.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.flower.entity.Customer;
import com.flower.entity.Flower;
import com.flower.entity.SalesMainDetails;
import com.flower.entity.SalesSubItemDetails;
import com.flower.service.CustomerService;
import com.flower.service.FlowerService;
import com.flower.service.SaleBillService;

@Controller 
public class SaleBillController {
	
	@Autowired
	private CustomerService customerService;
	
	@Autowired 
	private FlowerService flowerService;
	
	
	@Autowired
	private SaleBillService saleBillService;
	
	//to add a new bill
	@GetMapping("/bills")
	public String fetchBillDetails(Model model) {
		
		List<Customer> customerList = customerService.getCustomerDetails();
		List<Flower> flowerList = flowerService.getFlowerDetails();
		
		model.addAttribute("customers",customerList);
		model.addAttribute("flowers",flowerList);
		
		return "add-bill";
	}
	
	//to save bill details in proper tables and also reduce stock qty
	@PostMapping("/saveBill")
	public String inputBillDetails(@RequestParam Integer customerId , 
			@RequestParam List<Integer> flowerId , @RequestParam List<Float> qty) {
		
		Integer saleId = saleBillService.saveBillDetails(customerId,flowerId,qty);
		
		return "redirect:/bill-details/"+saleId;	
	}
	
	//to display new bill
	@GetMapping("/bill-details/{saleId}")
	public String showBillDetails(@PathVariable Integer saleId,Model model) {
		
		SalesMainDetails salesMain = saleBillService.getMainDetailsById(saleId);		List<SalesSubItemDetails> salesItem = saleBillService.getItemDetailsBySaleId(saleId);
		
		model.addAttribute("items",salesItem);
		model.addAttribute("main",salesMain);
		
		Map<Integer,String> customerNameMap = customerService.getCustomerNameMap();
		Map<Integer,String> flowerNameMap = flowerService.getFlowerMapName();
		Map<Integer,Float> saleMap = saleBillService.getSaleMap();
		
		model.addAttribute("flowerMap",flowerNameMap);
		model.addAttribute("customerMap",customerNameMap);
		model.addAttribute("saleMap",saleMap);
		
		return "view-bill";
	}
	
	
	@GetMapping("/billHistory")
	public String fetchBillHistory(Model model) {
		List<SalesMainDetails> billList = saleBillService.getBillDetails();
		Map<Integer,String> customerMap = customerService.getCustomerNameMap();
		
		model.addAttribute("custMap",customerMap);
		model.addAttribute("bills",billList);
		return "bill-List-History";
	}
	
	
}