package com.flower.service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.flower.entity.Flower;
import com.flower.entity.StockDetails;
import com.flower.repository.FlowerRepo;
import com.flower.repository.StockDetailsRepo;

@Service
public class FlowerServiceImpl implements FlowerService{
	
	@Autowired 
	private FlowerRepo flowerRepo;
	
	@Autowired 
	private StockDetailsRepo stockDetailsRepo;

	@Override
	public List<Flower> getFlowerDetails() {
		List<Flower> flowerList =flowerRepo.findAll();
		return flowerList;
	}


	@Override
	@Transactional
	public void saveFlower(Flower flower) {
		
		if(flower.getFlowerId() == null) {  //needs to add flower in flowers and stockDetails
			Flower newflower = flowerRepo.save(flower);
			
			StockDetails stock = new StockDetails();
			stock.setFlowerId(newflower.getFlowerId());
			stock.setFlowerQty(0);
			stockDetailsRepo.save(stock); //adds flower to stock with qty 0
			
			
		}else {
			Flower newFlower = flowerRepo.findById(flower.getFlowerId()).orElseThrow();
			newFlower.setFlowerName(flower.getFlowerName());
			flowerRepo.save(newFlower);
		}
		
	}


	@Override
	public Flower getFlowerById(Integer flowerId) {
		Flower flower =flowerRepo.findById(flowerId).orElseThrow();
		return flower;
	}


	@Override
	public void deleteFlower(Integer flowerId) {
		flowerRepo.deleteById(flowerId);
	}


	@Override
	public Map<Integer, String> getFlowerMapName() {
		
		Map<Integer,String> flowerMapName = new HashMap<>();
		
		for(Flower flower : flowerRepo.findAll())
			flowerMapName.put(flower.getFlowerId(), flower.getFlowerName());
		
		return flowerMapName;
	}

}
