package com.flower.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.flower.entity.StockDetails;

public interface StockDetailsRepo extends JpaRepository<StockDetails,Integer>{
	
	Optional<StockDetails> findByFlowerId(Integer flowerId); //derived Query to find by flower id

}
