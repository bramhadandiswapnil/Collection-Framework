package com.example.lab_day10;

public class TaxUtil {

	public static double calculateTax(Employee e) {
		
		if(e.calculateGrossSalary()>50000) {
			double tax = e.calculateGrossSalary()*20/10;
			return tax;
		}
		else {
			double tax = e.calculateGrossSalary()*5/10;
			return tax;
		}
		
	}
public static double calculateTax(Manager m) {
		
		if(m.calculateGrossSalary()>50000) {
			double tax = m.calculateGrossSalary()*20/10;
			return tax;
		}
		else {
			double tax = m.calculateGrossSalary()*5/10;
			return tax;
		}
		
	}
public static double calculateTax(Trainer t) {
	
	if(t.calculateGrossSalary()>50000) {
		double tax = t.calculateGrossSalary()*20/10;
		return tax;
	}
	else {
		double tax = t.calculateGrossSalary()*5/10;
		return tax;
	}
	
}
public static double calculateTax(Sourcing s) {
	
	if(s.calculateGrossSalary()>50000) {
		double tax = s.calculateGrossSalary()*20/10;
		return tax;
	}
	else {
		double tax = s.calculateGrossSalary()*5/10;
		return tax;
	}
	
}
	
}
