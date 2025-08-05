package com.example.lab_14;

import java.util.Scanner;

public class ShoppingMall {
	
	public static void generateBill(Customer cust, double... prices) {
		cust.calculateBill(prices);
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Please select the Customer Type to get additional Discount :\n1) General Customer\n2) Prime Customer\n3) VIP Customer");
		System.out.println("Please enter Customer type :");
		int custType = sc.nextInt();
		
		Customer cust = null;
		
		
		switch(custType) {
		
		case 1 : System.out.println("Please Enter your Name :");
		         String name = sc.nextLine(); 
		         name = sc.nextLine();
		         
		         cust = new GeneralCustomer(name);
		         System.out.println("Enter number of Items :");
		         int noOfitems = sc.nextInt();
		         
		         double prices[] = new double[noOfitems];
		         for(int i = 0; i < noOfitems;i++) {
		        	 System.out.println((i+1)+")Item Name :");
		        	 String itemName = sc.nextLine();
		        	 itemName = sc.nextLine();
		        	 System.out.println("Item Price :");
		        	 double p = sc.nextDouble();
		        	 prices[i] = p;
		         }
		         generateBill(cust,prices);
		         break;
		         
		case 2 : System.out.println("Please Enter your Name :");
        String primeName = sc.nextLine();
        primeName = sc.nextLine();
        cust = new PrimeCustomer(primeName);
        System.out.println("Enter number of Items :");
        int noOfitem = sc.nextInt();
        
        double price[] = new double[noOfitem];
        for(int i = 1; i<=noOfitem;i++) {
       	 System.out.println(i+")Item Name :");
       	 String itemName = sc.nextLine();
         itemName = sc.nextLine();
       	 System.out.println("Item Price :");
       	 double p = sc.nextDouble();
       	 price[i] = p;
        }
        generateBill(cust,price);
        break;
        
		case 3 : System.out.println("Please Enter your Name :");
        String vipName = sc.nextLine();
        cust = new PrimeCustomer(vipName);
        System.out.println("Enter number of Items :");
        int noOfItems = sc.nextInt();
        
        double pric[] = new double[noOfItems];
        for(int i = 1; i<=noOfItems;i++) {
       	 System.out.println(i+")Item Name :");
       	 String itemName = sc.nextLine();
       	 System.out.println("Item Price :");
       	 double p = sc.nextDouble();
       	 pric[i] = p;
        }
        generateBill(cust,pric);
        break;
        
        default : System.err.println("invalid type");       
		}

	}

}
