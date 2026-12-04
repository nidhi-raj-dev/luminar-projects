package com.flower.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "sales_sub_item_details")
public class SalesSubItemDetails {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer salesItemId;

	@Column(name = "flower_id")
	private int flowerId;

	@Column(name = "qty")
	private float qty;

	@Column(name = "rate")
	private float rate;

	@Column(name = "sale_id")
	private int saleId;

	public SalesSubItemDetails() {

	}

	public Integer getSalesItemId() {
		return salesItemId;
	}

	public void setSalesItemId(Integer salesItemId) {
		this.salesItemId = salesItemId;
	}

	public int getFlowerId() {
		return flowerId;
	}

	public void setFlowerId(int flowerId) {
		this.flowerId = flowerId;
	}

	public float getQty() {
		return qty;
	}

	public void setQty(float qty) {
		this.qty = qty;
	}

	public float getRate() {
		return rate;
	}

	public void setRate(float rate) {
		this.rate = rate;
	}

	public int getSaleId() {
		return saleId;
	}

	public void setSaleId(int saleId) {
		this.saleId = saleId;
	}

}
