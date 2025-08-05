package com.example.lab_day10;

public class TaxCalulation {

	public static void main(String[] args) {
		Employee emp = new Employee(10, "Rahul", 30000, 3500, 1500);
		double employeeTax = TaxUtil.calculateTax(emp);
		System.out.println(employeeTax);
		Manager man = new Manager(10, "Rahul", 30000, 3500, 1500,1000);
		double managerTax = TaxUtil.calculateTax(man);
		System.out.println(managerTax);
		Trainer t = new Trainer(10, "Rahul", 30000, 3500, 1500,1000, 500);
		double trainerTax = TaxUtil.calculateTax(t);
		System.out.println(trainerTax);
		Sourcing s = new Sourcing(10, "Rahul", 30000, 3500, 1500,1000, 500, 300);
		double sourcingTax = TaxUtil.calculateTax(s);
		System.out.println(sourcingTax);
		
	}

}
