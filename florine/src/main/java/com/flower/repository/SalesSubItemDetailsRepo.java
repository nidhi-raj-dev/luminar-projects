package com.flower.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.flower.entity.SalesSubItemDetails;

public interface SalesSubItemDetailsRepo extends JpaRepository<SalesSubItemDetails,Integer>{
	
	List<SalesSubItemDetails> findBySaleId(Integer saleId);

}
