package com.flower.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.flower.entity.FlowerStockHistory;
import com.flower.repository.FlowerStockHistoryRepo;

@Service
public class StockHistoryServiceImpl implements StockHistoryService{
	
	@Autowired
	FlowerStockHistoryRepo stockHistoryRepo;

	@Override
	public List<FlowerStockHistory> getStockHistoryDetails() {
		List<FlowerStockHistory> stockHistoryList = stockHistoryRepo.findAll();
		return stockHistoryList;
	}
	
	

}
