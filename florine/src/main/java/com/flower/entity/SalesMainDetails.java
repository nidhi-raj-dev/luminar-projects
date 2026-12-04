package com.flower.entity;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "sales_main_details")
public class SalesMainDetails {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer saleId;

	@Column(name = "customer_id")
	private int customerId;

	@Column(name = "bill_no")
	private int billNo;

	@Column(name = "sale_date")
	private LocalDate saleDate;

	@Column(name = "sale_total_amt")
	private float saleTotalAmt;

	public SalesMainDetails() {

	}

	public Integer getSaleId() {
		return saleId;
	}

	public void setSaleId(Integer saleId) {
		this.saleId = saleId;
	}

	public int getCustomerId() {
		return customerId;
	}

	public void setCustomerId(int customerId) {
		this.customerId = customerId;
	}

	public int getBillNo() {
		return billNo;
	}

	public void setBillNo(int billNo) {
		this.billNo = billNo;
	}

	public LocalDate getSaleDate() {
		return saleDate;
	}

	public void setSaleDate(LocalDate saleDate) {
		this.saleDate = saleDate;
	}

	public float getSaleTotalAmt() {
		return saleTotalAmt;
	}

	public void setSaleTotalAmt(float saleTotalAmt) {
		this.saleTotalAmt = saleTotalAmt;
	}

}
