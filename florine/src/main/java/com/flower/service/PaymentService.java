package com.flower.service;

import java.util.List;

import com.flower.entity.Payment;

public interface PaymentService {

	void savePaymentDetails(Payment payment);

	List<Payment> getPaymentDetails();

}
