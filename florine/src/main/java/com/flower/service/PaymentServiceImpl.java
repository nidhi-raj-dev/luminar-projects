package com.flower.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.flower.entity.Payment;
import com.flower.repository.PaymentRepo;

@Service
public class PaymentServiceImpl implements PaymentService{
	
	@Autowired
	private PaymentRepo payRepo;

	@Override
	public void savePaymentDetails(Payment payment) {
		payment.setPaymentDate(LocalDate.now());
		payRepo.save(payment);
		
	}

	@Override
	public List<Payment> getPaymentDetails() {
		List<Payment> payList=payRepo.findAll();
		return payList;
	}

}
