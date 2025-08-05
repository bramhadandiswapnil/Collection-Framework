package com.examples.elc;

import java.util.Scanner;

import com.example.lab_day4.Employee;

public class EmployeeDemo {

	public static void main(String[] args) {
		Employee emp = new Employee();
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter employee id: ");
        int id = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter employee name: ");
        String name = sc.nextLine();
        System.out.print("Enter employee salary: ");
        double salary = sc.nextDouble();
        
        emp.setEmployeeData(id, name, salary);
        emp.getEmployeeData();
        sc.close();
        
	}

}
