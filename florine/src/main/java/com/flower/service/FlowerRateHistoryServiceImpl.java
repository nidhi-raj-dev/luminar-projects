package com.flower.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.flower.entity.FlowerRateHistory;
import com.flower.repository.FlowerRateHistoryRepo;

@Service
public class FlowerRateHistoryServiceImpl implements FlowerRateHistoryService {

	@Autowired
	private FlowerRateHistoryRepo flowerRateHistoryRepo;

	@Override
	public void saveFlowerRate(FlowerRateHistory flowerRateHistory) {
		flowerRateHistoryRepo.save(flowerRateHistory);
	}

	@Override
	public List<FlowerRateHistory> getFlowerRateDetails() {
		List<FlowerRateHistory> flowerRateList= flowerRateHistoryRepo.findAll();
		return flowerRateList;
	}

}
