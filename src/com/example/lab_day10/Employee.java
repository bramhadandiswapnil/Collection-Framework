package com.example.lab_day10;

public class Employee {

	int employeeId;
	String employeeName;
	double basicSalary;
	double HPAPer;
	double DAPer;
	
	
	public Employee(int employeeId, String employeeName, double basiSalary, double hPAPer, double dAPer) {
		super();
		this.employeeId = employeeId;
		this.employeeName = employeeName;
		this.basicSalary = basiSalary;
		HPAPer = hPAPer;
		DAPer = dAPer;
	}

	public int getEmployeeId() {
		return employeeId;
	}

	public void setEmployeeId(int employeeId) {
		this.employeeId = employeeId;
	}

	public String getEmployeeName() {
		return employeeName;
	}

	public void setEmployeeName(String employeeName) {
		this.employeeName = employeeName;
	}

	public double getBasicSalary() {
		return basicSalary;
	}

	public void setBasicSalary(double basicSalary) {
		this.basicSalary = basicSalary;
	}

	public double getHPAPer() {
		return HPAPer;
	}

	public void setHPAPer(double hPAPer) {
		HPAPer = hPAPer;
	}

	public double getDAPer() {
		return DAPer;
	}

	public void setDAPer(double dAPer) {
		DAPer = dAPer;
	}

	public double calculateGrossSalary() {
		return this.basicSalary+this.HPAPer+this.DAPer;
	}
}
