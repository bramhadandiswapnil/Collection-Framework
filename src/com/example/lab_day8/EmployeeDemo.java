package com.example.lab_day8;

import java.util.Scanner;

public class EmployeeDemo {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter number of object ");
		int noOfObjects = sc.nextInt();
		
		for(int i=1;i <= noOfObjects; i++) {
			Employee emp = Employee.getEmployeeObject();
			System.out.println(emp);
			System.out.println(emp.calculateAnnualSalary());
		}
		sc.close();

	}

}
