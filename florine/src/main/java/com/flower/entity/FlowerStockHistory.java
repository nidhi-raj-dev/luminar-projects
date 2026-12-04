package com.flower.entity;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "flower_stock_history")
public class FlowerStockHistory {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer stockHistoryId;

	@Column(name = "flower_id")
	private int flowerId;

	@Column(name = "stock_date")
	private LocalDate stockDate;

	@Column(name = "stock_per_date")
	private float stockPerDate;

	public FlowerStockHistory() {

	}

	public Integer getStockHistoryId() {
		return stockHistoryId;
	}

	public void setStockHistoryId(Integer stockHistoryId) {
		this.stockHistoryId = stockHistoryId;
	}

	public int getFlowerId() {
		return flowerId;
	}

	public void setFlowerId(int flowerId) {
		this.flowerId = flowerId;
	}

	public LocalDate getStockDate() {
		return stockDate;
	}

	public void setStockDate(LocalDate stockDate) {
		this.stockDate = stockDate;
	}

	public float getStockPerDate() {
		return stockPerDate;
	}

	public void setStockPerDate(float stockPerDate) {
		this.stockPerDate = stockPerDate;
	}

}
