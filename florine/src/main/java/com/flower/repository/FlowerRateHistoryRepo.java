package com.flower.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.flower.entity.FlowerRateHistory;

public interface FlowerRateHistoryRepo extends JpaRepository<FlowerRateHistory,Integer>{

	Optional<FlowerRateHistory> findTop1ByFlowerIdOrderByDateFlowerRateDescFlowerRateIdDesc(Integer flowerId);

	/*
	 * findTop1 => only take first row
	 * ByFlowerId => findByFlowerId i.e find acc to flowerId
	 * OrderByDateFlowerRateDesc => DateFlowerRate - variable i.e sort acc to date in desc order , latest first
	 * FlowerRateIdDesc => to check ids , if two rows have same date , then take rate of newest id 
	 * 
	 */
	
}
