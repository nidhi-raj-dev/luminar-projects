package com.flower.service;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.flower.entity.FlowerRateHistory;
import com.flower.entity.SalesMainDetails;
import com.flower.entity.SalesSubItemDetails;
import com.flower.entity.StockDetails;
import com.flower.repository.FlowerRateHistoryRepo;
import com.flower.repository.SalesMainDetailsRepo;
import com.flower.repository.SalesSubItemDetailsRepo;
import com.flower.repository.StockDetailsRepo;

@Service
public class SaleBillServiceImpl implements SaleBillService {

	@Autowired
	private SalesMainDetailsRepo salesMainRepo;

	@Autowired
	private SalesSubItemDetailsRepo salesItemRepo;

	@Autowired
	private FlowerRateHistoryRepo RateHistoryRepo;

	@Autowired
	private StockDetailsRepo stockRepo;

	@Override
	@Transactional
	public Integer saveBillDetails(Integer customerId, List<Integer> flowerId, List<Float> qty) {

		float total = 0;

		// calc total
		for (int i = 0; i < flowerId.size(); i++) { //loop 1 
			
			
			StockDetails stock = stockRepo.findByFlowerId(flowerId.get(i)).orElseThrow();
			
			//check if there is enough stock
			if ( qty.get(i) > stock.getFlowerQty()) {
				throw new IllegalArgumentException("NOT ENOUGH STOCK");
			}

			FlowerRateHistory flower = RateHistoryRepo //get rate acc to latest date
					.findTop1ByFlowerIdOrderByDateFlowerRateDescFlowerRateIdDesc(flowerId.get(i)).orElseThrow();

			total = total + qty.get(i) * flower.getFlowerRate(); //calc total
		}
		
		

		// add row in main table
		SalesMainDetails main = new SalesMainDetails();
			main.setCustomerId(customerId);
			main.setSaleDate(LocalDate.now());
			main.setSaleTotalAmt(total);
			salesMainRepo.save(main);
			main.setBillNo(main.getSaleId() + 1); 

			
			
			//loop 2  for getting item acc to id
		for (int i = 0; i < flowerId.size(); i++) { 

			FlowerRateHistory flower = RateHistoryRepo //get rate 
					.findTop1ByFlowerIdOrderByDateFlowerRateDescFlowerRateIdDesc(flowerId.get(i)).orElseThrow();

			SalesSubItemDetails item = new SalesSubItemDetails(); //save item acc to id
				item.setFlowerId(flowerId.get(i));
				item.setQty(qty.get(i));
				item.setRate(flower.getFlowerRate());
				item.setSaleId(main.getSaleId());
				salesItemRepo.save(item);
				

			// to red stock in stock Details	
			StockDetails stock = stockRepo.findByFlowerId(flowerId.get(i)).orElseThrow();
			stock.setFlowerQty(stock.getFlowerQty() - qty.get(i));  
			stockRepo.save(stock);
		}

		return main.getSaleId();
	}
	
	
	
	//to get sale main row by id
	@Override
	public SalesMainDetails getMainDetailsById(Integer saleId) {
		SalesMainDetails salesMain = salesMainRepo.findById(saleId).orElseThrow();
		return salesMain;
	}

	//to get sale Item row by sale id
	@Override
	public List<SalesSubItemDetails> getItemDetailsBySaleId(Integer saleId) {
		List<SalesSubItemDetails> salesItem = salesItemRepo.findBySaleId(saleId);
		return salesItem;
	}

	//to get amount from sale id 
	@Override
	public Map<Integer, Float> getSaleMap() {
		
		Map<Integer, Float> saleMap = new HashMap<>();
		
		for(SalesMainDetails sale : salesMainRepo.findAll())
			saleMap.put(sale.getSaleId(), sale.getSaleTotalAmt());
		
		return saleMap;
	}



	@Override
	public List<SalesMainDetails> getBillDetails() {
		List<SalesMainDetails> billList = salesMainRepo.findAll();
		return billList;
	}
	
	
}
