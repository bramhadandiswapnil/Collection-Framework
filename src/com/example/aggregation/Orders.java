package com.example.aggregation;

public class Orders {

	private int orderId;
	private String itemName;
	private double price;

	public Orders(int orderId, String itemName, double price) {
		super();
		this.orderId = orderId;
		this.itemName = itemName;
		this.price = price;
	}

	public int getOrderId() {
		return orderId;
	}

	public void setOrderId(int orderId) {
		this.orderId = orderId;
	}

	public String getItemName() {
		return itemName;
	}

	public void setItemName(String itemName) {
		this.itemName = itemName;
	}

	public double getPrice() {
		return price;
	}

	public void setPrice(double price) {
		this.price = price;
	}

	@Override
	public String toString() {
		return "Orders [orderId=" + orderId + ", itemName=" + itemName + ", price=" + price + "]";
	}

}
