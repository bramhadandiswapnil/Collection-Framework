package com.example.multilevel;

import java.util.Scanner;

public class EmployeeSystem {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter permanent employee id: ");
		int id = Integer.parseInt(sc.nextLine());
		System.out.print("Enter permanent employee name: ");
		String name = sc.nextLine();
		System.out.print("Enter permanent employee Salary: ");
		double sal = sc.nextDouble();
		
		PermanentEmployee pe = new PermanentEmployee(id, name, sal);
		System.out.println(pe);
		pe.netSalary();
		
		System.out.println("=======================");
		
		System.out.print("Enter contracter employee id: ");
		int conId = sc.nextInt();
		sc.nextLine();
		System.out.print("Enter contracter employee name: ");
		String conName = sc.nextLine();
		System.out.print("Enter contracter employee Salary: ");
		double conSal = sc.nextDouble();
		System.out.print("Enter contracter duration: ");
		int conDur = sc.nextInt();
		
		ContractorEmployee con = new ContractorEmployee(conId, conName, conSal, conDur);
		System.out.println(con);
		sc.close();
		
	}

}
