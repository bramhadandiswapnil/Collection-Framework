/*Assignment : 2
---------------
Create a BLC class Employee :

Attributes /Object Properties [Access modifier must be private]

id   int : The unique identifier for each employee.
name String : The name of the employee.
salary double : The base salary of the employee.
department String : The department to which the employee belongs.

Take a parameterized constructor to initialize these properties

Generate toString() method to print Object Properties :

Static Method: Create a static factory method called getEmployeeObject()
in the Employee class. This method should:

Prompt the user to enter values for id, name, salary, and department.
Initialize a new Employee object with the provided values.
Return the created Employee object.

Business Logic Method: Add a method calculateAnnualSalary() that will
calculate and returns the annual salary of the employee based on their salary (monthly salary).
Adds a bonus based on the department:
SALES: 10% bonus of annual salary.
IT: 15% bonus of annual salary.
HR: 8% bonus of annual salary.
OTHER: 5% bonus of annual salary.

Create an ELC class TestEmployee:
Main Method:

Ask the user how many Employee objects they want to create.
Use a loop to call getEmployeeObject() to create the specified number of employees. 

Call the calculateAnnualSalary() method which will return the 
salary and bonus.*/
package com.example.lab_day8;

import java.util.Scanner;

public class Employee {
	private int EmpId;
	private String EmpName;
	private double EmpSalary;
	private String EmpDepartment;
	
	static Scanner sc = new Scanner(System.in);
	
	public Employee(int empId, String empName, double empSalary, String empDepartment) {
		super();
		EmpId = empId;
		EmpName = empName;
		EmpSalary = empSalary;
		EmpDepartment = empDepartment;
	}
	
	public static Employee getEmployeeObject() {
		System.out.print("Enter employee id: ");
		int id = Integer.parseInt(sc.nextLine());
		System.out.print("Enter employee Name: ");
		String name = sc.nextLine();
		System.out.print("Enter employee Salary: ");
		double sal= Double.parseDouble(sc.nextLine());
		System.out.print("Enter employee Dempartment: ");
		String dept = sc.nextLine();
		
		return new Employee(id, name, sal, dept);
	}
	
	public double calculateAnnualSalary() {
		if(EmpDepartment.equalsIgnoreCase("SALES")) {
			double EmpSalary = this.EmpSalary*12 + (this.EmpSalary * 12)*10/100;
			return EmpSalary;
		}
		else if(EmpDepartment.equalsIgnoreCase("IT")) {
			double EmpSalary = this.EmpSalary*12 + (this.EmpSalary * 12)*15/100;
			return EmpSalary;
		}
		else if(EmpDepartment.equalsIgnoreCase("HR")) {
			double EmpSalary = this.EmpSalary*12 + (this.EmpSalary * 12)*8/100;
			return EmpSalary;
		}
		else {
			double EmpSalary = this.EmpSalary*12 + (this.EmpSalary * 12)*5/100;
			return EmpSalary;
		}
		
	}

	@Override
	public String toString() {
		return "Employee [EmpId=" + EmpId + ", EmpName=" + EmpName + ", EmpSalary=" + EmpSalary + ", EmpDepartment="
				+ EmpDepartment + "]";
	}
	
	
	
	

}
