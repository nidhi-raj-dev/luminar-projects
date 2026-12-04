package com.flower.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.flower.entity.Flower;
import com.flower.entity.FlowerRateHistory;
import com.flower.service.FlowerRateHistoryService;
import com.flower.service.FlowerService;

@Controller
public class FlowerController {
	
	@Autowired
	private FlowerService flowerService;
	
	@Autowired
	private FlowerRateHistoryService flowerRateHistoryService;
	
	//to display flower details
	@GetMapping("/flowers")
	public String fetchFlowerDetails(Model model) {
		List<Flower> flowerList = flowerService.getFlowerDetails();
		model.addAttribute("flowers",flowerList);
		return "flowers";
	}
	
	//to add or update flower
	@GetMapping("/addFlower")
	public String inputflower(Model model) {
		model.addAttribute("flower", new Flower());
		return "add-Flower";
	}
	
	//to save new flower or edits in existing flower
	@PostMapping("/saveFlower")
	public String saveFlower(@ModelAttribute Flower flower) {
		flowerService.saveFlower(flower);
		return "redirect:/flowers";
	}
	
	//edit flower mapping
	@GetMapping("/editFlower/{flowerId}")
	public String editFlower(@PathVariable Integer flowerId, Model model) {
		Flower flower = flowerService.getFlowerById(flowerId);
		model.addAttribute("flower",flower);
		return "add-Flower";	
	}
	
	//delete flower
	@GetMapping("/deleteFlower/{flowerId}")
	public String deleteFlower(@PathVariable Integer flowerId) {
		flowerService.deleteFlower(flowerId);
		return "redirect:/flowers";
	}
	
	//to update flower rate
	@GetMapping("/updateFlowerRate/{flowerId}")
	public String updateFlowerRate(@PathVariable Integer flowerId,Model model) {
		Flower flower = flowerService.getFlowerById(flowerId);
		model.addAttribute(flower);
		return "update-Flower-Rate";
		
	}
	
	//to save new rate of flower 
	@PostMapping("/saveRate")
	public String saveFlowerRate(@ModelAttribute FlowerRateHistory flowerRateHistory,Model model) {
		flowerRateHistoryService.saveFlowerRate(flowerRateHistory);
		return "redirect:/flowerRates";
	}
	
	@GetMapping("/flowerRates")
	public String getFlowerRateHistory(Model model) {
	List<FlowerRateHistory> flowerRateList= flowerRateHistoryService.getFlowerRateDetails();
	
	Map<Integer,String> flowerMapName = flowerService.getFlowerMapName();
	
	model.addAttribute("flowerNameMap",flowerMapName);
	model.addAttribute("flowerRates",flowerRateList);
	return "flower-rates-history";
	}
}
