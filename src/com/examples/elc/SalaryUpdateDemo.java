package com.examples.elc;

import java.util.Scanner;

import com.example.lab_day7.SalaryUpdate;

public class SalaryUpdateDemo {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter Employee name: ");
		String name = sc.nextLine();
		
		System.out.print("Enter Employee age: ");
		int age = Integer.parseInt(sc.nextLine());
		
		System.out.print("Enter Employee Department: ");
		String dept = sc.nextLine();
		
		System.out.print("Enter Employee salary: ");
		double salary = Double.parseDouble(sc.nextLine());
		
		System.out.print("Enter Employee performance: ");
		String perf = sc.nextLine();
		SalaryUpdate sal = new SalaryUpdate(name, age, dept, salary, perf);
		System.out.println(sal.updateSalary());
		
		
		sc.close();

	}

}
