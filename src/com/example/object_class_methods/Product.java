package com.example.object_class_methods;

import java.util.Objects;

public class Product {

	private int productId;
	private String productName;
	
	

	public Product(int productId, String productName) {
		super();
		this.productId = productId;
		this.productName = productName;
	}
	
	@Override
	public int hashCode() {
		return Objects.hash(productId, productName);
	}

	@Override
	public boolean equals(Object obj) {
		if(obj instanceof Product ) {
		Product p = (Product) obj;
			if(this.productId == p.productId && this.productName.equals(p.productName)) {
				return true;
			}
		}
		return false;
		
	}

	
}
