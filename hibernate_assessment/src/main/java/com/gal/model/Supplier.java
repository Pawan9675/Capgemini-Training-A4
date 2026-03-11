package com.gal.model;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

@Entity
public class Supplier {
	
	@Id
	@Column(name = "sid")
	private int sid;
	
	@Column(name = "sname")
	private String sname;
	
	@Column(name = "srank")
	private Double srank;
	
	@Column(name = "city")
	private String city;
	
	@OneToMany(mappedBy = "supplier")
	private List<Supply> supplies = new ArrayList<>();
	
	public Supplier() {
		super();
	}
	
	public Supplier(int sid, String sname, Double srank, String city) {
		super();
		this.sid = sid;
		this.sname = sname;
		this.srank = srank;
		this.city = city;
	}

	public int getSid() {
		return sid;
	}

	public void setSid(int sid) {
		this.sid = sid;
	}

	public String getSname() {
		return sname;
	}

	public void setSname(String sname) {
		this.sname = sname;
	}

	public Double getSrank() {
		return srank;
	}

	public void setSrank(Double srank) {
		this.srank = srank;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public List<Supply> getSupplies() {
		return supplies;
	}

	public void setSupplies(List<Supply> supplies) {
		this.supplies = supplies;
	}

	@Override
	public String toString() {
		return "Supplier [sid=" + sid + ", sname=" + sname + ", srank=" + srank + ", city=" + city + "]";
	}
}