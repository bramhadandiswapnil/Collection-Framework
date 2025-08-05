package com.example.lab_day10;

public class Manager {
    int managerId;
	String managerName;
	double basicSalary;
	double HPAPer;
	double DAPer;
	double projectAllowance;
	
	public Manager(int employeeId, String employeeName, double basicSalary, double hPAPer, double dAPer,
			double projectAllowance) {
		super();
		this.managerId = employeeId;
		this.managerName = employeeName;
		this.basicSalary = basicSalary;
		HPAPer = hPAPer;
		DAPer = dAPer;
		this.projectAllowance = projectAllowance;
	}
    
	public double calculateGrossSalary() {
		return this.basicSalary+this.HPAPer+this.DAPer+this.projectAllowance;
	}
    
   
}
