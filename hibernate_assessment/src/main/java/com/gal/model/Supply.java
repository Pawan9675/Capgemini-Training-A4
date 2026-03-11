package com.gal.model;

import java.sql.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class Supply {
	
	@Id
	@Column(name = "billno")
	private int billno;
	
	@ManyToOne
	@JoinColumn(name = "sid")
	private Supplier supplier;
	
	@ManyToOne
	@JoinColumn(name = "itemid")
	private Item item;
	
	@Column(name = "datesupply")
	private Date datesupply;
	
	@Column(name = "price")
	private Double price;
	
	@Column(name = "qty")
	private int qty;
	
	public Supply() {
		super();
	}
	
	public Supply(int billno, Date datesupply, Double price, int qty) {
		super();
		this.billno = billno;
		this.datesupply = datesupply;
		this.price = price;
		this.qty = qty;
	}

	public int getBillno() {
		return billno;
	}

	public void setBillno(int billno) {
		this.billno = billno;
	}

	public Supplier getSupplier() {
		return supplier;
	}

	public void setSupplier(Supplier supplier) {
		this.supplier = supplier;
	}

	public Item getItem() {
		return item;
	}

	public void setItem(Item item) {
		this.item = item;
	}

	public Date getDatesupply() {
		return datesupply;
	}

	public void setDatesupply(Date datesupply) {
		this.datesupply = datesupply;
	}

	public Double getPrice() {
		return price;
	}

	public void setPrice(Double price) {
		this.price = price;
	}

	public int getQty() {
		return qty;
	}

	public void setQty(int qty) {
		this.qty = qty;
	}

	@Override
	public String toString() {
		return "Supply [billno=" + billno + ", datesupply=" + datesupply + ", price=" + price + ", qty=" + qty + "]";
	}
}