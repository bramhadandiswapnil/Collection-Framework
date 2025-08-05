package com.example.lab_day4;

/*Program 01:
-----------
Write a Program on OOPs to define Product class properties and behaviour.

properties :
productId : int
productName : String
productPrice : double

Initialize these properties with the help of Methods using Scanner class not by using Object reference.

behavior:
setProductData() : public void
 : public void*/
import java.util.Scanner;

public class Product {

	int productId;
	String productName;
	double productPrice;
	
	public void setProductData() {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter product id: ");
		int id = sc.nextInt();
		sc.nextLine();
		System.out.print("Enter product name: ");
		String name = sc.nextLine();
		System.out.print("Enter product price: ");
		double price = sc.nextDouble();
		sc.close();
		productId = id;
		productName = name;
		productPrice = price;
		
	}
	public void getProductInfo() {
		System.out.println("Product id is: "+productId);
		System.out.println("Product name is: "+productName);
		System.out.println("Product price is: "+productPrice);
		
	}
}
