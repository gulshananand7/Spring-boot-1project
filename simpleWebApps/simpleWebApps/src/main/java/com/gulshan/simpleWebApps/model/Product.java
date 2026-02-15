package com.gulshan.simpleWebApps.model;

import org.springframework.stereotype.Component;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Component
@Entity
public class Product {
	
	@Id
	private int prodTd;
	private String prodName;
	private int price;
	
	public Product() {
		
	}
	
	
	public Product(int prodTd, String prodName, int price) {
		this.prodTd = prodTd;
		this.prodName = prodName;
		this.price = price;
	}
	
	public int getProdTd() {
		return prodTd;
	}
	public void setProdTd(int prodTd) {
		this.prodTd = prodTd;
	}
	public String getProdName() {
		return prodName;
	}
	public void setProdName(String prodName) {
		this.prodName = prodName;
	}
	public int getPrice() {
		return price;
	}
	public void setPrice(int price) {
		this.price = price;
	}


	@Override
	public String toString() {
		return "Product [prodTd=" + prodTd + ", prodName=" + prodName + ", price=" + price + "]";
	}
	
	
	
}
