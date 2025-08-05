package com.example.exception_handling;

import java.util.Scanner;

public class ATM {

	public static void main(String[] args) {
		    BankAccount acc1 = new BankAccount(1111, 60000); 
			BankAccount acc2 = new BankAccount(2222, 3000);
			Customer customer1 = new Customer("Alice", acc1);
			Customer customer2 = new Customer("Bob", acc2);
			
			
	System.out.println("1. Deposit\n2. Withdraw\n3. Transfer\n4. Loan Application\n5. Check Balance\n6. Exit");
	Scanner sc = new Scanner(System.in);
    System.out.print("Enter your option : ");
    int opt = Integer.parseInt(sc.nextLine());
	
	System.out.print("Enter Customer name : ");
    String name = sc.nextLine();
		
	switch(opt) {
	
	case 1 : 
		     System.out.print("Enter amount to deposit: ");
	         double amount = sc.nextDouble();
	         
	         if(name.equalsIgnoreCase(customer1.getName()))
	          {
	        	 acc1.deposit(amount);
	          }
	         
	         else if(name.equalsIgnoreCase(customer2.getName()))
	          {
		         acc2.deposit(amount);
	          }
	         
	    break;
	case 2 : System.out.print("Enter amount to withdraw: ");
	         double amt = sc.nextDouble();
	         
	         if(name.equalsIgnoreCase(customer1.getName()))
	         {
	        	 acc1.withdraw(amt); 
	         }
	         else if(name.equalsIgnoreCase(customer2.getName()))
	         {
		         acc2.withdraw(amt);
	         }
	          
	    break;
	case 3 : System.out.print("Enter amount to transfer : ");
	         double amt1 = sc.nextDouble();
	         if(name.equalsIgnoreCase(customer1.getName())){
	        	 acc1.transfer(acc2, amt1);
	          }
	         else if(name.equalsIgnoreCase(customer2.getName())){
		         acc2.transfer(acc1, amt1);
	          }
	         
	    break;
	case 4 : System.out.print("Enter loan amount to apply: ");
	         double amt2 = sc.nextDouble();
	         if(name.equalsIgnoreCase(customer1.getName())){
	        	 acc1.applyForLoan(amt2);
	          }
	         else if(name.equalsIgnoreCase(customer2.getName())){
		         acc2.applyForLoan(amt2);
	          }
	        
	    break;
	case 5 :  if(name.equalsIgnoreCase(customer1.getName())){
		          System.out.println(name+" your balance is: "+acc1.getBalance());
	          }
	         else if(name.equalsIgnoreCase(customer2.getName())){
	        	 System.out.println(name+" your balance is: "+acc2.getBalance());
		        
	          }
	    break;
	case 6 : System.out.println("Thank you for using the ATM. Goodbye!");
	    break;
	}
   sc.close();
		
		

	}

}
