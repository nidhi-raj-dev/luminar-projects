package com.flower.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import com.flower.entity.Payment;
import com.flower.service.PaymentService;

@Controller
public class PaymentController {
	
	@Autowired
	private PaymentService payService;
	
	@GetMapping("/payments")
	public String fetchPaymentDetails(Model model) {
		List<Payment> payList=payService.getPaymentDetails();
		model.addAttribute("payments",payList);
		return "payment-history";
	}
	
	@PostMapping("/savePayment")
	public String inputPayment( Payment payment) {
		payService.savePaymentDetails(payment);
		return "redirect:/payments";	
	}

}
