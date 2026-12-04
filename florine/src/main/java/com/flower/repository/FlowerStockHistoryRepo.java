package com.flower.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.flower.entity.FlowerStockHistory;

public interface FlowerStockHistoryRepo extends JpaRepository<FlowerStockHistory,Integer>{
	
	
}
