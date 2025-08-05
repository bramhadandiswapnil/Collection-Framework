package com.example.enum_demo;

public class Manager extends Employee{

	private ManagerType type;
	
	public Manager(String name, int employeeId, double salary, ManagerType type) {
		super(name, employeeId, salary);
		this.type = type;
	}

	public ManagerType getType() {
		return type;
	}

	public void setType(ManagerType type) {
		this.type = type;
	}

	@Override
	public void setSalary(double salary) {
		if(type.equals(ManagerType.HR)) {
			salary += 10000;
			super.setSalary(salary);
		}
		else if(type.equals(ManagerType.MANAGER)) {
			salary += 5000;
			super.setSalary(salary);
		}
		else {
			super.setSalary(salary);
		}
	}	
	
}
