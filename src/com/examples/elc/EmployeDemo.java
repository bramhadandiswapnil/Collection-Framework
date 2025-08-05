package com.examples.elc;

import java.util.Scanner;

import com.example.lab_day7.Employe;

public class EmployeDemo {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter employee id: ");
		int id = Integer.parseInt(sc.nextLine());
		sc.nextLine();
		System.out.print("Enter employee name: ");
		String name = sc.nextLine();
		System.out.print("Enter employee salary: ");
		double salary = sc.nextDouble();
		Employe emp = new Employe(id,name,salary);
		
		double sal = emp.getEmployeeSalary();
		
		if(sal >= 60000) {
			System.out.println(emp.getEmployeeName()+" is Developer");
			System.exit(0);
			
		}
		else if(sal >= 40000 && sal <= 60000) {
			System.out.println(emp.getEmployeeName()+" is Desingner");
			System.exit(0);
		}
		else {
			System.out.println(emp.getEmployeeName()+" is Tester");
			System.exit(0);
		}
		System.out.println(emp);
		sc.close();

	}

}
