package com.flower.service;

import java.util.List;
import java.util.Map;

import com.flower.entity.SalesMainDetails;
import com.flower.entity.SalesSubItemDetails;

public interface SaleBillService {

	Integer saveBillDetails(Integer customerId, List<Integer> flowerId, List<Float> qty);

	SalesMainDetails getMainDetailsById(Integer saleId);

	List<SalesSubItemDetails> getItemDetailsBySaleId(Integer saleId);

	Map<Integer, Float> getSaleMap();

	List<SalesMainDetails> getBillDetails();

}
