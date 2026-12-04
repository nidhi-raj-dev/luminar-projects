package com.flower.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.flower.entity.Payment;

public interface PaymentRepo extends JpaRepository<Payment,Integer>{

}
