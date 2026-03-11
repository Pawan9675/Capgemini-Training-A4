package com.gal.model;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

@Entity
public class Item {
	
	@Id
	@Column(name = "itemid")
	private int itemid;
	
	@Column(name = "name")
	private String name;
	
	@Column(name = "type")
	private String type;
	
	@OneToMany(mappedBy = "item")
	private List<Supply> supplies = new ArrayList<>();
	
	public Item() {
		super();
	}
	
	public Item(int itemid, String name, String type) {
		super();
		this.itemid = itemid;
		this.name = name;
		this.type = type;
	}

	public int getItemid() {
		return itemid;
	}

	public void setItemid(int itemid) {
		this.itemid = itemid;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public List<Supply> getSupplies() {
		return supplies;
	}

	public void setSupplies(List<Supply> supplies) {
		this.supplies = supplies;
	}

	@Override
	public String toString() {
		return "Item [itemid=" + itemid + ", name=" + name + ", type=" + type + "]";
	}
}