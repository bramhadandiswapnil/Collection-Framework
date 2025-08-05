package com.example.lab_17;

public class Product {

	private int productId;
	private String productName;

	public Product(int productId, String productName) {
		super();
		this.productId = productId;
		this.productName = productName;
	}

	@Override
	public boolean equals(Object obj) {
		if (obj == this) {
			return true;
		}
		if (obj instanceof Product) {

			Product p = (Product) obj;
			if (this.productId == p.productId && this.productName.equals(p.productName)) {
				return true;
			} else {
				return false;
			}
		}
		else {
			System.err.println("Cannot campare two different type of objects");
			return false;
		}

	}

}
