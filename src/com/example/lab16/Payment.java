package com.example.lab16;

sealed interface Payment permits CreditCardPayment,DebitCardPayment,UPIPayment {

	void makePayment(double amount);
	 void makeRefund(double amount);

}
