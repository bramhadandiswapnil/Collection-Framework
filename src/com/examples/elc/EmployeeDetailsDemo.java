package com.examples.elc;

import java.util.Scanner;

import com.example.lab_day6.EmployeeDetails;

public class EmployeeDetailsDemo {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter Employee first name: ");
		String empFname = sc.nextLine();
		System.out.print("Enter Employee last name: ");
		String empLname = sc.nextLine();
		System.out.print("Enter Employee id: ");
		int id = sc.nextInt();
		System.out.print("Enter Employee number of project: ");
		int project = sc.nextInt();
		System.out.print("Enter Employee salary: ");
		double salary = sc.nextDouble();
		new EmployeeDetails(empFname,empLname,id,project,salary);
		sc.close();

	}

}
