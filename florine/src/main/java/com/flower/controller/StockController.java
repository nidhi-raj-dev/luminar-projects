package com.flower.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.flower.entity.Flower;
import com.flower.entity.FlowerStockHistory;
import com.flower.entity.StockDetails;
import com.flower.service.FlowerService;
import com.flower.service.StockHistoryService;
import com.flower.service.StockService;

@Controller
public class StockController {
	
	@Autowired
	private StockService stockService;
	
	@Autowired 
	private FlowerService flowerService;
	
	@Autowired StockHistoryService stockHistoryService;

	//to display stock details
	@GetMapping("/stocks")
	public String fetchStockDetails(Model model) {
		
		List<StockDetails> stockList = stockService.getStockDetails();
		List<Flower> flowerList= flowerService.getFlowerDetails();
		
		Map<Integer , Float>qtyMap = stockService.getQtyMap(); //creates map
		
		model.addAttribute("stocks",stockList);
		model.addAttribute("flowers",flowerList);
		model.addAttribute("qtyMap",qtyMap);
		
		return "stock-Details";
	}
	
	//to add Stock
	@GetMapping("/updateStock/{flowerId}")
	public String updateStockQty(@PathVariable Integer flowerId ,Model model) {
		Flower flower = flowerService.getFlowerById(flowerId);
		model.addAttribute("flower",flower);
		return "update-Stock";
	}
	
	//to save stock after update
	@PostMapping("/saveStock")
	public String saveStockQty(@RequestParam Integer flowerId , @RequestParam Float qty) {
		stockService.saveStockDetails(flowerId,qty);
		return "redirect:/stocks";
	}
	
	
	//to display stock History Details
	@GetMapping("/stockHistory")
	public String fetchStockHistoryDetails(Model model) {
		List<FlowerStockHistory> stockHistoryList = stockHistoryService.getStockHistoryDetails();
		
		Map<Integer,String> flowerNameMap = flowerService.getFlowerMapName();
		
		model.addAttribute("flowerMap",flowerNameMap);
		model.addAttribute("stockHistory",stockHistoryList) ;
		return "stock-History";
	}
	
}

