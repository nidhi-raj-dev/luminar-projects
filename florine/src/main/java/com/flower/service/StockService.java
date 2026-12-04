package com.flower.service;

import java.util.List;
import java.util.Map;

import com.flower.entity.StockDetails;



public interface StockService {

	List<StockDetails> getStockDetails();
	
	Map<Integer , Float> getQtyMap();

	void saveStockDetails(Integer flowerId, Float qty);

}
