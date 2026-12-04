package com.flower.service;

import java.util.List;
import java.util.Map;

import com.flower.entity.Flower;

public interface FlowerService {

	List<Flower> getFlowerDetails();

	void saveFlower(Flower flower);

	Flower getFlowerById(Integer flowerId);

	void deleteFlower(Integer flowerId);

	Map<Integer, String> getFlowerMapName();



}
