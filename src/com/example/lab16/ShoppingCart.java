package com.example.lab16;

public class ShoppingCart{

	private double totalAmout;

	public ShoppingCart(double totalAmout) {
		super();
		this.totalAmout = totalAmout;
	}
	
	public void checkout(Payment p) 
	{
		System.out.println("Starting checkout for amount RS :"+totalAmout);
		p.makePayment(totalAmout);
	}
	
    public void cancelOrder(Payment p) {
    	System.out.println("Order Canceled. Initiating Refund... Cancelling order for amount RS :"+totalAmout);
		p.makeRefund(totalAmout);
	}

}
