/*Program 01 :
------------
A BLC class named as Bank is given in which you need to write the code for performing the withdrawal and deposit process and also Checking current balance and displayDetail of the Customer (BlC class)

Object Properties(Non static Variable) [private access modifier]
customerName:String
accountNumber:int
currentBalance:double

static Field(public access modifier)
------------------------------------
bankName:String static
bankAddress:String static
bankIFSCCode:String static
---------------------------------------------------
This BLC class will contain 6 methods with the following specifications :
---------------------------------------------------
1. Name of method : setCustomerDeatils
Arguments : 3 parameters (customerName, accountNumber, currentBalance)
Access modifier : public
return type : void 
---------------------------------------------------
2. Name of method : withdraw
Arguments : double amount
Return Type : void
Access Modifiers: public
Rules on this Withdraw method:-
If withdraw amount is greater than available balance than it should print
error message "You have insufficient balance"
--------------------------------------------------
3. Name of method : deposit
Arguments : double amount
Return Type : void
Access Modifiers: public 
If a cutsomer wants to deposit zero or -ve amount than it should provide error message.
--------------------------------------------------
4. Name of method : currentBalance
Arguments : No Argument
Return Type : void
Access Modifiers: public
This Method print the Current balance
-------------------------------------------------
5. Name of method : displayDetails
Arguments : No Argument
Return Type : String
Access Modifiers: public

Here We need to to return all the properties in String format through this displayDetails() method.
------------------------------------------------
ELC Class
-------------------------------------------------
An ELC class BankCustomer is given to you, call the method and perform the Operation
[Input you have to take from the Scanner class
*/
package com.example.lab_day5;

public class Bank {

	String customerName;
	int accountNumber;
	double currentBalance;
	static String bankName = "Union bank of india";
	static String bankAddress ="Ameerpet,hyderabad,telagana";
	static String bankIFSCCode ="UBI123456789";
	
	public void setCustomerDeatils(String cusName,int ac,double bal) {
		customerName = cusName;
		accountNumber = ac;
		currentBalance = bal;
		
	}
	public void withdraw(double amount){
		if(amount > currentBalance) {
			System.out.println("You have insufficient balance");
		}
		else {
			currentBalance = currentBalance - amount;
			System.out.println("Your current balance is after withdraw: "+currentBalance);
		}
	}
	public void deposit(double amount){
		if(amount <= 0) {
			System.err.println("Invalid amount to deposit..");
		}
		else {
			currentBalance = amount + currentBalance;
			System.out.println("Your current balance is after deposit: "+currentBalance);
		}
	}
	public void currentBalance() {
		System.out.println("Your current balance: "+currentBalance);
	}
	public String display(){
		return "Customer name is "+customerName+"\n"+"Customer account number "+accountNumber+"\n"+"Current balance : "+currentBalance+"\n"+"bank details: "+"\n"+bankName+"\n"+bankAddress+"\n"+"IFSC code:"+bankIFSCCode;
	}
}
