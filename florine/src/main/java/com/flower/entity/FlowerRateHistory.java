package com.flower.entity;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "flower_rate_history")
public class FlowerRateHistory {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer flowerRateId;

	@Column(name = "flower_id")
	private int flowerId;

	@Column(name = "date_flower_rate")
	private LocalDate dateFlowerRate;

	@Column(name = "flower_rate")
	private float flowerRate;

	public FlowerRateHistory() {

	}

	public Integer getFlowerRateId() {
		return flowerRateId;
	}

	public void setFlowerRateId(Integer flowerRateId) {
		this.flowerRateId = flowerRateId;
	}

	public int getFlowerId() {
		return flowerId;
	}

	public void setFlowerId(int flowerId) {
		this.flowerId = flowerId;
	}

	public LocalDate getDateFlowerRate() {
		return dateFlowerRate;
	}

	public void setDateFlowerRate(LocalDate dateFlowerRate) {
		this.dateFlowerRate = dateFlowerRate;
	}

	public float getFlowerRate() {
		return flowerRate;
	}

	public void setFlowerRate(float flowerRate) {
		this.flowerRate = flowerRate;
	}

	

}
