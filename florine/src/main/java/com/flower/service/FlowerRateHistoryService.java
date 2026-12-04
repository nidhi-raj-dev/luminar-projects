package com.flower.service;

import java.util.List;

import com.flower.entity.FlowerRateHistory;

public interface FlowerRateHistoryService {

	void saveFlowerRate(FlowerRateHistory flowerRateHistory);

	List<FlowerRateHistory> getFlowerRateDetails();

}
