package com.example.aggregation;

public class Customer {
	private String name; 
	private String email; 
	private String address; 
	private long mobileNo;
	private Orders orders;

	public Customer(String name, String email, String address, long mobileNo, Orders orders) {
		super();
		this.name = name;
		this.email = email;
		this.address = address;
		this.mobileNo = mobileNo;
		this.orders = orders;
	}

	@Override
	public String toString() {
		return "Customer [name=" + name + ", email=" + email + ", address=" + address + ", mobileNo=" + mobileNo
				+ ", orders=" + orders + "]";
	}

}
