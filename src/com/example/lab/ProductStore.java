package com.example.lab;

import java.util.Scanner;

public class ProductStore {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Select Product Type:"+"\n"+"1. Digital Product"+"\n"+"2. Physical Product");
		int choice = sc.nextInt();
		
		switch(choice) {
		case 1 : System.out.print("Enter Digital Product Name :");
		         String dpName = sc.nextLine();
		         dpName = sc.nextLine();
		         System.out.print("Enter Product Price :");
		         double dpPrice = sc.nextDouble();
		         System.out.print("Enter Product Category :");
		         String dpCategory = sc.nextLine();
		         dpCategory = sc.nextLine();
		         System.out.print("Enter Product License Key :");
		         String dpLicenseKey = sc.nextLine();
		         
		         DigitalProduct p = new DigitalProduct(dpName, dpPrice, dpCategory, dpLicenseKey);
		        System.out.println(p.toString());
		         p.applyDiscount();
		         System.out.println("Tax RS : "+p.calculateTax());
		         break;
		         
		case 2 : System.out.print("Enter Physical Product Name :");
        String ppName = sc.nextLine();
        ppName = sc.nextLine();
        System.out.print("Enter Product Price :");
        double ppPrice = sc.nextDouble();
        System.out.print("Enter Product Category :");
        String ppCategory = sc.nextLine();
        ppCategory = sc.nextLine();
        System.out.print("Enter Product weight :");  
        double ppShippingWeight = sc.nextDouble();
        
        PhysicalProduct pp = new PhysicalProduct(ppName, ppPrice, ppCategory, ppShippingWeight);
        System.out.println(pp.toString());
        pp.applyDiscount();
        System.out.println("Tax RS : "+pp.calculateTax());
        System.out.println("Shipping Cost RS :"+pp.calculateShippingCost());
        break;
        default : System.out.println("Invalid choice");      
		}
		sc.close();
	}

}
