package com.flower.service;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.flower.entity.FlowerStockHistory;
import com.flower.entity.StockDetails;
import com.flower.repository.FlowerStockHistoryRepo;
import com.flower.repository.StockDetailsRepo;

@Service
public class StockServiceImpl implements StockService {

	@Autowired
	private StockDetailsRepo stockDetailsRepo;
	
	@Autowired
	private FlowerStockHistoryRepo flowerStockHistoryRepo;

	//to get stock details
	@Override
	public List<StockDetails> getStockDetails() {
		List<StockDetails> stockList = stockDetailsRepo.findAll();
		return stockList;
	}

	//to get Qty from flower id
	@Override
	public Map<Integer, Float> getQtyMap() {
		
		Map<Integer, Float> qtyMap = new HashMap<>();
		
		for (StockDetails stock : stockDetailsRepo.findAll())
			qtyMap.put(stock.getFlowerId(), stock.getFlowerQty());
		
		return qtyMap;
	}
	
	

	// to save new stock in stock details and stock history
	@Override
	@Transactional                //two actions at once
	public void saveStockDetails(Integer flowerId, Float qty) {
		
		if(qty==null || qty<=0 ) {
			throw new IllegalArgumentException("Quantity must be greater than zero");
		}
			
		//add new stock to old stock in stock Details
		StockDetails stock = stockDetailsRepo.findByFlowerId(flowerId).orElseThrow();
		stock.setFlowerQty(stock.getFlowerQty()+qty);
		stockDetailsRepo.save(stock);
		
		//add record in flowerStockHistory table
		FlowerStockHistory stockHistory = new FlowerStockHistory();
		stockHistory.setFlowerId(flowerId);
		stockHistory.setStockDate(LocalDate.now());
		stockHistory.setStockPerDate(qty);
		
		flowerStockHistoryRepo.save(stockHistory);
		
	}

}
