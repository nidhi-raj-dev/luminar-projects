package com.flower.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "stock_details")
public class StockDetails {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer stockId;

	@Column(name = "flower_id")
	private int flowerId;

	@Column(name = "flower_qty")
	private float flowerQty;

	public StockDetails() {

	}

	public Integer getStockId() {
		return stockId;
	}

	public void setStockId(Integer stockId) {
		this.stockId = stockId;
	}

	public int getFlowerId() {
		return flowerId;
	}

	public void setFlowerId(int flowerId) {
		this.flowerId = flowerId;
	}

	public float getFlowerQty() {
		return flowerQty;
	}

	public void setFlowerQty(float flowerQty) {
		this.flowerQty = flowerQty;
	}

}
